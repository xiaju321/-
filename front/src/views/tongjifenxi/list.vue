<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="年月份">
        <el-input v-model="queryParams.nianyuefen" placeholder="请输入年月份" clearable></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column label="序号" width="80" align="center">
        <template slot-scope="scope">
          {{ (queryParams.page - 1) * queryParams.limit + scope.$index + 1 }}
        </template>
      </el-table-column>
      <el-table-column prop="nianyuefen" label="年月份" align="center"></el-table-column>
      <el-table-column prop="shourue" label="收入额" align="center">
        <template slot-scope="scope">
          <span :class="{ 'positive': scope.row.shourue > 0 }">{{ formatMoney(scope.row.shourue) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="zhichue" label="支出额" align="center">
        <template slot-scope="scope">
          <span :class="{ 'negative': scope.row.zhichue > 0 }">-{{ formatMoney(scope.row.zhichue) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="jieyu" label="结余" align="center">
        <template slot-scope="scope">
          <span :class="{ 'positive': scope.row.jieyu >= 0, 'negative': scope.row.jieyu < 0 }">
            {{ scope.row.jieyu >= 0 ? '+' : '' }}{{ formatMoney(scope.row.jieyu) }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="beizhu" label="备注" align="center"></el-table-column>
    </el-table>

    <div v-if="tableData.length === 0" class="empty-tip">
      <el-empty description="暂无统计数据"></el-empty>
    </div>
  </div>
</template>

<script>
import { tongjifenxiList } from '@/api/tongjifenxi'

export default {
  name: 'Tongjifenxi',
  data() {
    return {
      tableData: [],
      queryParams: { page: 1, limit: 10, nianyuefen: '', yonghuId: null }
    }
  },
  created() {
    const user = JSON.parse(sessionStorage.getItem('user') || '{}')
    if (user.zhiwei !== '管理员') {
      this.queryParams.yonghuId = user.id
    }
    this.loadData()
  },
  methods: {
    async loadData() {
      const res = await tongjifenxiList(this.queryParams)
      this.tableData = res.data || []
    },
    formatMoney(value) {
      return parseFloat(value || 0).toFixed(2)
    },
    handleQuery() {
      this.queryParams.page = 1
      this.loadData()
    },
    resetQuery() {
      this.queryParams = { page: 1, limit: 10, nianyuefen: '', yonghuId: this.queryParams.yonghuId }
      this.loadData()
    }
  }
}
</script>

<style scoped>
.container { padding: 20px; }
.search-form { margin-bottom: 20px; }
.empty-tip { padding: 40px; }
.positive { color: #67c23a; }
.negative { color: #f56c6c; }
</style>
