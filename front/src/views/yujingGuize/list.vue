<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="规则名称">
        <el-input v-model="queryParams.guizeMingcheng" placeholder="请输入规则名称" clearable></el-input>
      </el-form-item>
      <el-form-item label="规则类型">
        <el-select v-model="queryParams.guizeLeixing" placeholder="请选择规则类型" clearable>
          <el-option label="大额交易" value="大额交易"></el-option>
          <el-option label="频繁交易" value="频繁交易"></el-option>
          <el-option label="异常时间" value="异常时间"></el-option>
          <el-option label="异常地域" value="异常地域"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" style="margin-bottom: 20px">
      <el-col :span="1.5"><el-button type="primary" @click="handleAdd" v-if="isAdmin">新增</el-button></el-col>
    </el-row>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80"></el-table-column>
      <el-table-column prop="guizeMingcheng" label="规则名称"></el-table-column>
      <el-table-column prop="guizeLeixing" label="规则类型">
        <template slot-scope="scope">
          <el-tag :type="getType(scope.row.guizeLeixing)">{{ scope.row.guizeLeixing }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="yujingDengji" label="预警等级">
        <template slot-scope="scope">
          <el-tag :type="getLevelType(scope.row.yujingDengji)">{{ scope.row.yujingDengji }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="shifouQiyong" label="状态">
        <template slot-scope="scope">
          <el-tag :type="scope.row.shifouQiyong === 1 ? 'success' : 'info'">
            {{ scope.row.shifouQiyong === 1 ? '已启用' : '已禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="beizhu" label="备注"></el-table-column>
      <el-table-column label="操作" width="160" align="center" v-if="isAdmin">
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
import { yujingGuizeList, yujingGuizeDelete } from '@/api/yujingGuize'
import AddOrUpdate from './add-or-update.vue'
import Pagination from '@/components/Pagination'

export default {
  name: 'YujingGuize',
  components: { AddOrUpdate, Pagination },
  data() {
    return {
      tableData: [],
      total: 0,
      queryParams: { page: 1, limit: 10, guizeMingcheng: '', guizeLeixing: '' }
    }
  },
  computed: {
    isAdmin() {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      return user.zhiwei === '管理员'
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      yujingGuizeList(this.queryParams).then(res => {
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
      this.queryParams = { page: 1, limit: 10, guizeMingcheng: '', guizeLeixing: '' }
      this.loadData()
    },
    handleAdd() {
      this.$refs.addOrUpdate.init()
    },
    handleUpdate(row) {
      this.$refs.addOrUpdate.init(row.id)
    },
    handleDelete(row) {
      this.$confirm('确定删除该数据吗？', '提示', { type: 'warning' }).then(() => {
        yujingGuizeDelete(row.id).then(res => {
          if (res.code === 0) {
            this.$message.success('删除成功')
            this.loadData()
          } else {
            this.$message.error(res.msg)
          }
        })
      })
    },
    getType(type) {
      const map = { '大额交易': 'warning', '频繁交易': 'info', '异常时间': 'danger', '异常地域': 'danger' }
      return map[type] || ''
    },
    getLevelType(level) {
      const map = { '提示': 'info', '警告': 'warning', '严重': 'danger' }
      return map[level] || ''
    }
  }
}
</script>

<style scoped>
.container { padding: 20px; }
.search-form { margin-bottom: 20px; }
</style>
