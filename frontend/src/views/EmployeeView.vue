<script setup>
import { ref, onMounted } from 'vue'

const employees = ref([])
const loading = ref(true)
const error = ref(null)
const headers = [{title: 'Vorname', key: 'firstName'},
                {title: 'Nachname', key: 'lastName'},
                {title: 'Qualifikation', key: 'qualification'},
                {title: 'Führerschein', key: 'drivingLicense'}]

function add() {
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
  <h1>Alle Mitarbeiter</h1>
  <br />

  <p v-if="loading">Lade Daten...</p>
    <p v-else-if="error">Fehler: {{ error }}</p>
    <p v-else-if="employees.length === 0">Keine Einträge vorhanden.</p>

  <v-data-table

      :header-props="{ class: 'my-header-style' }"
       striped="even" class="border rounded-lg"
      :headers="headers"
      :items="employees"
      :items-per-page="10"
    />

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
</style>