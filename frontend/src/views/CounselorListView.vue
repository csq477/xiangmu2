<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { ElMessage } from 'element-plus'
import * as api from '../api/counselors'
import type { CounselorListItem } from '../api/types'

const loading = ref(false)
const rows = ref<CounselorListItem[]>([])
const total = ref(0)

const query = reactive({
  certificateNo: '',
  expertise: '',
  minRating: undefined as number | undefined,
  page: 0,
  size: 10,
})

async function load() {
  loading.value = true
  try {
    const page = await api.fetchCounselors({
      certificateNo: query.certificateNo || undefined,
      expertise: query.expertise || undefined,
      minRating: query.minRating,
      page: query.page,
      size: query.size,
    })
    rows.value = page.content
    total.value = page.totalElements
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '加载失败')
  } finally {
    loading.value = false
  }
}

function onSearch() {
  query.page = 0
  load()
}

function statusLabel(s: string) {
  if (s === 'VERIFIED') return '已核验'
  if (s === 'PENDING') return '核验中'
  return '未核验'
}

onMounted(load)
</script>

<template>
  <el-card shadow="never">
    <template #header>咨询师查询</template>
    <el-form :inline="true" class="toolbar" @submit.prevent="onSearch">
      <el-form-item label="证书编号">
        <el-input v-model="query.certificateNo" clearable placeholder="支持模糊匹配" style="width: 200px" />
      </el-form-item>
      <el-form-item label="擅长领域">
        <el-input v-model="query.expertise" clearable placeholder="关键字" style="width: 200px" />
      </el-form-item>
      <el-form-item label="最低均分">
        <el-input-number v-model="query.minRating" :min="0" :max="5" :step="0.5" clearable />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" native-type="submit" :loading="loading">查询</el-button>
        <el-button @click="((query.certificateNo = ''), (query.expertise = ''), (query.minRating = undefined), onSearch())">
          重置
        </el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="rows" stripe empty-text="暂无数据">
      <el-table-column prop="displayName" label="显示名称" />
      <el-table-column prop="certificateNo" label="证书编号" min-width="120">
        <template #default="{ row }">{{ row.certificateNo || '—' }}</template>
      </el-table-column>
      <el-table-column prop="expertise" label="擅长领域" min-width="140" show-overflow-tooltip>
        <template #default="{ row }">{{ row.expertise || '—' }}</template>
      </el-table-column>
      <el-table-column label="核验" width="90">
        <template #default="{ row }">
          <el-tag size="small" :type="row.verificationStatus === 'VERIFIED' ? 'success' : 'info'">
            {{ statusLabel(row.verificationStatus) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="均分" width="80">
        <template #default="{ row }">{{ row.avgScore?.toFixed?.(1) ?? row.avgScore }}</template>
      </el-table-column>
      <el-table-column prop="ratingCount" label="评价数" width="80" />
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <RouterLink :to="`/counselors/${row.counselorUserId}`">详情</RouterLink>
        </template>
      </el-table-column>
    </el-table>

    <div class="pager">
      <el-pagination
        :current-page="query.page + 1"
        :page-size="query.size"
        :total="total"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next"
        background
        @current-change="(p: number) => { query.page = p - 1; load() }"
        @size-change="(s: number) => { query.size = s; query.page = 0; load() }"
      />
    </div>
  </el-card>
</template>

<style scoped>
.toolbar {
  margin-bottom: 12px;
}
.pager {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}
</style>
