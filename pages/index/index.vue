<template>
  <view class="container">
    <view class="title">校园OA办公系统</view>
    <view class="welcome">欢迎，{{ userInfo.name || '用户' }}！</view>

    <view class="menu-list">
      <view class="menu-item" @click="goNotice">
        <text>通知公告</text>
      </view>
      <view class="menu-item" @click="goApproval">
        <text>流程审批</text>
      </view>
      <view class="menu-item" @click="goUser">
        <text>个人中心</text>
      </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      userInfo: {}
    }
  },
  onLoad() {
    this.userInfo = uni.getStorageSync('userInfo') || {}
  },
  methods: {
    goNotice() {
      uni.switchTab({ url: '/pages/notice/notice' })
    },
    goApproval() {
      uni.switchTab({ url: '/pages/approval/approval' })
    },
    goUser() {
      uni.switchTab({ url: '/pages/user/user' })
    }
  }
}
</script>

<style scoped>
.container {
  padding: 40rpx;
  background: #f5f7fa;
  min-height: 100vh;
}
.title {
  font-size: 40rpx;
  font-weight: bold;
  text-align: center;
  margin: 40rpx 0;
  color: #165DFF;
}
.welcome {
  font-size: 32rpx;
  text-align: center;
  margin-bottom: 60rpx;
}
.menu-list {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
}
.menu-item {
  width: 48%;
  background: #fff;
  padding: 40rpx 20rpx;
  border-radius: 16rpx;
  text-align: center;
  margin-bottom: 20rpx;
  font-size: 30rpx;
  color: #333;
  box-shadow: 0 2rpx 10rpx rgba(0,0,0,0.05);
}
</style>
