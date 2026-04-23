<script setup lang="ts">
import { RouterLink } from 'vue-router'
</script>

<template>
  <el-card shadow="never">
    <h2>欢迎使用</h2>
    <p>
      本系统面向公众提供<strong>心理咨询师公开档案</strong>检索：支持按<strong>证书编号</strong>、<strong>擅长领域</strong>与<strong>用户评分</strong>筛选，帮助降低信息不对称，识别缺乏资质信息的咨询服务风险。
    </p>
    <p>
      <RouterLink to="/counselors">进入咨询师查询</RouterLink>
    </p>
  </el-card>
</template>

<style scoped>
h2 {
  margin-top: 0;
}
</style>
