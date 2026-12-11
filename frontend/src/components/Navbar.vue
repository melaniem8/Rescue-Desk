<script setup lang="ts">
import type { RouteLocationRaw } from 'vue-router'

interface MenuItem {
  label: string
  to: RouteLocationRaw
}

const menuItems: MenuItem[] = [
  { label: 'Start', to: { name: 'home' } },
  { label: 'Über uns', to: { name: 'about' } }
]
</script>

<template>
  <nav class="menu">
    <router-link
      v-for="item in menuItems"
      :key="item.label"
      :to="item.to"
    >
      {{ item.label }}
    </router-link>
  </nav>
</template>

<style scoped>
.menu {
  display: flex;
  gap: 1rem;
}

.router-link-exact-active {
  background-color: #424242;
  color: #ffffff;
}
</style>
