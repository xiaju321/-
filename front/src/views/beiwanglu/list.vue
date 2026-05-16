<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="事件名称">
        <el-input v-model="queryParams.shijianmingcheng" placeholder="请输入事件名称" clearable></el-input>
      </el-form-item>
      <el-form-item label="提醒日期">
        <el-date-picker v-model="queryParams.tixingriqi" type="date" placeholder="选择日期" value-format="yyyy-MM-dd"></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" style="margin-bottom: 20px">
      <el-col :span="1.5"><el-button type="primary" @click="handleAdd">新增</el-button></el-col>
    </el-row>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column label="序号" width="80">
        <template slot-scope="scope">
          {{ (queryParams.page - 1) * queryParams.limit + scope.$index + 1 }}
        </template>
      </el-table-column>
      <el-table-column prop="shijianmingcheng" label="事件名称"></el-table-column>
      <el-table-column prop="neirong" label="内容"></el-table-column>
      <el-table-column prop="tixingriqi" label="提醒日期"></el-table-column>
      <el-table-column prop="tixingshijian" label="提醒时间"></el-table-column>
      <el-table-column prop="zhuangtai" label="状态"></el-table-column>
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
import { beiwangluList, beiwangluDelete } from '@/api/beiwanglu'
import AddOrUpdate from './add-or-update.vue'
import Pagination from '@/components/Pagination'

export default {
  name: 'Beiwanglu',
  components: { AddOrUpdate, Pagination },
  data() {
    return {
      tableData: [], total: 0,
      queryParams: { page: 1, limit: 10, shijianmingcheng: '', tixingriqi: '', yonghuId: null }
    }
  },
  created() {
    const user = JSON.parse(sessionStorage.getItem('user') || '{}')
    this.queryParams.yonghuId = user.id
    this.loadData()
  },
  methods: {
    loadData() {
      beiwangluList(this.queryParams).then(res => { this.tableData = res.data; this.total = res.count })
    },
    handlePagination(pagination) {
      this.queryParams.page = pagination.page
      this.queryParams.limit = pagination.limit
      this.loadData()
    },
    handleQuery() { this.queryParams.page = 1; this.loadData() },
    resetQuery() { this.queryParams = { page: 1, limit: 10, shijianmingcheng: '', tixingriqi: '', yonghuId: this.queryParams.yonghuId }; this.loadData() },
    handleAdd() { this.$refs.addOrUpdate.init() },
    handleUpdate(row) { this.$refs.addOrUpdate.init(row.id) },
    handleDelete(row) {
      this.$confirm('确定删除该数据吗？', '提示', { type: 'warning' }).then(() => {
        beiwangluDelete(row.id).then(res => {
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
