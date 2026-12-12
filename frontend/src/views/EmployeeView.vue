<script setup>
import { ref, shallowRef, onMounted, toRef } from 'vue'
import { DRIVINGLICENSE_VALUES, DRIVINGLICENSE_OPTIONS } from '../constants/driving_license.ts'
import { QUALIFICATION_VALUES, QUALIFICATION_OPTIONS } from '../constants/qualifications.ts'

const employees = ref([])
const loading = ref(true)
const error = ref(null)
const headers = [{title: 'Vorname', key: 'firstName'},
                {title: 'Nachname', key: 'lastName'},
                {title: 'Qualifikation', key: 'qualification'},
                {title: 'Führerschein', key: 'drivingLicense'},
                { title: '', key: 'actions', sortable: false, align: 'end' },]
const formModel = ref(createNewEmployee())
const dialog = shallowRef(false)
const saving = ref(false)
const isEditing = toRef(() => !!formModel.value.id)
const deleteDialog = ref(null)
const status = ref('')
const mustBeDeletedId = ref('')
const mustBeDeletedName = ref('')

function createNewEmployee () {
    return {
      firstName: '',
      lastName: '',
      qualification: '',
      drivingLicense: '',
      pages: 1,
    }
  }

function addEmployee () {
    formModel.value = createNewEmployee()
    dialog.value = true
}

async function editEmployee (id) {
    error.value = null

      try {
        const res = await fetch(`/api/employees/${encodeURIComponent(String(id))}`)
        const method = 'GET'
        if (!res.ok) {
          throw new Error(`HTTP ${res.status}`)
        }

        const data = await res.json()
        formModel.value = {
          ...createNewEmployee(),
          ...data,
        }
        dialog.value = true
      } catch (e) {
        error.value = e instanceof Error ? e.message : 'Abfragen fehlgeschlagen'
      }
}

async function deleteEmployee () {
        if (!mustBeDeletedId.value) return
        error.value = null

        try {
          const res = await fetch(
            `/api/employees/${encodeURIComponent(String(mustBeDeletedId.value))}`,
            { method: 'DELETE' }
          )
          if (!res.ok) {
            throw new Error(`HTTP ${res.status}`)
          }

          mustBeDeletedId.value = ''
          mustBeDeletedName.value = ''
          await loadEmployees()
          status.value = 'Gelöscht'
          mustBeDeletedId.value = ''
          mustBeDeletedName.value = ''
        } catch (e) {
          error.value = e instanceof Error ? e.message : 'Löschen fehlgeschlagen'
        } finally {
          deleteDialog.value?.close()
        }
}

async function openConfirm(id) {
      error.value = null

      try {
        const res = await fetch(`/api/employees/${encodeURIComponent(String(id))}`)
        const method = 'GET'
        if (!res.ok) {
          throw new Error(`HTTP ${res.status}`)
        }

        const data = await res.json()

        mustBeDeletedId.value = id
        mustBeDeletedName.value = data.firstName + ' ' +  data.lastName
        deleteDialog.value?.showModal()
      } catch (e) {
        error.value = e instanceof Error ? e.message : 'Abfragen fehlgeschlagen'
      }
}

function cancel() {
  status.value = 'Abgebrochen'
  deleteDialog.value?.close()
}

