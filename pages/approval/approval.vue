<template>
  <view class="container">
    <view class="page-title">我的审批</view>

    <view class="list">
      <view class="item" v-for="approval in approvalList" :key="approval.id">
        <view class="title">{{ approval.title }}</view>
        <view :class="['status', getStatusClass(approval.status)]">{{ approval.status }}</view>
      </view>
    </view>
  </view>
</template>

<script>
import { getApprovalByUser } from '@/utils/api.js'

export default {
  data() {
    return {
      approvalList: [],
      userId: 0
    }
  },
  onLoad() {
    let userInfo = uni.getStorageSync('userInfo')
    if (userInfo && userInfo.id) {
      this.userId = userInfo.id
      this.loadApproval()
    }
  },
  methods: {
    async loadApproval() {
      let res = await getApprovalByUser(this.userId)
      if (res.code === 200) {
        this.approvalList = res.data
      } else {
        uni.showToast({ title: '获取审批记录失败', icon: 'none' })
      }
    },
    getStatusClass(status) {
      switch(status) {
        case '待审批': return 'status-wait'
        case '已同意': return 'status-success'
        case '已驳回': return 'status-fail'
        default: return 'status-wait'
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
.page-title {
  font-size: 36rpx;
  font-weight: bold;
  margin-bottom: 30rpx;
}
.list {
  background: #fff;
  border-radius: 16rpx;
  padding: 20rpx;
}
.item {
  padding: 30rpx;
  border-bottom: 1rpx solid #f0f0f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.title {
  font-size: 30rpx;
}
.status {
  font-size: 24rpx;
  padding: 6rpx 16rpx;
  border-radius: 20rpx;
}
.status-wait {
  background: #fff7e6;
  color: #ff7d00;
}
.status-success {
  background: #e6fffb;
  color: #00b42a;
}
.status-fail {
  background: #fff1f0;
  color: #ff4d4f;
}
</style>
