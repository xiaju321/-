<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="风险等级">
        <el-select v-model="queryParams.fengxianDengji" placeholder="请选择风险等级" clearable>
          <el-option label="低风险" value="低风险"></el-option>
          <el-option label="中风险" value="中风险"></el-option>
          <el-option label="高风险" value="高风险"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="20" style="margin-bottom: 20px">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-title">低风险用户</div>
          <div class="stat-value low-risk">{{ lowRiskCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-title">中风险用户</div>
          <div class="stat-value medium-risk">{{ mediumRiskCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-title">高风险用户</div>
          <div class="stat-value high-risk">{{ highRiskCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-title">总用户数</div>
          <div class="stat-value">{{ totalCount }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80"></el-table-column>
      <el-table-column prop="yonghuId" label="用户ID" width="100"></el-table-column>
      <el-table-column prop="fengxianDengji" label="风险等级" width="100">
        <template slot-scope="scope">
          <el-tag :type="getRiskType(scope.row.fengxianDengji)">{{ scope.row.fengxianDengji }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="fengxianFenshu" label="风险分数" width="100"></el-table-column>
      <el-table-column prop="yuepiJine" label="月均交易金额" width="140">
        <template slot-scope="scope">
          <span style="color: #409eff;">¥{{ scope.row.yuepiJine }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="zuidaDanbiJine" label="最大单笔" width="120">
        <template slot-scope="scope">
          <span style="color: #f56c6c;">¥{{ scope.row.zuidaDanbiJine }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="yujingCishu" label="预警次数" width="100"></el-table-column>
      <el-table-column prop="yichangCishu" label="异常次数" width="100"></el-table-column>
      <el-table-column label="最后更新" min-width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.zuihouGengxin) }}
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page="queryParams.page" :limit="queryParams.limit" @pagination="handlePagination" />
  </div>
</template>

<script>
import { yonghuFengxianList } from '@/api/yonghuFengxian'
import Pagination from '@/components/Pagination'

export default {
  name: 'YonghuFengxian',
  components: { Pagination },
  data() {
    return {
      tableData: [],
      total: 0,
      queryParams: { page: 1, limit: 10, fengxianDengji: '' }
    }
  },
  computed: {
    lowRiskCount() {
      return this.tableData.filter(item => item.fengxianDengji === '低风险').length
    },
    mediumRiskCount() {
      return this.tableData.filter(item => item.fengxianDengji === '中风险').length
    },
    highRiskCount() {
      return this.tableData.filter(item => item.fengxianDengji === '高风险').length
    },
    totalCount() {
      return this.tableData.length
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      yonghuFengxianList(this.queryParams).then(res => {
        this.tableData = res.data
        this.total = res.count
      })
    },
    handlePagination(pagination) {
      this.queryParams.page = pagination.page
      this.queryParams.limit = pagination.limit
      this.loadData()
    },
    handleQuery() {
      this.queryParams.page = 1
      this.loadData()
    },
    resetQuery() {
      this.queryParams = { page: 1, limit: 10, fengxianDengji: '' }
      this.loadData()
    },
    getRiskType(level) {
      const map = { '低风险': 'success', '中风险': 'warning', '高风险': 'danger' }
      return map[level] || ''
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
.search-form { margin-bottom: 20px; }
.stat-card { text-align: center; }
.stat-title { font-size: 14px; color: #666; margin-bottom: 10px; }
.stat-value { font-size: 32px; font-weight: bold; }
.low-risk { color: #67c23a; }
.medium-risk { color: #e6a23c; }
.high-risk { color: #f56c6c; }
</style>
