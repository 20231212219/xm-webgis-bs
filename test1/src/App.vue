<template>
  <div id="app">
    <dv-full-screen-container>
      <!-- <div class="loading-box" v-if="loading"><dv-loading >Loading...</dv-loading></div> -->
      <dv-border-box-8 class="border-box" :dur="30">
        
      </dv-border-box-8>
      <router-view/>
    </dv-full-screen-container>
    
  </div>
</template>
<script>
export default {
  name: 'Test1App',

  data() {
    return {
      loading:true,
    };
  },

  mounted() {
    // setTimeout(() => {
    //   this.loading = false
    // }, 110000);
  },

  methods: {
    
  },
};
</script>
<style lang="less">
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;

  padding: 0;
  margin: 0;
}
.baseLayerClass{
  filter:grayscale(100%) sepia(51%) invert(100%) saturate(450%) ;
}
.transfromColor{
  // filter:grayscale(200%) sepia(51%) invert(100%) saturate(650%) ;
}

.geoJsonLine{
  box-shadow: 0 0 10px rgb(255, 6, 6);
}
.loading-box{
  width: 100%;
  height: 100%;
  background: #4788e39d !important;
}

.border-box{
  position: absolute !important;
  pointer-events: none;
  z-index: 9;
}
</style>
