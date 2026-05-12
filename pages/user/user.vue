<template>
  <view class="container">
    <view class="user-info">
      <view class="name">{{ userInfo.name || '游客' }}</view>
      <view class="department">{{ userInfo.role || '未登录' }}</view>
    </view>

    <view class="list">
      <view class="item" @click="showChangePassword">修改密码</view>
      <view class="item logout" @click="logout">退出登录</view>
    </view>

    <view v-if="showPwdModal" class="modal">
      <view class="modal-content">
        <view class="modal-title">修改密码</view>
        <view class="form-item">
          <input v-model="oldPassword" placeholder="旧密码" type="password" class="input" />
        </view>
        <view class="form-item">
          <input v-model="newPassword" placeholder="新密码" type="password" class="input" />
        </view>
        <view class="form-item">
          <input v-model="confirmPassword" placeholder="确认密码" type="password" class="input" />
        </view>
        <view class="modal-btn">
          <button class="btn-cancel" @click="cancelChangePassword">取消</button>
          <button class="btn-confirm" @click="confirmChangePassword">确认</button>
        </view>
      </view>
    </view>
  </view>
</template>

<script>
import { changePassword } from '@/utils/api.js'

export default {
  data() {
    return {
      userInfo: {},
      showPwdModal: false,
      oldPassword: '',
      newPassword: '',
      confirmPassword: ''
    }
  },
  onLoad() {
    this.userInfo = uni.getStorageSync('userInfo') || {}
  },
  methods: {
    logout() {
      uni.reLaunch({
        url: '/pages/login/login'
      })
    },
    showChangePassword() {
      this.showPwdModal = true
    },
    cancelChangePassword() {
      this.showPwdModal = false
      this.oldPassword = ''
      this.newPassword = ''
      this.confirmPassword = ''
    },
    async confirmChangePassword() {
      if (!this.oldPassword || !this.newPassword || !this.confirmPassword) {
        uni.showToast({ title: '请填写完整信息', icon: 'none' })
        return
      }
      if (this.newPassword !== this.confirmPassword) {
        uni.showToast({ title: '两次密码不一致', icon: 'none' })
        return
      }
      if (this.userInfo.id) {
        let res = await changePassword(this.userInfo.id, this.oldPassword, this.newPassword)
        if (res.code === 200) {
          uni.showToast({ title: '修改成功' })
          this.cancelChangePassword()
        } else {
          uni.showToast({ title: res.msg, icon: 'none' })
        }
      }
    }
  }
}
</script>

<style scoped>
.container {
  padding: 30rpx;
  background: #f5f7fa;
  min-height: 100vh;
}
.user-info {
  background: #165DFF;
  color: #fff;
  padding: 40rpx;
  border-radius: 16rpx;
  margin-bottom: 40rpx;
}
.name {
  font-size: 36rpx;
  margin-bottom: 10rpx;
}
.department {
  font-size: 26rpx;
  opacity: 0.8;
}
.list {
  background: #fff;
  border-radius: 16rpx;
}
.item {
  padding: 30rpx;
  font-size: 30rpx;
  border-bottom: 1rpx solid #f5f5f5;
}
.logout {
  color: #ff4444;
  border-bottom: none;
}
.modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0,0,0,0.5);
  display: flex;
  align-items: center;
  justify-content: center;
}
.modal-content {
  width: 80%;
  background: #fff;
  border-radius: 16rpx;
  padding: 40rpx;
}
.modal-title {
  font-size: 32rpx;
  font-weight: bold;
  text-align: center;
  margin-bottom: 30rpx;
}
.form-item {
  margin-bottom: 20rpx;
}
.input {
  border: 1px solid #eee;
  height: 80rpx;
  border-radius: 10rpx;
  padding-left: 20rpx;
}
.modal-btn {
  display: flex;
  margin-top: 30rpx;
}
.btn-cancel, .btn-confirm {
  flex: 1;
  height: 80rpx;
  border-radius: 10rpx;
  margin: 0 10rpx;
}
.btn-cancel {
  background: #f5f5f5;
  color: #333;
}
.btn-confirm {
  background: #165DFF;
  color: #fff;
}
</style>
