<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink, RouterView, useRouter } from 'vue-router'
import { useAuthStore } from './stores/auth'

const auth = useAuthStore()
const router = useRouter()
const roleLabel = computed(() => {
  if (auth.role === 'COUNSELOR') return '咨询师'
  if (auth.role === 'ADMIN') return '管理员'
  return '用户'
})

async function logout() {
  auth.clear()
  await router.replace({ name: 'home' })
}
</script>

<template>
  <el-container class="layout">
    <el-header class="header">
      <div class="brand">心理咨询资质查询与评价</div>
      <nav class="nav">
        <template v-if="!auth.isLoggedIn">
          <RouterLink to="/login">登录</RouterLink>
          <RouterLink to="/register">注册</RouterLink>
        </template>
        <template v-else>
          <RouterLink to="/">首页</RouterLink>
          <RouterLink v-if="auth.role !== 'ADMIN'" to="/counselors">咨询师查询</RouterLink>
          <RouterLink v-if="auth.role === 'COUNSELOR'" to="/counselor/profile">我的档案</RouterLink>
          <RouterLink v-if="auth.role === 'ADMIN'" to="/admin/counselors">审核管理</RouterLink>
          <span class="user">{{ auth.username }}（{{ roleLabel }}）</span>
          <el-button type="primary" link @click="logout">退出</el-button>
        </template>
      </nav>
    </el-header>
    <el-main class="main">
      <RouterView />
    </el-main>
    <el-footer class="footer">
      证书信息由咨询师自行填报，本平台不替代官方鉴定；请结合证书编号与评价综合判断，防范非正规心理咨询服务。
    </el-footer>
  </el-container>
</template>

<style scoped>
.layout {
  min-height: 100vh;
  background: #f4f6f9;
}
.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: #fff;
  border-bottom: 1px solid #e5e7eb;
  padding: 0 24px;
}
.brand {
  font-weight: 600;
  font-size: 1.05rem;
}
.nav {
  display: flex;
  align-items: center;
  gap: 16px;
}
.nav a.router-link-active {
  color: #2563eb;
  font-weight: 600;
}
.user {
  color: #64748b;
  font-size: 14px;
}
.main {
  max-width: 960px;
  margin: 0 auto;
  width: 100%;
}
.footer {
  text-align: center;
  font-size: 12px;
  color: #64748b;
  background: #fff;
  border-top: 1px solid #e5e7eb;
  line-height: 1.5;
}
</style>
