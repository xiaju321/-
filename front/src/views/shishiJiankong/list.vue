<template>
  <div class="container">
    <el-row :gutter="20">
      <el-col :span="6" v-for="item in tableData" :key="item.id">
        <el-card class="monitor-card">
          <div class="monitor-icon">{{ getIcon(item.zhibiaoLeixing) }}</div>
          <div class="monitor-title">{{ item.zhibiaoMingcheng }}</div>
          <div class="monitor-value" :class="getValueClass(item.zhibiaoLeixing)">
            {{ formatValue(item) }}
          </div>
          <div class="monitor-time">{{ formatDate(item.gengxinShijian) }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="chart-card">
      <div slot="header">
        <span>实时监控</span>
        <el-button style="float: right;" type="primary" size="mini" @click="loadData">刷新</el-button>
      </div>
      <div class="monitor-grid">
        <div class="grid-item" v-for="item in tableData" :key="item.id">
          <div class="grid-label">{{ item.zhibiaoMingcheng }}</div>
          <div class="grid-value" :class="getValueClass(item.zhibiaoLeixing)">{{ formatValue(item) }}</div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
import { shishiJiankongList } from '@/api/shishiJiankong'

export default {
  name: 'ShishiJiankong',
  data() {
    return {
      tableData: []
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      shishiJiankongList({ page: 1, limit: 100 }).then(res => {
        this.tableData = res.data
      })
    },
    getIcon(type) {
      const map = {
        '交易笔数': '📝',
        '交易金额': '💰',
        '预警': '⚠️',
        '异常': '🚨',
        '用户风险': '👤'
      }
      return map[type] || '📊'
    },
    getValueClass(type) {
      const map = {
        '交易金额': 'value-income',
        '预警': 'value-warning',
        '异常': 'value-danger'
      }
      return map[type] || ''
    },
    formatValue(item) {
      if (item.zhibiaoLeixing === '交易金额') {
        return '¥' + Number(item.zhibiaoZhi).toLocaleString()
      }
      return Number(item.zhibiaoZhi).toLocaleString()
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, '0')
      const day = String(date.getDate()).padStart(2, '0')
      const hour = String(date.getHours()).padStart(2, '0')
      const minute = String(date.getMinutes()).padStart(2, '0')
      const second = String(date.getSeconds()).padStart(2, '0')
      return `${year}-${month}-${day} ${hour}:${minute}:${second}`
    }
  }
}
</script>

<style scoped>
.container { padding: 20px; }
.monitor-card {
  text-align: center;
  margin-bottom: 20px;
}
.monitor-icon { font-size: 48px; margin-bottom: 10px; }
.monitor-title { font-size: 14px; color: #666; margin-bottom: 10px; }
.monitor-value { font-size: 28px; font-weight: bold; color: #409eff; }
.monitor-time { font-size: 12px; color: #999; margin-top: 10px; }
.chart-card { margin-top: 20px; }
.monitor-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}
.grid-item {
  text-align: center;
  padding: 15px;
  background: #f5f7fa;
  border-radius: 8px;
}
.grid-label { font-size: 14px; color: #666; margin-bottom: 8px; }
.grid-value { font-size: 24px; font-weight: bold; }
.value-income { color: #67c23a; }
.value-warning { color: #e6a23c; }
.value-danger { color: #f56c6c; }
</style>
