import request from '@/utils/request'


export const loginAPI = ({ name, password }) => {
    return request({
        url: '/user/login',
        method: 'post',
        data: {
            name, password
        }
    })
}


export const getDataAll = () => {
    return request({
        url: "/point",
    })
}

export const getDataByYaer = (start, end) => {
    return request({
        url: "/point/year",
        method: "get",
        params: {
            start,
            end
        }
    })
}