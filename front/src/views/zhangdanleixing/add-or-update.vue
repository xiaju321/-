<template>
  <el-dialog :title="title" :visible.sync="visible" width="500px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="账单类型" prop="zhangdanleixing">
        <el-select v-model="form.zhangdanleixing" placeholder="请选择类型">
          <el-option label="收入" value="收入"></el-option>
          <el-option label="支出" value="支出"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="类型名称" prop="zhangdanleixingming">
        <el-input v-model="form.zhangdanleixingming" placeholder="请输入类型名称"></el-input>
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
import { zhangdanleixingGet, zhangdanleixingAdd, zhangdanleixingUpdate } from '@/api/zhangdanleixing'

export default {
  name: 'ZhangdanleixingAddOrUpdate',
  data() {
    return {
      visible: false, title: '',
      form: { id: null, zhangdanleixing: '', zhangdanleixingming: '', beizhu: '' },
      rules: {
        zhangdanleixing: [{ required: true, message: '账单类型不能为空', trigger: 'change' }],
        zhangdanleixingming: [{ required: true, message: '类型名称不能为空', trigger: 'blur' }]
      }
    }
  },
  methods: {
    init(id) {
      if (id) {
        this.title = '修改账单类型'
        zhangdanleixingGet(id).then(res => { this.form = res.data })
      } else {
        this.title = '添加账单类型'
        this.form = {}
      }
      this.visible = true
    },
    cancel() { this.visible = false },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const promise = this.form.id ? zhangdanleixingUpdate(this.form) : zhangdanleixingAdd(this.form)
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
