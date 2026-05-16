<template>
  <el-dialog :title="title" :visible.sync="visible" width="500px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="账单名称" prop="zhangdanmingcheng">
        <el-input v-model="form.zhangdanmingcheng" placeholder="请输入账单名称"></el-input>
      </el-form-item>
      <el-form-item label="账单类型" prop="zhangdanleixing">
        <el-select v-model="form.zhangdanleixing" placeholder="请选择账单类型">
          <el-option v-for="item in typeList" :key="item.id" :label="item.zhangdanleixingming" :value="item.id"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="金额" prop="jine">
        <el-input-number v-model="form.jine" :precision="2" :step="0.1" placeholder="请输入金额"></el-input-number>
      </el-form-item>
      <el-form-item label="登记日期" prop="dengjiriqi">
        <el-date-picker v-model="form.dengjiriqi" type="date" placeholder="选择日期" value-format="yyyy-MM-dd"></el-date-picker>
      </el-form-item>
      <el-form-item label="备注" prop="beizhu">
        <el-input v-model="form.beizhu" type="textarea" placeholder="请输入备注"></el-input>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button @click="cancel">取 消</el-button>
      <el-button type="primary" @click="submitForm">确 定</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { zhichuzhangdanGet, zhichuzhangdanAdd, zhichuzhangdanUpdate } from '@/api/zhichuzhangdan'
import { zhangdanleixingAll } from '@/api/zhangdanleixing'

export default {
  name: 'ZhichuzhangdanAddOrUpdate',
  data() {
    return {
      visible: false, title: '', typeList: [],
      form: { id: null, zhangdanmingcheng: '', zhangdanleixing: null, jine: 0, dengjiriqi: '', beizhu: '', yonghuId: null },
      rules: {
        zhangdanmingcheng: [{ required: true, message: '账单名称不能为空', trigger: 'blur' }],
        zhangdanleixing: [{ required: true, message: '账单类型不能为空', trigger: 'change' }],
        jine: [{ required: true, message: '金额不能为空', trigger: 'blur' }]
      }
    }
  },
  methods: {
    init(id) {
      zhangdanleixingAll().then(res => { this.typeList = res.data.filter(item => item.zhangdanleixing === '支出') })
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      if (id) {
        this.title = '修改支出账单'
        zhichuzhangdanGet(id).then(res => { this.form = res.data })
      } else {
        this.title = '添加支出账单'
        this.form = { yonghuId: user.id }
      }
      this.visible = true
    },
    cancel() { this.visible = false },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const promise = this.form.id ? zhichuzhangdanUpdate(this.form) : zhichuzhangdanAdd(this.form)
          promise.then(res => {
            if (res.code === 0) { this.$message.success('操作成功'); this.visible = false; this.$emit('refresh') }
            else { this.$message.error(res.msg) }
          })
        }
      })
    }
  }
}
</script>
