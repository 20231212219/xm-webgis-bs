<template>
    <div>
        <div class="tools">
            <dv-decoration-7 :dur="2" class="title">&nbsp;实时统计&nbsp;</dv-decoration-7>
            <div class="tool">
                <i class="el-icon-close"></i>
            </div>
        </div>
        <dv-decoration-12 style="width:150px;height:150px;" />
    </div>
</template>

<script>
export default {
    name: 'Test1LeftTop',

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
.tools{
    // display: flex;
    // flex-direction: row;
    // flex-wrap: nowrap;
    // justify-content: space-around;
    // align-items: center;
    position: relative;
    width: 100%;
    .title{
        width: 100%;
        height: 30px;
    }
    .tool{
        position: absolute;
        right: 10px;
        top: 5px;
        background: #4687e240;
    }
}
</style>