async function saveEmployee() {
    if (isEditing.value) {
          // Aktualisieren

          const payload = {
                      ...formModel.value,
                      qualification: formModel.value.qualification?.toUpperCase() ?? null,
                      drivingLicense: formModel.value.drivingLicense?.toUpperCase() ?? null,
                  }

                  try {
                      const url = `/api/employees/${encodeURIComponent(String(payload.id))}`
                      const method = 'PUT'

                      const res = await fetch(url, {
                        method,
                        headers: { 'Content-Type': 'application/json' },
                        body: JSON.stringify(payload),
                      })

                      if (!res.ok) {
                        throw new Error(`HTTP ${res.status}`)
                      }

                      formModel.value = await res.json()
                      await loadEmployees()
                      dialog.value = false
                    } catch (e) {
                      error.value = e instanceof Error ? e.message : 'Speichern fehlgeschlagen'
                    } finally {
                      saving.value = false
                    }
        } else {
          //Hinzufügen

          const payload = {
                  ...formModel.value,
                  qualification: formModel.value.qualification?.toUpperCase() ?? null,
                  drivingLicense: formModel.value.drivingLicense?.toUpperCase() ?? null,
              }

              try {
                  const url = `/api/employees`
                  const method = 'POST'

                  const res = await fetch(url, {
                    method,
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(payload),
                  })

                  if (!res.ok) {
                    throw new Error(`HTTP ${res.status}`)
                  }

                  formModel.value = await res.json()
                  await loadEmployees()
                  dialog.value = false
                } catch (e) {
                  error.value = e instanceof Error ? e.message : 'Speichern fehlgeschlagen'
                } finally {
                  saving.value = false
                }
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

onMounted(loadEmployees)
</script>

<template>
  <div>
  <p v-if="loading">Lade Daten...</p>
    <p v-else-if="error">Fehler: {{ error }}</p>
    <p v-else-if="employees.length === 0">Keine Einträge vorhanden.</p>

    <dialog ref="deleteDialog" @cancel.prevent="cancel">
        <h3>Mitarbeiter {{ mustBeDeletedName }} mit ID {{ mustBeDeletedId }} wirklich löschen?</h3>
        <p>Diese Aktion lässt sich nicht rückgängig machen.</p>

        <div class="actions">
          <button type="button" @click="cancel">Abbrechen</button>
          <button type="button" @click="deleteEmployee()">Löschen</button>
        </div>
      </dialog>

  <v-data-table

      :header-props="{ class: 'my-header-style' }"
       striped="even" class="border rounded-lg"
      :headers="headers"
      :items="employees"
      :items-per-page="10"
    >

    <template v-slot:top>
          <v-toolbar style="background-color: white;">
            <v-toolbar-title>Alle Mitarbeiter</v-toolbar-title>
            <v-spacer />
            <v-btn
                                                class="add-button"
                                                prepend-icon="mdi-plus"
                                                rounded="lg"
                                                text="Neuer Mitarbeiter"
                                                border
                                                @click="addEmployee"
                                              ></v-btn>
          </v-toolbar>

        </template>

        <template v-slot:item.actions="{ item }">
                    <div class="d-flex ga-2 justify-end">
                      <v-icon color="medium-emphasis" icon="mdi-pencil" size="small" @click="editEmployee(item.id)"></v-icon>
                      <v-icon color="medium-emphasis" icon="mdi-delete" size="small" @click="openConfirm(item.id)"></v-icon>
                    </div>
        </template>

    </v-data-table>

    <v-dialog v-model="dialog" max-width="500">
        <v-card
          :subtitle="`Mitarbeiter ${isEditing ? 'aktualisieren' : 'hinzufügen'}`"
          :title="`Mitarbeiter ${isEditing ? 'aktualisieren' : 'hinzufügen'}`"
        >
          <template v-slot:text>
            <v-row>
              <v-col cols="12">
                <v-text-field v-model="formModel.firstName" label="Vorname"></v-text-field>
              </v-col>

              <v-col cols="12" md="6">
                <v-text-field v-model="formModel.lastName" label="Nachname"></v-text-field>
              </v-col>

              <v-col cols="12" md="6">
                <v-select v-model="formModel.qualification" :items="QUALIFICATION_OPTIONS" item-title="label" item-value="value" label="Qualifikation"></v-select>
              </v-col>

              <v-col cols="12" md="6">
                <v-select v-model="formModel.drivingLicense" :items="DRIVINGLICENSE_OPTIONS" item-title="label" item-value="value" label="Führerschein"></v-select>
              </v-col>

            </v-row>
          </template>

          <v-divider></v-divider>

          <v-card-actions class="bg-surface-light">
            <v-btn text="Cancel" variant="plain" @click="dialog = false"></v-btn>

            <v-spacer></v-spacer>

            <v-btn text="Save" @click="saveEmployee"></v-btn>
          </v-card-actions>
        </v-card>
      </v-dialog>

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