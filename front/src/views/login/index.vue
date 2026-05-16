<template>
  <div class="login-container">
    <div class="background-elements">
      <div class="floating-icon icon-1">💰</div>
      <div class="floating-icon icon-2">📊</div>
      <div class="floating-icon icon-3">📈</div>
      <div class="floating-icon icon-4">💹</div>
      <div class="floating-icon icon-5">💵</div>
      <div class="floating-icon icon-6">🏦</div>
      <div class="floating-icon icon-7">📉</div>
      <div class="floating-icon icon-8">💸</div>
    </div>
    <div class="login-card">
      <div class="login-header">
        <div class="logo-icon">💰</div>
        <h2>财务管理系统</h2>
        <p>管理您的财务，开启财富之旅</p>
      </div>
      <el-form ref="loginForm" :model="loginForm" :rules="rules" class="login-form" @keyup.enter.native="handleLogin">
        <el-form-item prop="zhanghao">
          <el-input v-model="loginForm.zhanghao" placeholder="请输入账号" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item prop="mima">
          <el-input v-model="loginForm.mima" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" @click="handleLogin">登录</el-button>
        </el-form-item>
      </el-form>
      <div class="login-footer">
        <span>还没有账号？</span>
        <a class="register-link" @click="goRegister">立即注册</a>
      </div>
      <div class="admin-link">
        <a @click="goAdminLogin">管理员登录</a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        zhanghao: '',
        mima: ''
      },
      rules: {
        zhanghao: [{ required: true, message: '请输入账号', trigger: 'blur' }],
        mima: [{ required: true, message: '请输入密码', trigger: 'blur' }]
      }
    }
  },
  methods: {
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.$http.post('/yonghu/login', this.loginForm).then(res => {
            if (res.code === 0) {
              this.$message.success('登录成功')
              sessionStorage.setItem('user', JSON.stringify(res.data))
              this.$router.push('/')
            } else {
              this.$message.error(res.msg)
            }
          }).catch(error => {
            console.error('登录失败:', error)
            this.$message.error('登录失败，请检查网络或后端服务是否启动')
          })
        }
      })
    },
    goRegister() {
      this.$router.push('/register')
    },
    goAdminLogin() {
      this.$router.push('/admin-login')
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 50%, #f093fb 100%);
  position: relative;
  overflow: hidden;
}

.background-elements {
  position: absolute;
  width: 100%;
  height: 100%;
  pointer-events: none;
}

.floating-icon {
  position: absolute;
  font-size: 40px;
  opacity: 0.3;
  animation: float 6s ease-in-out infinite;
}

.icon-1 { top: 10%; left: 10%; animation-delay: 0s; }
.icon-2 { top: 20%; right: 15%; animation-delay: 0.5s; }
.icon-3 { bottom: 30%; left: 20%; animation-delay: 1s; }
.icon-4 { top: 60%; right: 25%; animation-delay: 1.5s; }
.icon-5 { bottom: 15%; right: 10%; animation-delay: 2s; }
.icon-6 { top: 40%; left: 5%; animation-delay: 2.5s; }
.icon-7 { bottom: 50%; left: 80%; animation-delay: 3s; }
.icon-8 { top: 15%; left: 70%; animation-delay: 3.5s; }

@keyframes float {
  0%, 100% { transform: translateY(0px) rotate(0deg); }
  50% { transform: translateY(-20px) rotate(10deg); }
}

.login-card {
  width: 420px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  padding: 50px 40px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.2);
  position: relative;
  z-index: 1;
}

.login-header {
  text-align: center;
  margin-bottom: 40px;
}

.logo-icon {
  font-size: 56px;
  margin-bottom: 15px;
  animation: bounce 2s ease-in-out infinite;
}

@keyframes bounce {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-10px); }
}

.login-header h2 {
  font-size: 28px;
  color: #303133;
  margin-bottom: 8px;
  font-weight: 600;
}

.login-header p {
  font-size: 14px;
  color: #909399;
  margin: 0;
}

.login-form {
  margin-bottom: 30px;
}

.login-form >>> .el-input__inner {
  height: 48px;
  border-radius: 10px;
  border-color: #e4e7ed;
  font-size: 15px;
  background: rgba(255, 255, 255, 0.8);
}

.login-form >>> .el-input__inner:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.login-btn {
  width: 100%;
  height: 48px;
  border-radius: 10px;
  font-size: 16px;
  font-weight: 500;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  margin-top: 10px;
  transition: all 0.3s ease;
}

.login-btn:hover {
  background: linear-gradient(135deg, #5a6fd6 0%, #6a4190 100%);
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(102, 126, 234, 0.4);
}

.login-footer {
  text-align: center;
  padding-top: 15px;
  border-top: 1px solid #f0f0f0;
}

.login-footer span {
  color: #909399;
  font-size: 14px;
}

.register-link {
  color: #409eff;
  font-size: 14px;
  text-decoration: none;
  cursor: pointer;
  margin-left: 5px;
  font-weight: 500;
}

.register-link:hover {
  color: #66b1ff;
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
