<template>
  <div class="home-container">
    <el-card class="welcome-card">
      <h2>欢迎使用财务管理系统</h2>
      <p>帮助您管理日常收入、支出、制定理财计划、记录备忘事项</p>
    </el-card>

    <!-- 普通用户界面 -->
    <el-row :gutter="20" v-if="!isAdmin">
      <el-col :span="6">
        <el-card class="card income-card">
          <div class="card-title">
            <span class="icon">💰</span>
            总收入
          </div>
          <div class="card-value income-value">¥{{ totalIncome.toFixed(2) }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="card expense-card">
          <div class="card-title">
            <span class="icon">💸</span>
            总支出
          </div>
          <div class="card-value expense-value">¥{{ totalExpense.toFixed(2) }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="card">
          <div class="card-title">
            <span class="icon">📊</span>
            结余
          </div>
          <div class="card-value" :style="{ color: balance >= 0 ? '#67c23a' : '#f56c6c' }">¥{{ balance.toFixed(2) }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="card">
          <div class="card-title">
            <span class="icon">📝</span>
            理财计划
          </div>
          <div class="card-value">{{ planCount }}</div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 管理员界面 -->
    <el-row :gutter="20" v-else>
      <el-col :span="6">
        <el-card class="card admin-card">
          <div class="card-title">
            <span class="icon">👥</span>
            用户总数
          </div>
          <div class="card-value admin-value">{{ userCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="card admin-card">
          <div class="card-title">
            <span class="icon">📝</span>
            总交易笔数
          </div>
          <div class="card-value admin-value">{{ totalTransactions }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="card admin-card">
          <div class="card-title">
            <span class="icon">⚠️</span>
            待处理预警
          </div>
          <div class="card-value admin-value">{{ pendingAlerts }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="card admin-card">
          <div class="card-title">
            <span class="icon">🔴</span>
            高风险用户
          </div>
          <div class="card-value admin-value">{{ highRiskCount }}</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { shouruzhangdanList } from '@/api/shouruzhangdan'
import { zhichuzhangdanList } from '@/api/zhichuzhangdan'
import { licaijihuaList } from '@/api/licaijihua'
import { beiwangluList } from '@/api/beiwanglu'
import { yonghuList } from '@/api/yonghu'
import { yujingJiluList } from '@/api/yujingJilu'
import { yonghuFengxianList } from '@/api/yonghuFengxian'

export default {
  name: 'Home',
  data() {
    return {
      incomeCount: 0,
      expenseCount: 0,
      planCount: 0,
      memoCount: 0,
      totalIncome: 0,
      totalExpense: 0,
      userCount: 0,
      totalTransactions: 0,
      pendingAlerts: 0,
      highRiskCount: 0
    }
  },
  computed: {
    balance() {
      return this.totalIncome - this.totalExpense
    },
    isAdmin() {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      return user.zhiwei === '管理员'
    }
  },
  created() {
    if (this.isAdmin) {
      this.loadAdminStats()
    } else {
      this.loadUserStats()
    }
  },
  methods: {
    loadUserStats() {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      const params = { page: 1, limit: 9999, yonghuId: user.id }

      shouruzhangdanList(params).then(res => {
        this.incomeCount = res.count
        this.totalIncome = res.data.reduce((sum, item) => sum + Number(item.jine || 0), 0)
      })
      zhichuzhangdanList(params).then(res => {
        this.expenseCount = res.count
        this.totalExpense = res.data.reduce((sum, item) => sum + Number(item.jine || 0), 0)
      })
      licaijihuaList({ page: 1, limit: 1, yonghuId: user.id }).then(res => { this.planCount = res.count })
      beiwangluList({ page: 1, limit: 1, yonghuId: user.id }).then(res => { this.memoCount = res.count })
    },
    loadAdminStats() {
      // 先重置所有数据
      this.userCount = 0
      this.totalTransactions = 0
      this.pendingAlerts = 0
      this.highRiskCount = 0
      
      // 查询所有用户
      yonghuList({ page: 1, limit: 9999 }).then(res => {
        this.userCount = res.count
        console.log('用户总数:', res.count, '用户数据:', res.data)
      })
      // 查询所有收入账单
      shouruzhangdanList({ page: 1, limit: 9999 }).then(res => {
        this.totalTransactions += res.count
        console.log('收入账单数:', res.count, '总交易笔数现在:', this.totalTransactions)
      })
      // 查询所有支出账单
      zhichuzhangdanList({ page: 1, limit: 9999 }).then(res => {
        this.totalTransactions += res.count
        console.log('支出账单数:', res.count, '总交易笔数现在:', this.totalTransactions)
      })
      // 先查询所有预警记录，不传递过滤条件
      yujingJiluList({ page: 1, limit: 9999 }).then(res => {
        // 手动过滤待处理的
        const pending = res.data.filter(item => item.chuliZhuangtai === '待处理')
        this.pendingAlerts = pending.length
        console.log('预警记录总数:', res.count, '待处理:', pending.length)
      })
      // 先查询所有风险档案，不传递过滤条件
      yonghuFengxianList({ page: 1, limit: 9999 }).then(res => {
        // 手动过滤高风险的
        const highRisk = res.data.filter(item => item.fengxianDengji === '高风险')
        this.highRiskCount = highRisk.length
        console.log('风险档案总数:', res.count, '高风险:', highRisk.length)
      })
    }
  }
}
</script>

<style scoped>
.home-container {
  padding: 0 20px 20px 20px;
}
.card {
  text-align: center;
  margin-bottom: 20px;
  transition: all 0.3s;
}
.card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.15);
}
.income-card {
  border-left: 5px solid #67c23a;
}
.expense-card {
  border-left: 5px solid #f56c6c;
}
.admin-card {
  border-left: 5px solid #409eff;
}
.card-title {
  font-size: 16px;
  color: #666;
  margin-bottom: 15px;
  font-weight: 500;
}
.icon {
  margin-right: 5px;
  font-size: 18px;
}
.card-value {
  font-size: 32px;
  font-weight: bold;
  color: #409eff;
}
.income-value {
  color: #67c23a;
}
.expense-value {
  color: #f56c6c;
}
.admin-value {
  color: #409eff;
}
.welcome-card {
  margin-bottom: 20px;
  text-align: center;
}
.welcome-card h2 {
  margin-bottom: 15px;
  color: #333;
}
.welcome-card p {
  color: #666;
}
</style>
