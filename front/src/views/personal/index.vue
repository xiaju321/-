<template>
  <div class="personal-container">
    <el-card class="profile-card">
      <div slot="header" class="card-header">
        <span class="card-title">个人中心</span>
      </div>
      
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="账号">
          <el-input v-model="form.zhanghao" disabled></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="mima">
          <el-input v-model="form.mima" type="password" placeholder="不修改请留空"></el-input>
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
        <el-form-item label="身份">
          <el-input v-model="form.zhiwei" disabled></el-input>
        </el-form-item>
        <el-form-item label="风险等级">
          <el-tag :type="getRiskType(form.fengxianDengji)">{{ form.fengxianDengji }}</el-tag>
        </el-form-item>
        <el-form-item label="交易类型">
          <el-tag :type="getTradeType(form.jiaoyiLeixing)">{{ form.jiaoyiLeixing }}</el-tag>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">保存修改</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { yonghuGet, yonghuUpdate } from '@/api/yonghu'

export default {
  name: 'PersonalCenter',
  data() {
    return {
      form: {
        id: null,
        zhanghao: '',
        mima: '',
        xingming: '',
        xingbie: '',
        shouji: '',
        youxiang: '',
        zhiwei: '',
        fengxianDengji: '',
        jiaoyiLeixing: ''
      },
      rules: {
        xingming: [{ required: true, message: '姓名不能为空', trigger: 'blur' }],
        shouji: [
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
        ],
        youxiang: [
          { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
        ]
      },
      originalForm: {}
    }
  },
  created() {
    this.loadUserData()
  },
  methods: {
    loadUserData() {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      if (user.id) {
        yonghuGet(user.id).then(res => {
          this.form = { ...res.data, mima: '' }
          this.originalForm = { ...res.data }
        })
      }
    },
    getRiskType(risk) {
      const map = { '低风险': 'success', '中风险': 'warning', '高风险': 'danger' }
      return map[risk] || 'info'
    },
    getTradeType(trade) {
      const map = { '正常': 'success', '关注': 'warning', '异常': 'danger' }
      return map[trade] || 'info'
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const updateData = { ...this.form }
          if (!updateData.mima) {
            delete updateData.mima
          }
          yonghuUpdate(updateData).then(res => {
            if (res.code === 0) {
              this.$message.success('保存成功')
              this.updateSessionStorage()
              this.loadUserData()
            } else {
              this.$message.error(res.msg)
            }
          })
        }
      })
    },
    resetForm() {
      this.form = { ...this.originalForm, mima: '' }
      this.$refs.form.clearValidate()
    },
    updateSessionStorage() {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      const updatedUser = { ...user, ...this.form }
      sessionStorage.setItem('user', JSON.stringify(updatedUser))
    }
  }
}
</script>

<style scoped>
.personal-container {
  padding: 20px;
  max-width: 800px;
  margin: 0 auto;
}

.profile-card {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.card-header {
  font-size: 18px;
  font-weight: bold;
}

.card-title {
  color: #303133;
}
</style>
