<template>
  <view class="container">
    <view class="title">校园OA办公系统</view>

    <view class="form-item">
      <input v-model="username" placeholder="请输入账号" class="input" />
    </view>

    <view class="form-item">
      <input v-model="password" placeholder="请输入密码" type="password" class="input" />
    </view>

    <button class="login-btn" @click="login">登录</button>
  </view>
</template>

<script>
import { loginReq } from '@/utils/api.js'

export default {
  data() {
    return {
      username: "",
      password: ""
    }
  },
  methods: {
    async login() {
      if (!this.username || !this.password) {
        uni.showToast({
          title: "账号密码不能为空",
          icon: "none"
        })
        return
      }

      let res = await loginReq(this.username, this.password)
      if (res.code === 200) {
        uni.showToast({ title: "登录成功" })
        uni.setStorageSync("userInfo", res.data)
        
        uni.switchTab({
          url: "/pages/index/index"
        })
      } else {
        uni.showToast({
          title: res.msg,
          icon: "none"
        })
      }
    }
  }
}
</script>

<style scoped>
.container {
  padding: 100rpx 40rpx;
}
.title {
  font-size: 40rpx;
  text-align: center;
  margin-bottom: 60rpx;
  color: #165DFF;
  font-weight: bold;
}
.form-item {
  margin-bottom: 30rpx;
}
.input {
  border: 1px solid #eee;
  height: 80rpx;
  border-radius: 10rpx;
  padding-left: 20rpx;
}
.login-btn {
  background-color: #165DFF;
  color: #fff;
  border-radius: 10rpx;
  height: 80rpx;
  line-height: 80rpx;
  margin-top: 30rpx;
}
</style>