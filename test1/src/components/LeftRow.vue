<template>
    <dv-border-box-10 backgroundColor="#00003bc1" :color="['#4789e3', '#65bfe5']" class="left-row-bg">
        <div class="left-row-box">
            <!-- <dv-border-box-12 class="border-box">dv-border-box-13</dv-border-box-12> -->
            <!-- <div class="tolbar">
                <h4 style="text-align: center; margin: 0; font-size: 20px;">实时数据</h4>
            </div> -->
            <div class="content">
                <div class="box-content">
                    <Top />
                </div>
                <div class="box-content"></div>
                <div class="box-content"></div>
            </div>

        </div>

    </dv-border-box-10>
</template>

<script>
import Top from '@/components/Left_top.vue';
export default {
    name: 'Test1LeftRow',
    components: { Top },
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
    // border-radius: 4px;
    backdrop-filter: saturate(150%) blur(8px);
    -webkit-backdrop-filter: saturate(150%) blur(8px);

    // box-shadow: 14px 0px 16px -5px #000056;

    animation: run 1s linear;

}

@keyframes run {
    0% {
        left: -100%;
    }

    100% {
        left: 0;
    }
}

.left-row-box {
    position: absolute;

    top: 0;
    left: 0;
    bottom: 0;
    width: 100%;
    height: 100%;
    // color: #4789e3;
    color: #3f96a5;

    .border-box {
        width: 95%;
        height: 150px;
    }

    // .tolbar {
    //     width: 100%;
    //     height: 5%;
    // }

    .content {
        display: flex;
        flex-direction: column;
        flex-wrap: nowrap;
        justify-content: flex-start;
        width: 100%;
        height: 100%;
    }

    .box-content:nth-child(1n) {
        flex: 1;
    }

    .box-content:nth-child(2n) {
        flex: 2;
    }
}</style>