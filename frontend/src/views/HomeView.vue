<script setup lang="ts">
const appName = 'Mein Projekt'
</script>

<template>
  <section class="home">
    <h1>{{ appName }}</h1>
    <p>Diese Ansicht wird über <code>/</code> geladen.</p>
    <router-link :to="{ name: 'about' }">Mehr über das Projekt</router-link>
  </section>
</template>

<style scoped>
.home {
  padding: 1rem 0;
}
</style>
