<template>
  <el-dialog :title="title" :visible.sync="visible" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="账号" prop="zhanghao">
        <el-input v-model="form.zhanghao" placeholder="请输入账号"></el-input>
      </el-form-item>
      <el-form-item label="密码" prop="mima">
        <el-input v-model="form.mima" type="password" placeholder="请输入密码"></el-input>
      </el-form-item>
      <el-form-item label="姓名" prop="xingming">
        <el-input v-model="form.xingming" placeholder="请输入姓名"></el-input>
      </el-form-item>
      <el-form-item label="性别" prop="xingbie">
        <el-radio-group v-model="form.xingbie">
          <el-radio label="男"></el-radio>
          <el-radio label="女"></el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="手机" prop="shouji">
        <el-input v-model="form.shouji" placeholder="请输入手机"></el-input>
      </el-form-item>
      <el-form-item label="邮箱" prop="youxiang">
        <el-input v-model="form.youxiang" placeholder="请输入邮箱"></el-input>
      </el-form-item>
      <el-form-item label="身份" prop="zhiwei">
        <el-select v-model="form.zhiwei" placeholder="请选择身份">
          <el-option label="管理员" value="管理员"></el-option>
          <el-option label="用户" value="用户"></el-option>
        </el-select>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button @click="cancel">取 消</el-button>
      <el-button type="primary" @click="submitForm">确 定</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { yonghuGet, yonghuAdd, yonghuUpdate } from '@/api/yonghu'

export default {
  name: 'YonghuAddOrUpdate',
  data() {
    return {
      visible: false,
      title: '',
      form: {
        id: null,
        zhanghao: '',
        mima: '',
        xingming: '',
        xingbie: '',
        shouji: '',
        youxiang: '',
        zhiwei: ''
      },
      rules: {
        zhanghao: [{ required: true, message: '账号不能为空', trigger: 'blur' }],
        mima: [{ required: true, message: '密码不能为空', trigger: 'blur' }],
        xingming: [{ required: true, message: '姓名不能为空', trigger: 'blur' }]
      }
    }
  },
  methods: {
    init(id) {
      if (id) {
        this.title = '修改用户'
        yonghuGet(id).then(res => {
          this.form = res.data
        })
      } else {
        this.title = '添加用户'
        this.form = {}
      }
      this.visible = true
    },
    cancel() {
      this.visible = false
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const promise = this.form.id ? yonghuUpdate(this.form) : yonghuAdd(this.form)
          promise.then(res => {
            if (res.code === 0) {
              this.$message.success('操作成功')
              this.visible = false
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
