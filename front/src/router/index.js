import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue')
  },
  {
    path: '/admin-login',
    name: 'AdminLogin',
    component: () => import('@/views/login/admin.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/login/register.vue')
  },
  {
    path: '/',
    name: 'Layout',
    component: () => import('@/views/Layout.vue'),
    redirect: '/home',
    children: [
      { path: '/home', name: 'Home', component: () => import('@/views/Home.vue') },
      { path: '/personal', name: 'Personal', component: () => import('@/views/personal/index.vue') },
      { path: '/yonghu', name: 'Yonghu', component: () => import('@/views/yonghu/list.vue') },
      { path: '/zhangdanleixing', name: 'Zhangdanleixing', component: () => import('@/views/zhangdanleixing/list.vue') },
      { path: '/shouruzhangdan', name: 'Shouruzhangdan', component: () => import('@/views/shouruzhangdan/list.vue') },
      { path: '/zhichuzhangdan', name: 'Zhichuzhangdan', component: () => import('@/views/zhichuzhangdan/list.vue') },
      { path: '/licaijihua', name: 'Licaijihua', component: () => import('@/views/licaijihua/list.vue') },
      { path: '/tongjifenxi', name: 'Tongjifenxi', component: () => import('@/views/tongjifenxi/list.vue') },
      { path: '/beiwanglu', name: 'Beiwanglu', component: () => import('@/views/beiwanglu/list.vue') },
      { path: '/yujingGuize', name: 'YujingGuize', component: () => import('@/views/yujingGuize/list.vue') },
      { path: '/yujingJilu', name: 'YujingJilu', component: () => import('@/views/yujingJilu/list.vue') },
      { path: '/yonghuFengxian', name: 'YonghuFengxian', component: () => import('@/views/yonghuFengxian/list.vue') },
      { path: '/shishiJiankong', name: 'ShishiJiankong', component: () => import('@/views/shishiJiankong/list.vue') }
    ]
  }
]

const router = new VueRouter({
  mode: 'hash',
  routes
})

router.beforeEach((to, from, next) => {
  if (to.path === '/login' || to.path === '/register' || to.path === '/admin-login') {
    next()
  } else {
    const user = sessionStorage.getItem('user')
    if (!user) {
      next('/login')
    } else {
      next()
    }
  }
})

export default router
