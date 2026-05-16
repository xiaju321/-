<template>
  <div class="register-container">
    <div class="register-wrapper">
      <div class="register-illustration">
        <div class="illustration-content">
          <h1>开启您的财富之旅</h1>
          <p>财务管理系统，让财务管理更简单</p>
          <div class="feature-list">
            <div class="feature-item">
              <span class="feature-icon">💰</span>
              <span>收支记录</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">📊</span>
              <span>数据分析</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">📝</span>
              <span>理财规划</span>
            </div>
          </div>
        </div>
      </div>
      <div class="register-form-wrapper">
        <div class="register-header">
          <h2>注册账号</h2>
          <p>创建您的专属理财账户</p>
        </div>
        <el-form ref="registerForm" :model="registerForm" :rules="rules" class="register-form">
          <el-form-item prop="zhanghao">
            <el-input v-model="registerForm.zhanghao" placeholder="请输入账号" prefix-icon="el-icon-user"></el-input>
          </el-form-item>
          <el-form-item prop="mima">
            <el-input v-model="registerForm.mima" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password></el-input>
          </el-form-item>
          <el-form-item prop="xingming">
            <el-input v-model="registerForm.xingming" placeholder="请输入姓名" prefix-icon="el-icon-s-custom"></el-input>
          </el-form-item>
          <el-form-item prop="shouji">
            <el-input v-model="registerForm.shouji" placeholder="请输入手机号" prefix-icon="el-icon-mobile-phone"></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="register-btn" @click="handleRegister">立即注册</el-button>
          </el-form-item>
        </el-form>
        <div class="register-footer">
          <span>已有账号？</span>
          <a class="login-link" @click="goLogin">返回登录</a>
        </div>
        <div class="admin-link">
          <a @click="goAdminLogin">管理员登录</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Register',
  data() {
    return {
      registerForm: {
        zhanghao: '',
        mima: '',
        xingming: '',
        shouji: ''
      },
      rules: {
        zhanghao: [{ required: true, message: '请输入账号', trigger: 'blur' }],
        mima: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        xingming: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
      }
    }
  },
  methods: {
    handleRegister() {
      this.$refs.registerForm.validate(valid => {
        if (valid) {
          this.$http.post('/yonghu/register', this.registerForm).then(res => {
            if (res.code === 0) {
              this.$message.success('注册成功')
              this.$router.push('/login')
            } else {
              this.$message.error(res.msg)
            }
          }).catch(error => {
            console.error('注册失败:', error)
            this.$message.error('注册失败，请检查网络或后端服务是否启动')
          })
        }
      })
    },
    goLogin() {
      this.$router.push('/login')
    },
    goAdminLogin() {
      this.$router.push('/admin-login')
    }
  }
}
</script>

<style scoped>
.register-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #00c6ff 0%, #0072ff 100%);
}

.register-wrapper {
  width: 900px;
  display: flex;
  background: white;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 30px 80px rgba(0, 0, 0, 0.2);
}

.register-illustration {
  width: 45%;
  background: linear-gradient(135deg, #00c6ff 0%, #0072ff 100%);
  padding: 60px 40px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.illustration-content {
  text-align: center;
  color: white;
}

.illustration-content h1 {
  font-size: 28px;
  margin-bottom: 15px;
  font-weight: 600;
}

.illustration-content p {
  font-size: 15px;
  opacity: 0.9;
  margin-bottom: 40px;
}

.feature-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.feature-item {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  font-size: 16px;
}

.feature-icon {
  font-size: 24px;
}

.register-form-wrapper {
  width: 55%;
  padding: 50px 50px;
}

.register-header {
  text-align: left;
  margin-bottom: 35px;
}

.register-header h2 {
  font-size: 26px;
  color: #303133;
  margin-bottom: 5px;
  font-weight: 600;
}

.register-header p {
  font-size: 14px;
  color: #909399;
  margin: 0;
}

.register-form {
  margin-bottom: 25px;
}

.register-form >>> .el-input__inner {
  height: 46px;
  border-radius: 10px;
  border: 1px solid #e4e7ed;
  font-size: 14px;
  transition: all 0.3s;
}

.register-form >>> .el-input__inner:focus {
  border-color: #0072ff;
  box-shadow: 0 0 0 3px rgba(0, 114, 255, 0.1);
}

.register-btn {
  width: 100%;
  height: 46px;
  border-radius: 10px;
  font-size: 16px;
  font-weight: 500;
  background: linear-gradient(135deg, #00c6ff 0%, #0072ff 100%);
  border: none;
  margin-top: 10px;
}

.register-btn:hover {
  background: linear-gradient(135deg, #00b3e6 0%, #0066e6 100%);
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(0, 114, 255, 0.35);
}

.register-footer {
  text-align: center;
  padding-top: 15px;
}

.register-footer span {
  color: #909399;
  font-size: 14px;
}

.login-link {
  color: #0072ff;
  font-size: 14px;
  text-decoration: none;
  cursor: pointer;
  margin-left: 5px;
  font-weight: 500;
}

.login-link:hover {
  color: #0099ff;
  text-decoration: underline;
}

.admin-link {
  text-align: center;
  padding-top: 15px;
  margin-top: 10px;
  border-top: 1px dashed #e4e7ed;
}

.admin-link a {
  color: #67c23a;
  font-size: 13px;
  text-decoration: none;
  cursor: pointer;
  font-weight: 500;
}

.admin-link a:hover {
  color: #85ce61;
  text-decoration: underline;
}
</style>
