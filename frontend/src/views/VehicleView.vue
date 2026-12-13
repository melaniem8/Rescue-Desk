<script setup>
import { ref, shallowRef, onMounted, toRef } from 'vue'
import { STATUS_VALUES, STATUS_OPTIONS } from '../constants/status.ts'
import { VEHICLETYPE_VALUES, VEHICLETYPE_OPTIONS } from '../constants/vehicle_type.ts'

const vehicles = ref([])
const loading = ref(true)
const error = ref(null)
const headers = [{title: 'Crew', key: 'crew'},
                {title: 'Status', key: 'status'},
                {title: 'Fahrzeugkennung', key: 'vehicleIdentification'},
                {title: 'Fahrzeugtyp', key: 'vehicleType'},
                {title: 'Kennzeichen', key: 'licensePlate'},
                { title: '', key: 'actions', sortable: false, align: 'end' },]
const numberMap = {
  ZERO: 0,
  ONE: 1,
  TWO: 2,
  THREE: 3,
  FOUR: 4,
  FIVE: 5,
  SIX: 6,
  SEVEN: 7,
  EIGHT: 8,
  NINE: 9,
  TEN: 10
};
const employees = ref([])
const formModel = ref(createNewVehicle())
const dialog = shallowRef(false)
const saving = ref(false)
const isEditing = toRef(() => !!formModel.value.id)
const mustBeDeletedId = ref(null)
const mustBeDeletedVehicleIdentification = ref('')
const mustBeDeletedCrewId = ref(null)
const deleteDialog = ref(null)

async function loadVehicles() {
  loading.value = true
  error.value = null

  try {
    const res = await fetch('/api/vehicles')
    if (!res.ok) {
      throw new Error(`HTTP-Fehler: ${res.status}`)
    }
    vehicles.value = await res.json()
  } catch (err) {
    error.value = err.message || 'Daten konnten nicht geladen werden.'
  } finally {
    loading.value = false
  }
}

async function loadEmployees() {
  loading.value = true
  error.value = null

  try {
    const res = await fetch('/api/employees')
    if (!res.ok) {
      throw new Error(`HTTP-Fehler: ${res.status}`)
    }
    employees.value = await res.json()
  } catch (err) {
    error.value = err.message || 'Daten konnten nicht geladen werden.'
  } finally {
    loading.value = false
  }
}

function addVehicle () {
    loadEmployees()
    formModel.value = createNewVehicle()
    dialog.value = true
}

function createNewVehicle () {
    return {
      crew: {
        driver: '',
        coDriver: '',
        intern: '',
      },
      status: "",
      vehicleIdentification: '',
      vehicleType: "",
      licensePlate: '',
      pages: 1,
    }
}

const duplicateEmployeeRule = () => {
  const driver = formModel.value.crew?.driver;
  const coDriver = formModel.value.crew?.coDriver;
  const intern = formModel.value.crew?.intern;

  if (driver && coDriver && driver.id === coDriver.id) {
    return 'Fahrer und Beifahrer dürfen nicht dieselbe Person sein.';
  } else if (driver && intern && driver.id === intern.id) {
    return 'Fahrer und Praktikant dürfen nicht dieselbe Person sein.';
  } else if (coDriver && intern && driver.id === intern.id) {
    return 'Beifahrer und Praktikant dürfen nicht dieselbe Person sein.';
  }
  return true;
};

async function editVehicle(id) {
      error.value = null

      try {
        const res = await fetch(`/api/vehicles/${encodeURIComponent(String(id))}`)
        if (!res.ok) {
          throw new Error(`HTTP-Fehler: ${res.status}`)
        }
        const data = await res.json()
                formModel.value = {
                  ...createNewVehicle(),
                  ...data,
                }
        dialog.value = true
      } catch (err) {
        error.value = err.message || 'Daten konnten nicht geladen werden.'
      } finally {
        loading.value = false
      }
}

