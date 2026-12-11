<script setup>
import { ref, shallowRef, onMounted } from 'vue'
import { DRIVINGLICENSE_VALUES, DRIVINGLICENSE_OPTIONS } from '../constants/driving_license.ts'
import { QUALIFICATION_VALUES, QUALIFICATION_OPTIONS } from '../constants/qualifications.ts'

const employees = ref([])
const loading = ref(true)
const error = ref(null)
const headers = [{title: 'Vorname', key: 'firstName'},
                {title: 'Nachname', key: 'lastName'},
                {title: 'Qualifikation', key: 'qualification'},
                {title: 'Führerschein', key: 'drivingLicense'}]
const formModel = ref(createNewEmployee())
const dialog = shallowRef(false)
const saving = ref(false)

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

async function saveEmployee() {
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
      } catch (e) {
        error.value = e instanceof Error ? e.message : 'Speichern fehlgeschlagen'
      } finally {
        saving.value = false
        await loadEmployees()
        dialog.value = false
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

  <v-data-table

      :header-props="{ class: 'my-header-style' }"
       striped="even" class="border rounded-lg"
      :headers="headers"
      :items="employees"
      :items-per-page="10"
    >

    <template #top>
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
    </v-data-table>

    <v-dialog v-model="dialog" max-width="500">
        <v-card
          :subtitle="`Create Employee`"
          :title="`Mitarbeiter hinzufügen`"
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