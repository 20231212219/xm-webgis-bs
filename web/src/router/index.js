import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'openlayers',
    component: () => import('../views/OlView.vue')
  }
]

const router = new VueRouter({
  routes
})

export default router
