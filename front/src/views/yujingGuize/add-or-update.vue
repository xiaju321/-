<template>
  <el-dialog :title="title" :visible.sync="dialogVisible" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="120px">
      <el-form-item label="规则名称" prop="guizeMingcheng">
        <el-input v-model="form.guizeMingcheng" placeholder="请输入规则名称"></el-input>
      </el-form-item>
      <el-form-item label="规则类型" prop="guizeLeixing">
        <el-select v-model="form.guizeLeixing" placeholder="请选择规则类型" style="width: 100%">
          <el-option label="大额交易" value="大额交易"></el-option>
          <el-option label="频繁交易" value="频繁交易"></el-option>
          <el-option label="异常时间" value="异常时间"></el-option>
          <el-option label="异常地域" value="异常地域"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="预警条件" prop="yujingTiaojian">
        <el-input v-model="form.yujingTiaojian" placeholder="请输入预警条件(JSON格式)" type="textarea"></el-input>
      </el-form-item>
      <el-form-item label="预警等级" prop="yujingDengji">
        <el-select v-model="form.yujingDengji" placeholder="请选择预警等级" style="width: 100%">
          <el-option label="提示" value="提示"></el-option>
          <el-option label="警告" value="警告"></el-option>
          <el-option label="严重" value="严重"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="是否启用" prop="shifouQiyong">
        <el-radio-group v-model="form.shifouQiyong">
          <el-radio :label="1">启用</el-radio>
          <el-radio :label="0">禁用</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="备注" prop="beizhu">
        <el-input v-model="form.beizhu" placeholder="请输入备注" type="textarea"></el-input>
      </el-form-item>
    </el-form>
    <span slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitForm">确定</el-button>
    </span>
  </el-dialog>
</template>

<script>
import { yujingGuizeGet, yujingGuizeAdd, yujingGuizeUpdate } from '@/api/yujingGuize'

export default {
  name: 'YujingGuizeAddOrUpdate',
  data() {
    return {
      dialogVisible: false,
      title: '',
      form: {},
      rules: {
        guizeMingcheng: [{ required: true, message: '请输入规则名称', trigger: 'blur' }],
        guizeLeixing: [{ required: true, message: '请选择规则类型', trigger: 'change' }],
        yujingDengji: [{ required: true, message: '请选择预警等级', trigger: 'change' }]
      }
    }
  },
  methods: {
    init(id) {
      this.dialogVisible = true
      this.title = id ? '修改预警规则' : '新增预警规则'
      this.form = { shifouQiyong: 1 }
      if (id) {
        yujingGuizeGet(id).then(res => {
          this.form = res.data
        })
      }
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const action = this.form.id ? yujingGuizeUpdate : yujingGuizeAdd
          action(this.form).then(res => {
            if (res.code === 0) {
              this.$message.success('操作成功')
              this.dialogVisible = false
              this.$emit('refresh')
            } else {
              this.$message.error(res.msg)
            }
          })
        }
      })
    }
  }
}
</script>
