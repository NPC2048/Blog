<template>
  <el-card class="el-card">
    <UserFormHeader />
    <el-form ref="formRef" :model="loginForm" :rules="rules">
      <el-form-item prop="username">
        <el-input
          v-model="loginForm.username"
          :prefix-icon="User"
          placeholder="请输入用户名或邮箱"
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
      <el-row justify="space-between">
        <el-col :span="8">
          <el-form-item>
            <el-switch />
            记住我
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-popover placement="bottom" trigger="click">
            <!--            <el-button type="text" class="text-default" @click="test">用手机号找回</el-button>-->
            <!--            <el-divider />-->
            <el-button text class="text-default">用邮箱找回</el-button>
            <template #reference>
              <el-button text class="text-default">登录遇到问题？</el-button>
            </template>
          </el-popover>
        </el-col>
      </el-row>
      <el-button type="primary" round class="login" @click="submitForm">登录</el-button>
    </el-form>
  </el-card>
</template>

<script setup lang="ts">
import { Lock, User } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'

import { post } from '@/api/http'
import { useAuthStore } from '@/stores/auth'
import UserFormHeader from './UserFormHeader.vue'

interface LoginForm {
  username: string
  password: string
}

const router = useRouter()
const auth = useAuthStore()
const formRef = ref<FormInstance>()
const loginForm = reactive<LoginForm>({
  username: '',
  password: '',
})

const rules: FormRules<LoginForm> = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

async function login(): Promise<void> {
  const token = await post<string>('/login', loginForm)
  ElMessage.info('登录成功')
  auth.saveToken(token)
  // 跳转到首页
  await router.push('/')
}

async function submitForm(): Promise<void> {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) {
    return
  }
  await login()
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
