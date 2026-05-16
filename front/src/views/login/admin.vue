<template>
  <div class="admin-login-container">
    <div class="background-elements">
      <div class="floating-icon icon-1">⚙️</div>
      <div class="floating-icon icon-2">🔧</div>
      <div class="floating-icon icon-3">🛡️</div>
      <div class="floating-icon icon-4">📋</div>
      <div class="floating-icon icon-5">📊</div>
      <div class="floating-icon icon-6">🎯</div>
      <div class="floating-icon icon-7">📁</div>
      <div class="floating-icon icon-8">🔒</div>
    </div>
    <div class="login-card">
      <div class="login-header">
        <div class="logo-icon">👑</div>
        <h2>财务管理系统</h2>
        <p class="subtitle">管理员后台</p>
      </div>
      <el-form ref="loginForm" :model="loginForm" :rules="rules" class="login-form" @keyup.enter.native="handleLogin">
        <el-form-item prop="zhanghao">
          <el-input v-model="loginForm.zhanghao" placeholder="请输入管理员账号" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item prop="mima">
          <el-input v-model="loginForm.mima" type="password" placeholder="请输入管理员密码" prefix-icon="el-icon-lock" show-password></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" @click="handleLogin">管理员登录</el-button>
        </el-form-item>
      </el-form>
      <div class="login-footer">
        <span>返回</span>
        <a class="user-link" @click="goUserLogin">用户登录</a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AdminLogin',
  data() {
    return {
      loginForm: {
        zhanghao: '',
        mima: ''
      },
      rules: {
        zhanghao: [{ required: true, message: '请输入管理员账号', trigger: 'blur' }],
        mima: [{ required: true, message: '请输入管理员密码', trigger: 'blur' }]
      }
    }
  },
  methods: {
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.$http.post('/yonghu/login', this.loginForm).then(res => {
            if (res.code === 0) {
              const user = res.data
              if (user.zhiwei === '管理员') {
                this.$message.success('管理员登录成功')
                sessionStorage.setItem('user', JSON.stringify(user))
                this.$router.push('/home')
              } else {
                this.$message.error('请使用管理员账号登录')
              }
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
    goUserLogin() {
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.admin-login-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #1e3a5f 0%, #2d5a87 50%, #1a365d 100%);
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
  opacity: 0.25;
  animation: float 8s ease-in-out infinite;
}
.icon-1 { top: 15%; left: 8%; animation-delay: 0s; }
.icon-2 { top: 25%; right: 12%; animation-delay: 0.8s; }
.icon-3 { bottom: 25%; left: 18%; animation-delay: 1.6s; }
.icon-4 { top: 55%; right: 22%; animation-delay: 2.4s; }
.icon-5 { bottom: 12%; right: 8%; animation-delay: 3.2s; }
.icon-6 { top: 35%; left: 5%; animation-delay: 4s; }
.icon-7 { bottom: 45%; left: 78%; animation-delay: 4.8s; }
.icon-8 { top: 10%; left: 75%; animation-delay: 5.6s; }
@keyframes float {
  0%, 100% { transform: translateY(0px) rotate(0deg); }
  50% { transform: translateY(-25px) rotate(15deg); }
}
.login-card {
  width: 420px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  padding: 50px 40px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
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
  color: #1e3a5f;
  margin-bottom: 5px;
  font-weight: 700;
}
.login-header .subtitle {
  font-size: 14px;
  color: #4a6fa5;
  margin: 0;
  font-weight: 500;
}
.login-form {
  margin-bottom: 30px;
}
.login-form >>> .el-input__inner {
  height: 48px;
  border-radius: 10px;
  border-color: #d9e6f2;
  font-size: 15px;
  background: rgba(255, 255, 255, 0.8);
}
.login-form >>> .el-input__inner:focus {
  border-color: #2d5a87;
  box-shadow: 0 0 0 3px rgba(45, 90, 135, 0.15);
}
.login-btn {
  width: 100%;
  height: 48px;
  border-radius: 10px;
  font-size: 16px;
  font-weight: 600;
  background: linear-gradient(135deg, #1e3a5f 0%, #2d5a87 100%);
  border: none;
  margin-top: 10px;
  transition: all 0.3s ease;
}
.login-btn:hover {
  background: linear-gradient(135deg, #1a3352 0%, #254a70 100%);
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(30, 58, 95, 0.4);
}
.login-footer {
  text-align: center;
  padding-top: 15px;
  border-top: 1px solid #e8f0f7;
}
.login-footer span {
  color: #6b8cb5;
  font-size: 14px;
}
.user-link {
  color: #2d5a87;
  font-size: 14px;
  text-decoration: none;
  cursor: pointer;
  margin-left: 5px;
  font-weight: 600;
}
.user-link:hover {
  color: #3d7ab5;
  text-decoration: underline;
}
</style>
