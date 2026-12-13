<script setup>
import { ref, shallowRef, onMounted, toRef } from 'vue'
import { STATUS_VALUES, STATUS_OPTIONS } from '../constants/status.ts'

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