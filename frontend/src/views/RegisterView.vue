<script setup lang="ts">
import { reactive, ref } from 'vue'
import { RouterLink, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import * as authApi from '../api/auth'
import { useAuthStore } from '../stores/auth'
import type { Role } from '../api/types'

const router = useRouter()
const auth = useAuthStore()
const loading = ref(false)

const form = reactive({
  username: '',
  password: '',
  role: 'USER' as Role,
})

async function onSubmit() {
  loading.value = true
  try {
    const res = await authApi.register(form.username, form.password, form.role)
    auth.setSession(res)
    ElMessage.success('注册成功')
    await router.replace('/')
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '注册失败')
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <el-card class="card" shadow="never">
    <template #header>注册账号</template>
    <el-form :model="form" label-width="88px" @submit.prevent="onSubmit">
      <el-form-item label="用户名">
        <el-input v-model="form.username" autocomplete="username" />
      </el-form-item>
      <el-form-item label="密码">
        <el-input v-model="form.password" type="password" show-password autocomplete="new-password" />
        <div class="pwd-hint">密码至少 8 位，且包含大写/小写/数字/符号中的至少 3 类。</div>
      </el-form-item>
      <el-form-item label="角色">
        <el-radio-group v-model="form.role">
          <el-radio label="USER">普通用户（可评价咨询师）</el-radio>
          <el-radio label="COUNSELOR">心理咨询师（维护公开档案）</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :loading="loading" native-type="submit">注册</el-button>
        <RouterLink to="/login" style="margin-left: 12px">已有账号？登录</RouterLink>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<style scoped>
.card {
  max-width: 520px;
  margin: 24px auto;
}
.pwd-hint {
  margin-top: 6px;
  font-size: 12px;
  color: #64748b;
}
</style>
