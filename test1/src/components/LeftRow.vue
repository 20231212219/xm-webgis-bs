<template>
    <div class="left-row-bg">
        <div class="left-row-box">
            <dv-border-box-12 class="border-box">dv-border-box-13</dv-border-box-12>
        </div>

    </div>
</template>

<script>
export default {
    name: 'Test1LeftRow',

    data() {
        return {

        };
    },

    mounted() {

    },

    methods: {

    },
};
</script>

<style lang="less" scoped>
.left-row-bg {
    position: absolute;
    top: 0;
    left: 0;
    bottom: 0;
    width: 20%;
    // height: 100%;
    margin: 5px;
    z-index: 9;
    // background: linear-gradient(to right, #4789e3,#3f96a570);
    border-radius: 4px;
    backdrop-filter: saturate(150%) blur(8px);
    -webkit-backdrop-filter: saturate(150%) blur(8px);
    // background-color:rgba(0,0,0,.3);

    box-shadow: 14px 0px 16px -5px #000056;

    animation: run 1s linear;

}

@keyframes run {
    0% {left: -100%;}
    100% {left: 0;}
}

.left-row-box {
    position: absolute;
    top: 0;
    left: 0;
    bottom: 0;
    width: 100%;
    height: 100%;
    margin: 5px;
    // color: #4789e3;
    color: #3f96a5;

    .border-box{
        width: 95%;
        height: 150px;
    }
}
</style>