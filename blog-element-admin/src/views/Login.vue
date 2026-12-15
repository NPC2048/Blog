<template>
  <el-card class="el-card">
    <template #header>
      <el-row justify="center">
        <el-button link>登录</el-button>
        <el-divider direction="vertical" />
        <el-button link>注册</el-button>
      </el-row>
    </template>
    <el-form ref="loginFormRef" :model="loginForm" :rules="rules">
      <el-form-item prop="username">
        <el-input
          v-model="loginForm.username"
          :prefix-icon="User"
          placeholder="用户名或邮箱"
        />
      </el-form-item>
      <el-form-item prop="password">
        <el-input
          v-model="loginForm.password"
          :prefix-icon="Lock"
          placeholder="请输入密码"
          show-password
        />
      </el-form-item>
      <el-button type="primary" round class="login" :loading="loading" @click="submitForm">
        登录
      </el-button>
    </el-form>
  </el-card>
</template>

<script setup lang="ts">
import { Lock, User } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'

import { post } from '@/api/http'
import { useAuthStore } from '@/stores/auth'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()

const loginFormRef = ref<FormInstance>()
const loading = ref(false)
const loginForm = reactive({
  username: '',
  password: '',
})

const rules: FormRules<typeof loginForm> = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

async function login(): Promise<void> {
  const token = await post<string>('/login', {
    username: loginForm.username,
    password: loginForm.password,
  })
  authStore.saveToken(token)
  ElMessage.success('登录成功')
  const redirect = typeof route.query.redirect === 'string' ? route.query.redirect : '/'
  await router.push(redirect)
}

async function submitForm(): Promise<void> {
  const valid = await loginFormRef.value?.validate().catch(() => false)
  if (!valid) {
    return
  }
  loading.value = true
  try {
    await login()
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.el-card {
  text-align: center;
  width: 350px;
  margin: 0 auto;
}

.login {
  width: 85%;
}

.text-default {
  color: #000;
}
</style>
