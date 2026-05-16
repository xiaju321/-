<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="账号">
        <el-input v-model="queryParams.zhanghao" placeholder="请输入账号" clearable></el-input>
      </el-form-item>
      <el-form-item label="姓名">
        <el-input v-model="queryParams.xingming" placeholder="请输入姓名" clearable></el-input>
      </el-form-item>
      <el-form-item label="手机">
        <el-input v-model="queryParams.shouji" placeholder="请输入手机" clearable></el-input>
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
      <el-table-column prop="zhanghao" label="账号"></el-table-column>
      <el-table-column prop="xingming" label="姓名"></el-table-column>
      <el-table-column prop="xingbie" label="性别"></el-table-column>
      <el-table-column prop="shouji" label="手机"></el-table-column>
      <el-table-column prop="youxiang" label="邮箱"></el-table-column>
      <el-table-column prop="zhiwei" label="身份"></el-table-column>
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

    <pagination
      v-show="total > 0"
      :total="total"
      :page="queryParams.page"
      :limit="queryParams.limit"
      @pagination="handlePagination"
    />

    <add-or-update ref="addOrUpdate" @refresh="loadData" />
  </div>
</template>

<script>
import { yonghuList, yonghuDelete } from '@/api/yonghu'
import AddOrUpdate from './add-or-update.vue'
import Pagination from '@/components/Pagination'

export default {
  name: 'Yonghu',
  components: { AddOrUpdate, Pagination },
  data() {
    return {
      tableData: [],
      total: 0,
      queryParams: {
        page: 1,
        limit: 10,
        zhanghao: '',
        xingming: '',
        shouji: ''
      }
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      yonghuList(this.queryParams).then(res => {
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
      this.queryParams = {
        page: 1,
        limit: 10,
        zhanghao: '',
        xingming: '',
        shouji: ''
      }
      this.loadData()
    },
    handleAdd() {
      this.$refs.addOrUpdate.init()
    },
    handleUpdate(row) {
      this.$refs.addOrUpdate.init(row.id)
    },
    handleDelete(row) {
      this.$confirm('确定删除该数据吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        yonghuDelete(row.id).then(res => {
          if (res.code === 0) {
            this.$message.success('删除成功')
            this.loadData()
          } else {
            this.$message.error(res.msg)
          }
        })
      })
    }
  }
}
</script>

<style scoped>
.container {
  padding: 20px;
}
.search-form {
  margin-bottom: 20px;
}
</style>
