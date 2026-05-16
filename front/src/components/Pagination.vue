<template>
  <div class="pagination-container">
    <el-pagination
      :current-page="currentPage"
      :page-size="currentLimit"
      :total="total"
      layout="total, prev, pager, next, jumper"
      @current-change="handleCurrentChange"
      @size-change="handleSizeChange"
    />
  </div>
</template>

<script>
export default {
  name: 'Pagination',
  props: {
    total: { type: Number, default: 0 },
    page: { type: Number, default: 1 },
    limit: { type: Number, default: 10 }
  },
  data() {
    return {
      currentPage: this.page,
      currentLimit: this.limit
    }
  },
  watch: {
    page(val) {
      this.currentPage = val
    },
    limit(val) {
      this.currentLimit = val
    }
  },
  methods: {
    handleCurrentChange(val) {
      this.currentPage = val
      this.$emit('pagination', { page: val, limit: this.currentLimit })
    },
    handleSizeChange(val) {
      this.currentLimit = val
      this.currentPage = 1
      this.$emit('pagination', { page: 1, limit: val })
    }
  }
}
</script>

<style scoped>
.pagination-container {
  text-align: right;
  margin-top: 20px;
}
</style>