async function saveVehicle() {
        let url = '';
        let method = '';

        if(isEditing.value) {
            url = '/api/crews/' + encodeURIComponent(String(formModel.value.crew.id));
            method = 'PUT';
        } else {
            url = '/api/crews';
            method = 'POST';
            formModel.value.status = "SIX";
        }

          saving.value = true;
          error.value = null;

          const payload = {...formModel.value.crew,}

          try {
            let savedCrew = null;

            const crewRes = await fetch(url, {
              method,
              headers: { 'Content-Type': 'application/json' },
              body: JSON.stringify(payload),
            });

            if (!crewRes.ok) {
              const errText = await crewRes.text();
              throw new Error('Crew-Fehler (HTTP ' + crewRes.status + '): ' + errText);
            }

            savedCrew = await crewRes.json();


            const vehiclePayload = {
              ...formModel.value,
              crew: savedCrew,
              vehicleType: formModel.value.vehicleType?.toUpperCase() ?? null,
            };

            const vehicleRes = await fetch('/api/vehicles', {
              method: 'POST',
              headers: { 'Content-Type': 'application/json' },
              body: JSON.stringify(vehiclePayload),
            });

            if (!vehicleRes.ok) {
              const errText = await vehicleRes.text();
              throw new Error(`Fahrzeug-Fehler (HTTP ${vehicleRes.status}): ${errText}`);
            }

            formModel.value = await vehicleRes.json();
            await loadVehicles();
            dialog.value = false;

          } catch (e) {
            error.value = e instanceof Error ? e.message : 'Speichern fehlgeschlagen';
          } finally {
            saving.value = false;
          }

          url = ''
          method = ''
}

async function openConfirm(vehicle_id) {
      error.value = null

      try {
        const res = await fetch(`/api/vehicles/${encodeURIComponent(String(vehicle_id))}`)
        const method = 'GET'
        if (!res.ok) {
          throw new Error(`HTTP ${res.status}`)
        }

        const data = await res.json()

        mustBeDeletedId.value = vehicle_id
        mustBeDeletedVehicleIdentification.value = data.vehicleIdentification
        mustBeDeletedCrewId.value = data.crew.id
        deleteDialog.value?.showModal()
      } catch (e) {
        error.value = e instanceof Error ? e.message : 'Abfragen fehlgeschlagen'
      }
}

async function deleteVehicle () {
        if (!mustBeDeletedId.value) return
        error.value = null

        // Delete Crew
        try {
                  const res = await fetch(
                    `/api/crews/${encodeURIComponent(String(mustBeDeletedCrewId.value))}`,
                    { method: 'DELETE' }
                  )
                  if (!res.ok) {
                    throw new Error(`HTTP ${res.status}`)
                  }

                  mustBeDeletedCrewId.value = ''
                } catch (e) {
                  error.value = e instanceof Error ? e.message : 'Löschen fehlgeschlagen'
                } finally {
                  deleteDialog.value?.close()
                }

        // Delete Vehicle
        try {
          const res = await fetch(
            `/api/vehicles/${encodeURIComponent(String(mustBeDeletedId.value))}`,
            { method: 'DELETE' }
          )
          if (!res.ok) {
            throw new Error(`HTTP ${res.status}`)
          }

          mustBeDeletedId.value = ''
          mustBeDeletedVehicleIdentification.value = ''
          await loadVehicles()
          mustBeDeletedId.value = ''
          mustBeDeletedVehicleIdentification.value = ''
        } catch (e) {
          error.value = e instanceof Error ? e.message : 'Löschen fehlgeschlagen'
        } finally {
          deleteDialog.value?.close()
        }
}

onMounted(loadVehicles)
</script>

