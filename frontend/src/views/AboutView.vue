<script setup lang="ts">
const appName = 'Mein Projekt'
</script>

<template>
  <section class="about">
    <h1>Über {{ appName }}</h1>
    <p>Diese Ansicht wird über <code>/about</code> geladen.</p>
    <router-link :to="{ name: 'home' }">Zurück zur Startseite</router-link>
  </section>
</template>

<style scoped>
.about {
  padding: 1rem 0;
}
</style>
