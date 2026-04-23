<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import * as api from '../api/counselors'
import type { CounselorDetail } from '../api/types'
import { useAuthStore } from '../stores/auth'

const route = useRoute()
const auth = useAuthStore()
const loading = ref(false)
const detail = ref<CounselorDetail | null>(null)

const professionalismScore = ref(5)
const empathyScore = ref(5)
const responsibilityScore = ref(5)
const effectivenessScore = ref(5)
const comment = ref('')
const anonymous = ref(true)
const editingRatingId = ref<number | null>(null)

const counselorId = computed(() => Number(route.params.id))

const canRate = computed(() => auth.isLoggedIn && auth.role === 'USER')

watch(
  () => detail.value?.myRating,
  (m) => {
    if (m) {
      // show latest rating as default edit target, but user can still create more
      editingRatingId.value = m.ratingId
      professionalismScore.value = m.professionalismScore
      empathyScore.value = m.empathyScore
      responsibilityScore.value = m.responsibilityScore
      effectivenessScore.value = m.effectivenessScore
      anonymous.value = m.anonymous
      comment.value = m.comment || ''
      return
    }
    startNewRating()
  },
  { immediate: true },
)

async function load() {
  loading.value = true
  try {
    detail.value = await api.fetchCounselorDetail(counselorId.value)
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '加载失败')
    detail.value = null
  } finally {
    loading.value = false
  }
}

async function submitRating() {
  if (!detail.value) return
  try {
    const payload = {
      professionalismScore: professionalismScore.value,
      empathyScore: empathyScore.value,
      responsibilityScore: responsibilityScore.value,
      effectivenessScore: effectivenessScore.value,
      anonymous: anonymous.value,
      comment: comment.value,
    }
    if (editingRatingId.value != null) {
      await api.updateRating(editingRatingId.value, payload)
      ElMessage.success('评价已更新')
    } else {
      await api.createRating(detail.value.counselorUserId, payload)
      ElMessage.success('评价已发布')
    }
    await load()
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '提交失败')
  }
}

function startNewRating() {
  editingRatingId.value = null
  professionalismScore.value = 5
  empathyScore.value = 5
  responsibilityScore.value = 5
  effectivenessScore.value = 5
  anonymous.value = true
  comment.value = ''
}

function editRating(r: any) {
  editingRatingId.value = r.id
  professionalismScore.value = r.professionalismScore
  empathyScore.value = r.empathyScore
  responsibilityScore.value = r.responsibilityScore
  effectivenessScore.value = r.effectivenessScore
  anonymous.value = !!r.anonymous
  comment.value = r.comment || ''
}

function statusLabel(s: string) {
  if (s === 'VERIFIED') return '已核验'
  if (s === 'PENDING') return '核验中'
  return '未核验'
}

onMounted(load)
watch(counselorId, load)
</script>

<template>
  <el-card v-loading="loading" shadow="never">
    <template v-if="detail">
      <h2 class="title">{{ detail.displayName }}</h2>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="证书编号">{{ detail.certificateNo || '未填写' }}</el-descriptions-item>
        <el-descriptions-item label="擅长领域">{{ detail.expertise || '未填写' }}</el-descriptions-item>
        <el-descriptions-item label="简介">{{ detail.bio || '—' }}</el-descriptions-item>
        <el-descriptions-item label="核验状态">
          <el-tag :type="detail.verificationStatus === 'VERIFIED' ? 'success' : 'info'">
            {{ statusLabel(detail.verificationStatus) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="用户均分 / 条数">
          {{ detail.avgScore?.toFixed?.(1) ?? detail.avgScore }} / {{ detail.ratingCount }}
        </el-descriptions-item>
        <el-descriptions-item label="专业性均分">{{ detail.professionalismAvg?.toFixed?.(1) ?? detail.professionalismAvg }}</el-descriptions-item>
        <el-descriptions-item label="沟通共情均分">{{ detail.empathyAvg?.toFixed?.(1) ?? detail.empathyAvg }}</el-descriptions-item>
        <el-descriptions-item label="责任心均分">{{ detail.responsibilityAvg?.toFixed?.(1) ?? detail.responsibilityAvg }}</el-descriptions-item>
        <el-descriptions-item label="效果满意度均分">{{ detail.effectivenessAvg?.toFixed?.(1) ?? detail.effectivenessAvg }}</el-descriptions-item>
      </el-descriptions>

      <div v-if="canRate" class="rate-box">
        <h3>{{ editingRatingId != null ? '编辑我的评价' : '发表新评价' }}</h3>
        <div class="rate-row">
          <span>专业性</span>
          <el-rate v-model="professionalismScore" />
        </div>
        <div class="rate-row">
          <span>沟通共情</span>
          <el-rate v-model="empathyScore" />
        </div>
        <div class="rate-row">
          <span>责任心</span>
          <el-rate v-model="responsibilityScore" />
        </div>
        <div class="rate-row">
          <span>效果满意度</span>
          <el-rate v-model="effectivenessScore" />
        </div>
        <div class="rate-row">
          <span>匿名</span>
          <el-switch v-model="anonymous" active-text="匿名" inactive-text="显示用户名" />
        </div>
        <el-input v-model="comment" type="textarea" :rows="3" maxlength="500" show-word-limit placeholder="可选短评" />
        <div style="margin-top: 12px; display: flex; gap: 12px">
          <el-button type="primary" @click="submitRating">提交</el-button>
          <el-button v-if="editingRatingId != null" @click="startNewRating">写一条新评价</el-button>
        </div>
      </div>
      <el-alert
        v-else-if="!auth.isLoggedIn"
        type="info"
        :closable="false"
        title="登录为「普通用户」后可对该咨询师评价。"
        style="margin-top: 16px"
      />
      <el-alert
        v-else
        type="warning"
        :closable="false"
        title="当前为咨询师账号，请使用普通用户账号登录后评价。"
        style="margin-top: 16px"
      />

      <h3 class="sub">近期评价</h3>
      <el-empty v-if="!detail.recentRatings?.length" description="暂无评价" />
      <el-timeline v-else>
        <el-timeline-item v-for="r in detail.recentRatings" :key="r.id" :timestamp="r.createdAt">
          <strong>{{ r.raterUsername }}</strong> 综合分 {{ r.score.toFixed(1) }}
          <div class="dim">
            专业性 {{ r.professionalismScore }} / 共情 {{ r.empathyScore }} / 责任心 {{ r.responsibilityScore }} / 效果 {{ r.effectivenessScore }}
          </div>
          <div v-if="r.updatedAt" class="dim">已编辑</div>
          <div v-if="r.comment" class="cmt">{{ r.comment }}</div>
          <div v-if="canRate && r.mine" style="margin-top: 8px">
            <el-button size="small" @click="editRating(r)">编辑</el-button>
          </div>
        </el-timeline-item>
      </el-timeline>
    </template>
  </el-card>
</template>

<style scoped>
.title {
  margin-top: 0;
}
.sub {
  margin-top: 24px;
}
.rate-box {
  margin-top: 20px;
  padding: 16px;
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
}
.rate-row {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}
.cmt {
  color: #475569;
  margin-top: 4px;
}
.dim {
  color: #64748b;
  margin-top: 4px;
}
</style>
