<template>
  <el-card class="el-card">
    <UserFormHeader />
    <el-form ref="formRef" :model="registerForm" :rules="rules">
      <el-form-item prop="email">
        <el-input v-model="registerForm.email" :prefix-icon="Message" placeholder="请输入邮箱" />
      </el-form-item>
      <el-form-item prop="username">
        <el-input v-model="registerForm.username" :prefix-icon="User" placeholder="请输入用户名" />
      </el-form-item>
      <el-form-item prop="password">
        <el-input
          v-model="registerForm.password"
          :prefix-icon="Lock"
          placeholder="请输入密码"
          show-password
        />
      </el-form-item>
      <el-form-item prop="confirmPassword">
        <el-input
          v-model="registerForm.confirmPassword"
          :prefix-icon="Lock"
          placeholder="请确认密码"
          show-password
        />
      </el-form-item>
      <el-form-item prop="verifyCode">
        <el-row justify="center">
          <el-col :span="16">
            <el-input
              v-model="registerForm.verifyCode"
              :prefix-icon="Lock"
              placeholder="请输入验证码"
              show-password
            />
          </el-col>
          <el-col :span="8">
            <el-button @click="getMailCode">获取验证码</el-button>
          </el-col>
        </el-row>
      </el-form-item>
      <el-button type="primary" round class="login" @click="submitForm">注册</el-button>
    </el-form>
  </el-card>
</template>

<script setup lang="ts">
import { Lock, Message, User } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'

import { post } from '@/api/http'
import { useAuthStore } from '@/stores/auth'
import UserFormHeader from './UserFormHeader.vue'

interface RegisterForm {
  email: string
  username: string
  password: string
  confirmPassword: string
  verifyCode: string
}

const router = useRouter()
const auth = useAuthStore()
const formRef = ref<FormInstance>()
const registerForm = reactive<RegisterForm>({
  email: '',
  username: '',
  password: '',
  confirmPassword: '',
  verifyCode: '',
})

const rules: FormRules<RegisterForm> = {
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '邮箱格式错误', trigger: 'blur' },
  ],
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    {
      validator: (_rule, value: string, callback) => {
        if (value !== registerForm.password) {
          callback(new Error('两次输入的密码不一致'))
          return
        }
        callback()
      },
      trigger: 'blur',
    },
  ],
}

async function login(): Promise<void> {
  const token = await post<string>('/register_for_email', registerForm)
  ElMessage.info('注册成功')
  auth.saveToken(token)
  // 跳转到首页
  await router.push('/')
}

async function submitForm(): Promise<void> {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) {
    return
  }
  // 判断两次数据的密码是否正确
  await login()
}

async function getMailCode(): Promise<void> {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) {
    return
  }
  // TODO 后端暂时没有开放发送邮箱验证码的接口，接口就绪后在这里调用 /send_mail_verify_code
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
