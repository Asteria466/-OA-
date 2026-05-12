<template>
  <view class="container">
    <view class="page-title">通知公告</view>

    <view class="list">
      <view class="item" v-for="notice in noticeList" :key="notice.id">
        <view class="name">{{ notice.title }}</view>
        <view class="time">{{ formatDate(notice.createdAt) }}</view>
      </view>
    </view>
  </view>
</template>

<script>
import { getNotice } from '@/utils/api.js'

export default {
  data() {
    return {
      noticeList: []
    }
  },
  onLoad() {
    this.loadNotice()
  },
  methods: {
    async loadNotice() {
      let res = await getNotice()
      if (res.code === 200) {
        this.noticeList = res.data
      } else {
        uni.showToast({ title: '获取通知失败', icon: 'none' })
      }
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      return dateStr.substring(0, 10)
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
  padding: 25rpx;
  border-bottom: 1rpx solid #f0f0f0;
  display: flex;
  justify-content: space-between;
}
.item:last-child {
  border-bottom: none;
}
.name {
  font-size: 30rpx;
}
.time {
  font-size: 24rpx;
  color: #999;
}
</style>
