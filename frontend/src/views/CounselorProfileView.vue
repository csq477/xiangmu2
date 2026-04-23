<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import * as api from '../api/counselors'

const loading = ref(false)
const saving = ref(false)

const form = reactive({
  displayName: '',
  certificateNo: '',
  expertise: '',
  bio: '',
})

async function load() {
  loading.value = true
  try {
    const d = await api.fetchMyProfile()
    form.displayName = d.displayName
    form.certificateNo = d.certificateNo || ''
    form.expertise = d.expertise || ''
    form.bio = d.bio || ''
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '加载失败')
  } finally {
    loading.value = false
  }
}

async function save() {
  saving.value = true
  try {
    await api.updateMyProfile({
      displayName: form.displayName,
      certificateNo: form.certificateNo || null,
      expertise: form.expertise || null,
      bio: form.bio || null,
    })
    ElMessage.success('已保存')
    await load()
  } catch (e: unknown) {
    ElMessage.error(e instanceof Error ? e.message : '保存失败')
  } finally {
    saving.value = false
  }
}

onMounted(load)
</script>

<template>
  <el-card v-loading="loading" shadow="never">
    <template #header>维护我的公开档案</template>
    <p class="hint">请如实填写证书编号与擅长领域；证书编号在系统内不可与其他咨询师重复。</p>
    <el-form label-width="100px" style="max-width: 560px" @submit.prevent="save">
      <el-form-item label="显示名称" required>
        <el-input v-model="form.displayName" maxlength="128" show-word-limit />
      </el-form-item>
      <el-form-item label="证书编号">
        <el-input v-model="form.certificateNo" maxlength="128" placeholder="可后续补充" clearable />
      </el-form-item>
      <el-form-item label="擅长领域">
        <el-input
          v-model="form.expertise"
          type="textarea"
          :rows="2"
          maxlength="512"
          show-word-limit
          placeholder="如：焦虑、青少年、家庭治疗等"
        />
      </el-form-item>
      <el-form-item label="个人简介">
        <el-input v-model="form.bio" type="textarea" :rows="4" maxlength="2000" show-word-limit />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" native-type="submit" :loading="saving">保存</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<style scoped>
.hint {
  color: #64748b;
  font-size: 14px;
  margin-bottom: 16px;
}
</style>