<template>
  <div>
  <p v-if="loading">Lade Daten...</p>
    <p v-else-if="error">Fehler: {{ error }}</p>
    <p v-else-if="vehicles.length === 0">Keine Einträge vorhanden.</p>

  <v-data-table

      :header-props="{ class: 'my-header-style' }"
       striped="even" class="border rounded-lg"
      :headers="headers"
      :items="vehicles"
      :items-per-page="10"
    >
    <template v-slot:top>
       <v-toolbar style="background-color: white;">
          <v-toolbar-title>Alle Fahrzeuge</v-toolbar-title>
             <v-spacer />
                <v-btn
                   class="add-button"
                   prepend-icon="mdi-plus"
                   rounded="lg"
                   text="Neues Fahrzeug"
                   border
                   @click="addVehicle"
                ></v-btn>
       </v-toolbar>
    </template>
    <template v-slot:item.actions="{ item }">
                        <div class="d-flex ga-2 justify-end">
                          <v-icon color="medium-emphasis" icon="mdi-pencil" size="small" @click="editVehicle(item.id)"></v-icon>
                          <v-icon color="medium-emphasis" icon="mdi-delete" size="small" @click="openConfirm(item.id)"></v-icon>
                        </div>
            </template>
    <template #item.crew="{ item }">
      <div>
        <strong style="font-weight: 700 !important;">Fahrer</strong>: {{ item.crew.driver.firstName + ' ' + item.crew.driver.lastName || '-' }} <br />
        <br />
        <strong style="font-weight: 700 !important;">Beifahrer</strong>: {{ item.crew.coDriver.firstName + ' ' + item.crew.coDriver.lastName || '-' }} <br />
        <br />
        <strong style="font-weight: 700 !important;">Praktikant</strong>: {{ item.crew.intern.firstName + ' ' + item.crew.intern.lastName || '-' }}
      </div>
    </template>
    <template #item.status="{ item }">
            <div>
                {{ numberMap[item.status] ?? '-' }}
            </div>
        </template>
    </v-data-table>
    <v-dialog v-model="dialog" max-width="500">
            <v-card
              :subtitle="`Fahrzeug ${isEditing ? 'aktualisieren' : 'hinzufügen'}`"
              :title="`Fahrzeug ${isEditing ? 'aktualisieren' : 'hinzufügen'}`"
            >
              <template v-slot:text>
                <v-row>
                  <v-col cols="12">
                    <div class="border rounded pa-4">
                      <strong style="font-weight: 700 !important;">Crew</strong>:
                        <v-select
                            v-model="formModel.crew.driver"
                            :items="employees.filter(e => e && e.firstName)"
                            :item-title="item => item?.firstName ? `${item.firstName} ${item.lastName || ''}`.trim() : ''"
                            :rules="[duplicateEmployeeRule]"
                            return-object
                            label="Fahrer"
                        ></v-select>
                        <v-select
                             v-model="formModel.crew.coDriver"
                             :items="employees.filter(e => e && e.firstName)"
                             :item-title="item => item?.firstName ? `${item.firstName} ${item.lastName || ''}`.trim() : ''"
                             :rules="[duplicateEmployeeRule]"
                             return-object
                             label="Beifahrer"
                        ></v-select>
                        <v-select
                             v-model="formModel.crew.intern"
                             :items="employees.filter(e => e && e.firstName)"
                             :item-title="item => item?.firstName ? `${item.firstName} ${item.lastName || ''}`.trim() : ''"
                             :rules="[duplicateEmployeeRule]"
                             return-object
                             label="Praktikant"
                        ></v-select>
                    </div>
                    <br />
                    <v-text-field
                        v-model="formModel.vehicleIdentification"
                        label="Fahrzeugkennung"
                    ></v-text-field>
                    <v-select
                        v-model="formModel.vehicleType"
                        :items="VEHICLETYPE_OPTIONS"
                        item-title="label"
                        item-value="value"
                        label="Fahrzeugtyp"
                    ></v-select>
                    <v-text-field
                        v-model="formModel.licensePlate"
                        label="Kennzeichen"
                    ></v-text-field>
                  </v-col>



                </v-row>
              </template>

              <v-divider></v-divider>

              <v-card-actions class="bg-surface-light">
                <v-btn text="Abbrechen" variant="plain" @click="dialog = false"></v-btn>

                <v-spacer></v-spacer>

                <v-btn text="Speichern" :disabled="duplicateEmployeeRule() !== true" @click="saveVehicle"></v-btn>
              </v-card-actions>
            </v-card>
    </v-dialog>

    <dialog ref="deleteDialog" @cancel.prevent="cancel">
            <h3>Fahrzeug {{ mustBeDeletedVehicleIdentification }} mit ID {{ mustBeDeletedId }} wirklich löschen?</h3>
            <p>Diese Aktion lässt sich nicht rückgängig machen.</p>

            <div class="actions">
              <button type="button" @click="cancel">Abbrechen</button>
              <button type="button" @click="deleteVehicle()">Löschen</button>
            </div>
          </dialog>
  </div>
</template>

<style scoped>
:deep(th) {
  font-weight: 700;
}

:deep(.my-header-style) {
  background-color: #e0e0e0 !important;
  white-space: nowrap;
}

.add-button {
  background-color: #e0e0e0 !important;
}
</style>