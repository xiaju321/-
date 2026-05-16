<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="类型">
        <el-select v-model="queryParams.zhangdanleixing" placeholder="请选择类型" clearable>
          <el-option label="收入" value="收入"></el-option>
          <el-option label="支出" value="支出"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="名称">
        <el-input v-model="queryParams.zhangdanleixingming" placeholder="请输入名称" clearable></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" style="margin-bottom: 20px">
      <el-col :span="1.5">
        <el-button type="primary" @click="handleAdd">新增</el-button>
      </el-col>
    </el-row>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80"></el-table-column>
      <el-table-column prop="zhangdanleixing" label="账单类型"></el-table-column>
      <el-table-column prop="zhangdanleixingming" label="类型名称"></el-table-column>
      <el-table-column prop="beizhu" label="备注"></el-table-column>
      <el-table-column label="操作" width="160" align="center">
        <template slot-scope="scope">
          <div class="action-buttons">
            <el-button 
              size="small" 
              icon="el-icon-edit" 
              class="edit-btn"
              @click="handleUpdate(scope.row)"
            >编辑</el-button>
            <el-button 
              size="small" 
              icon="el-icon-delete" 
              class="delete-btn"
              @click="handleDelete(scope.row)"
            >删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page="queryParams.page" :limit="queryParams.limit" @pagination="handlePagination" />
    <add-or-update ref="addOrUpdate" @refresh="loadData" />
  </div>
</template>

<script>
import { zhangdanleixingList, zhangdanleixingDelete } from '@/api/zhangdanleixing'
import AddOrUpdate from './add-or-update.vue'
import Pagination from '@/components/Pagination'

export default {
  name: 'Zhangdanleixing',
  components: { AddOrUpdate, Pagination },
  data() {
    return {
      tableData: [],
      total: 0,
      queryParams: { page: 1, limit: 10, zhangdanleixing: '', zhangdanleixingming: '' }
    }
  },
  created() { this.loadData() },
  methods: {
    loadData() {
      zhangdanleixingList(this.queryParams).then(res => {
        this.tableData = res.data
        this.total = res.count
      })
    },
    handlePagination(pagination) {
      this.queryParams.page = pagination.page
      this.queryParams.limit = pagination.limit
      this.loadData()
    },
    handleQuery() { this.queryParams.page = 1; this.loadData() },
    resetQuery() { this.queryParams = { page: 1, limit: 10, zhangdanleixing: '', zhangdanleixingming: '' }; this.loadData() },
    handleAdd() { this.$refs.addOrUpdate.init() },
    handleUpdate(row) { this.$refs.addOrUpdate.init(row.id) },
    handleDelete(row) {
      this.$confirm('确定删除该数据吗？', '提示', { type: 'warning' }).then(() => {
        zhangdanleixingDelete(row.id).then(res => {
          if (res.code === 0) { this.$message.success('删除成功'); this.loadData() }
          else { this.$message.error(res.msg) }
        })
      })
    }
  }
}
</script>

<style scoped>
.container { padding: 20px; }
.search-form { margin-bottom: 20px; }
</style>
