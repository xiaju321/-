<template>
  <el-container class="layout-container">
    <el-aside width="200px" class="aside">
      <div class="logo">财务管理系统</div>
      <el-menu
        :default-active="activeMenu"
        class="menu"
        router
      >
        <el-menu-item index="/home">
          <i class="el-icon-s-home"></i>
          <span>首页</span>
        </el-menu-item>
        <el-menu-item index="/personal">
          <i class="el-icon-user-solid"></i>
          <span>个人中心</span>
        </el-menu-item>
        <el-menu-item index="/shishiJiankong" v-if="isAdmin">
          <i class="el-icon-s-platform"></i>
          <span>实时监控</span>
        </el-menu-item>
        <el-menu-item index="/yonghu" v-if="isAdmin">
          <i class="el-icon-user"></i>
          <span>用户管理</span>
        </el-menu-item>
        <el-menu-item index="/yonghuFengxian" v-if="isAdmin">
          <i class="el-icon-warning"></i>
          <span>风险档案</span>
        </el-menu-item>
        <el-menu-item index="/zhangdanleixing" v-if="isAdmin">
          <i class="el-icon-document"></i>
          <span>账单类型</span>
        </el-menu-item>
        <el-menu-item index="/shouruzhangdan">
          <i class="el-icon-arrow-up"></i>
          <span>收入账单</span>
        </el-menu-item>
        <el-menu-item index="/zhichuzhangdan">
          <i class="el-icon-arrow-down"></i>
          <span>支出账单</span>
        </el-menu-item>
        <el-menu-item index="/licaijihua">
          <i class="el-icon-s-marketing"></i>
          <span>理财计划</span>
        </el-menu-item>
        <el-menu-item index="/tongjifenxi">
          <i class="el-icon-s-data"></i>
          <span>统计分析</span>
        </el-menu-item>
        <el-menu-item index="/beiwanglu">
          <i class="el-icon-notebook-2"></i>
          <span>备忘录</span>
        </el-menu-item>
        <el-menu-item index="/yujingGuize" v-if="isAdmin">
          <i class="el-icon-set-up"></i>
          <span>预警规则</span>
        </el-menu-item>
        <el-menu-item index="/yujingJilu">
          <i class="el-icon-bell"></i>
          <span>预警记录</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div class="header-right">
          <span class="username">{{ user.xingming }} ({{ user.zhiwei }})</span>
          <el-button type="text" @click="logout">退出</el-button>
        </div>
      </el-header>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
export default {
  name: 'Layout',
  computed: {
    user() {
      return JSON.parse(sessionStorage.getItem('user') || '{}')
    },
    isAdmin() {
      return this.user.zhiwei === '管理员'
    },
    activeMenu() {
      return this.$route.path
    }
  },
  methods: {
    logout() {
      sessionStorage.removeItem('user')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
}
.aside {
  background: #304156;
}
.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
}
.menu {
  border: none;
  background: #304156;
}
.menu .el-menu-item {
  color: #bfcbd9;
}
.menu .el-menu-item:hover,
.menu .el-menu-item.is-active {
  background: #263445;
  color: #409eff;
}
.header {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0,0,0,.1);
}
.header-right {
  display: flex;
  align-items: center;
}
.username {
  margin-right: 15px;
  color: #333;
}
.main {
  background: #f0f2f5;
}
</style>
