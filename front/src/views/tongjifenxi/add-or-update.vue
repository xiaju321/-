<template>
  <el-dialog :title="title" :visible.sync="visible" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="年月份" prop="nianyuefen">
        <el-date-picker v-model="form.nianyuefen" type="month" placeholder="选择月份" value-format="yyyy-MM"></el-date-picker>
      </el-form-item>
      <el-form-item label="项目名称" prop="xiangmumingcheng">
        <el-input v-model="form.xiangmumingcheng" placeholder="请输入项目名称"></el-input>
      </el-form-item>
      <el-form-item label="收入额" prop="shourue">
        <el-input-number v-model="form.shourue" :precision="2" :step="0.1" placeholder="请输入收入额"></el-input-number>
      </el-form-item>
      <el-form-item label="支出额" prop="zhichue">
        <el-input-number v-model="form.zhichue" :precision="2" :step="0.1" placeholder="请输入支出额"></el-input-number>
      </el-form-item>
      <el-form-item label="结余" prop="jieyu">
        <el-input-number v-model="form.jieyu" :precision="2" :step="0.1" placeholder="请输入结余"></el-input-number>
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
import { tongjifenxiGet, tongjifenxiAdd, tongjifenxiUpdate } from '@/api/tongjifenxi'

export default {
  name: 'TongjifenxiAddOrUpdate',
  data() {
    return {
      visible: false, title: '',
      form: { id: null, nianyuefen: '', xiangmumingcheng: '', shourue: 0, zhichue: 0, jieyu: 0, beizhu: '', yonghuId: null },
      rules: {
        nianyuefen: [{ required: true, message: '年月份不能为空', trigger: 'change' }],
        xiangmumingcheng: [{ required: true, message: '项目名称不能为空', trigger: 'blur' }]
      }
    }
  },
  methods: {
    init(id) {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      if (id) {
        this.title = '修改统计分析'
        tongjifenxiGet(id).then(res => { this.form = res.data })
      } else {
        this.title = '添加统计分析'
        this.form = { yonghuId: user.id }
      }
      this.visible = true
    },
    cancel() { this.visible = false },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const promise = this.form.id ? tongjifenxiUpdate(this.form) : tongjifenxiAdd(this.form)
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
