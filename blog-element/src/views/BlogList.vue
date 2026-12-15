<template>
  <el-card header="欢迎来到我的个人博客" class="el-card">
    <div v-for="item in list" :key="item.id">
      <el-row>
        <el-col :span="16">
          <el-row>
            <h3>{{ item.title }}</h3>
            <p class="describe">{{ item.description }}</p>
          </el-row>
          <el-row>
            <p class="content">{{ item.content }}</p>
            <p class="operator">
              <el-button text>
                <i class="ali-good" />
              </el-button>
              {{ item.upCount }}
              <el-divider direction="vertical" />
              <el-button text>
                <i class="ali-comments" />
              </el-button>
            </p>
          </el-row>
        </el-col>
        <el-col :span="8">
          <el-image src="https://dev-file.iviewui.com/5wxHCQMUyrauMCGSVEYVxHR5JmvS7DpH/large" />
        </el-col>
      </el-row>
      <el-divider />
    </div>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'
import { useRoute } from 'vue-router'

import { get } from '@/api/http'

interface BlogItem {
  id: number | string
  title: string
  description: string
  content: string
  upCount: number
}

interface BlogPage {
  records: BlogItem[]
}

const route = useRoute()
const list = ref<BlogItem[]>([])

async function getList(): Promise<void> {
  const page = await get<BlogPage>('/blog/list')
  list.value = page.records ?? []
}

onMounted(getList)
watch(() => route.fullPath, getList)
</script>

<style>
.operator {
  font-size: 12px;
  color: lightgrey;
}

.el-card {
  width: 80%;
  margin: 0 auto;
}

.describe {
  color: lightgray;
  font-size: 12px;
}

.content {
  font-size: 14px;
}
</style>
