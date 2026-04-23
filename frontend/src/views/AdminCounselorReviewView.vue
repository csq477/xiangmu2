<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import * as api from '../api/counselors'
import type { AdminCounselorReviewItem } from '../api/types'

const loading = ref(false)
const rows = ref<AdminCounselorReviewItem[]>([])

async function load() {
  loading.value = true
  try {
    rows.value = await api.fetchPendingCounselors()
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '加载待审核列表失败')
  } finally {
    loading.value = false
  }
}

async function approve(row: AdminCounselorReviewItem) {
  try {
    await ElMessageBox.confirm(`确认通过咨询师 ${row.displayName} 的资质审核？`, '审核确认', { type: 'warning' })
    await api.verifyCounselor(row.counselorUserId)
    ElMessage.success('已通过审核')
    await load()
  } catch {
    // ignore cancel
  }
}

async function reject(row: AdminCounselorReviewItem) {
  try {
    await ElMessageBox.confirm(`确认驳回咨询师 ${row.displayName} 的资质审核？`, '审核确认', { type: 'warning' })
    await api.rejectCounselor(row.counselorUserId)
    ElMessage.success('已驳回审核')
    await load()
  } catch {
    // ignore cancel
  }
}

onMounted(load)
</script>

<template>
  <el-card shadow="never">
    <template #header>咨询师资质审核</template>
    <el-table v-loading="loading" :data="rows" stripe empty-text="当前无待审核咨询师">
      <el-table-column prop="displayName" label="显示名称" min-width="120" />
      <el-table-column prop="username" label="账号" min-width="120" />
      <el-table-column prop="certificateNo" label="证书编号" min-width="140">
        <template #default="{ row }">{{ row.certificateNo || '未填写' }}</template>
      </el-table-column>
      <el-table-column prop="expertise" label="擅长领域" min-width="180" show-overflow-tooltip>
        <template #default="{ row }">{{ row.expertise || '未填写' }}</template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag type="warning">{{ row.verificationStatus }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button type="success" link @click="approve(row)">通过</el-button>
          <el-button type="danger" link @click="reject(row)">驳回</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
