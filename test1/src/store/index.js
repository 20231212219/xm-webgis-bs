import Vue from 'vue'
// import createPersistedState from 'vuex-persistedstate'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    point:{},
    points:[],
    goto: false,
    activeMenu: 'M0'
  },
  getters: {
    getPoint: state => state.point,
    getGoto: state => state.goto,
    getPoints: state => state.points,
    getActiveMenu: state => state.activeMenu
  },
  mutations: {
    setPoint(state, val){
      state.point = val
    },
    setGoto(state, val){
      state.goto = val
    },
    setPoints(state, val){
      state.points = val
    },
    setActiveMenu(state, val){
      state.activeMenu = val
    }
  },
  actions: {
  },
  modules: {
  },
  // plugins: [createPersistedState()]
})
