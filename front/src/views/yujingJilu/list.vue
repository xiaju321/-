<template>
  <div class="container">
    <el-form :inline="true" :model="queryParams" class="search-form">
      <el-form-item label="处理状态">
        <el-select v-model="queryParams.chuliZhuangtai" placeholder="请选择处理状态" clearable>
          <el-option label="待处理" value="待处理"></el-option>
          <el-option label="已确认" value="已确认"></el-option>
          <el-option label="已误报" value="已误报"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="预警等级">
        <el-select v-model="queryParams.yujingDengji" placeholder="请选择预警等级" clearable>
          <el-option label="提示" value="提示"></el-option>
          <el-option label="警告" value="警告"></el-option>
          <el-option label="严重" value="严重"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80"></el-table-column>
      <el-table-column prop="yujingDengji" label="预警等级" width="100">
        <template slot-scope="scope">
          <el-tag :type="getLevelType(scope.row.yujingDengji)">{{ scope.row.yujingDengji }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="yujingNeirong" label="预警内容"></el-table-column>
      <el-table-column prop="chuliZhuangtai" label="处理状态" width="100">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.chuliZhuangtai)">{{ scope.row.chuliZhuangtai }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="chuliRen" label="处理人" width="100"></el-table-column>
      <el-table-column label="发生时间" width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.fashengShijian) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180" align="center">
        <template slot-scope="scope">
          <div class="action-buttons">
            <el-button 
              size="small" 
              icon="el-icon-check" 
              type="primary"
              @click="handleProcess(scope.row)" 
              v-if="scope.row.chuliZhuangtai === '待处理'"
            >处理</el-button>
            <el-button 
              size="small" 
              icon="el-icon-view" 
              @click="handleView(scope.row)"
            >查看</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page="queryParams.page" :limit="queryParams.limit" @pagination="handlePagination" />

    <el-dialog title="处理预警" :visible.sync="processVisible" width="500px" append-to-body>
      <el-form ref="processForm" :model="processForm" label-width="100px">
        <el-form-item label="处理结果">
          <el-radio-group v-model="processForm.chuliZhuangtai">
            <el-radio label="已确认">确认预警</el-radio>
            <el-radio label="已误报">标记误报</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="处理说明">
          <el-input v-model="processForm.chuliJieguo" type="textarea" placeholder="请输入处理说明"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="processVisible = false">取消</el-button>
        <el-button type="primary" @click="submitProcess">确定</el-button>
      </span>
    </el-dialog>

    <el-dialog title="预警详情" :visible.sync="viewVisible" width="600px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="预警等级">{{ currentRow.yujingDengji }}</el-descriptions-item>
        <el-descriptions-item label="处理状态">{{ currentRow.chuliZhuangtai }}</el-descriptions-item>
        <el-descriptions-item label="预警内容" :span="2">{{ currentRow.yujingNeirong }}</el-descriptions-item>
        <el-descriptions-item label="处理人">{{ currentRow.chuliRen || '未处理' }}</el-descriptions-item>
        <el-descriptions-item label="处理时间">{{ currentRow.chuliShijian ? formatDate(currentRow.chuliShijian) : '未处理' }}</el-descriptions-item>
        <el-descriptions-item label="处理结果" :span="2">{{ currentRow.chuliJieguo || '未处理' }}</el-descriptions-item>
        <el-descriptions-item label="发生时间" :span="2">{{ formatDate(currentRow.fashengShijian) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
import { yujingJiluList, yujingJiluUpdate } from '@/api/yujingJilu'
import Pagination from '@/components/Pagination'

export default {
  name: 'YujingJilu',
  components: { Pagination },
  data() {
    return {
      tableData: [],
      total: 0,
      queryParams: { page: 1, limit: 10, chuliZhuangtai: '', yujingDengji: '', yonghuId: null },
      processVisible: false,
      viewVisible: false,
      processForm: {},
      currentRow: {}
    }
  },
  created() {
    const user = JSON.parse(sessionStorage.getItem('user') || '{}')
    this.queryParams.yonghuId = user.id
    this.loadData()
  },
  methods: {
    loadData() {
      yujingJiluList(this.queryParams).then(res => {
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
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      this.queryParams = { page: 1, limit: 10, chuliZhuangtai: '', yujingDengji: '', yonghuId: user.id }
      this.loadData()
    },
    handleProcess(row) {
      this.processForm = { id: row.id, chuliZhuangtai: '', chuliJieguo: '' }
      this.processVisible = true
    },
    submitProcess() {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      this.processForm.chuliRen = user.xingming
      this.processForm.chuliShijian = new Date()
      yujingJiluUpdate(this.processForm).then(res => {
        if (res.code === 0) {
          this.$message.success('处理成功')
          this.processVisible = false
          this.loadData()
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    handleView(row) {
      this.currentRow = row
      this.viewVisible = true
    },
    getLevelType(level) {
      const map = { '提示': 'info', '警告': 'warning', '严重': 'danger' }
      return map[level] || ''
    },
    getStatusType(status) {
      const map = { '待处理': 'warning', '已确认': 'success', '已误报': 'info' }
      return map[status] || ''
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
</style>
