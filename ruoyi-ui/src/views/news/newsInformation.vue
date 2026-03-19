<template>
  <div class="news-information">
    <!-- 全新布局：侧边导航 + 主内容区 -->
    <div class="layout-container">
      <!-- 左侧导航栏 -->
      <aside class="sidebar">
        <div class="sidebar-header">
          <h1 class="logo">{{ systemName }}</h1>
          <div class="logo-subtitle">基于微信小程序校园活动报名与签到平台</div>
        </div>

        <nav class="sidebar-nav">
          <div class="nav-item" @click="$router.push('/dashboard')">
            <i class="el-icon-house"></i>
            <span>首页</span>
          </div>
          <div class="nav-item active">
            <i class="el-icon-news"></i>
            <span>红色资讯</span>
          </div>
          <div class="nav-item" @click="$router.push('/ProductsWeb')">
            <i class="el-icon-suitcase"></i>
            <span>旅游服务</span>
          </div>
          <div class="nav-item" @click="$router.push('/InfoWeb')">
            <i class="el-icon-phone-outline"></i>
            <span>联系我们</span>
          </div>
          <div class="nav-item" @click="handlePersonalCenterClick()">
            <i class="el-icon-user"></i>
            <span>个人中心</span>
          </div>
        </nav>

        <div class="sidebar-footer">
          <div class="user-area" v-if="!isLoggedIn">
            <button class="login-btn" @click="$router.push('/loginNews')">
              <i class="el-icon-key"></i>
              登录
            </button>
            <button class="register-btn" @click="$router.push('/register')">
              <i class="el-icon-edit"></i>
              注册
            </button>
          </div>
        </div>
      </aside>

      <!-- 主内容区 -->
      <main class="main-content">
        <!-- 顶部横幅 -->
        <div class="top-banner">
          <div class="banner-content">
            <h2 class="banner-title">红色资讯 · 传承革命精神</h2>
            <p class="banner-subtitle">了解最新红色文化动态，感受革命情怀</p>
          </div>
        </div>

        <!-- 分类展示区域 -->
        <section class="categories-section">
          <div class="section-header">
            <h3 class="section-title">
              <i class="el-icon-collection-tag"></i>
              资讯分类
            </h3>
          </div>
          <div class="categories-content" v-loading="loading">
            <div
                class="category-tag"
                v-for="category in categoriesList"
                :key="category.id"
                @click="handleCategoryClick(category)"
                :class="{ 'active': activeCategoryId === category.id }"
            >
              {{ category.name }}
            </div>

            <div class="empty-categories" v-if="categoriesList.length === 0 && !loading">
              暂无分类数据
            </div>
          </div>
        </section>

        <!-- 新闻资讯列表 -->
        <section class="news-section">
          <div class="section-header">
            <h3 class="section-title">
              <i class="el-icon-document"></i>
              资讯列表
            </h3>
            <div class="section-subtitle" v-if="activeCategoryName">
              当前分类：{{ activeCategoryName }}
            </div>
          </div>

          <div class="news-container" v-loading="loading">
            <div class="news-list">
              <div v-for="n in newsList" :key="n.id" class="news-item">
                <div class="news-content">
                  <a
                      @click="handleNewsClick(n)"
                      class="news-link"
                  >
                    <h3 class="news-title" :title="n.title">{{ n.title }}</h3>
                  </a>
                  <p class="news-summary" :title="n.summary">{{ n.summary }}</p>
                </div>
                <div class="news-meta">
                  <span class="news-date">{{ parseTime(n.publishTime, '{y}-{m}-{d}') }}</span>
                  <span class="news-views">{{ n.viewCount || 0 }}次浏览</span>
                </div>
              </div>

              <div class="empty-state" v-if="newsList.length === 0 && !loading">
                <div class="empty-icon"><i class="el-icon-document"></i></div>
                <div class="empty-text">暂无新闻数据</div>
              </div>
            </div>
          </div>

          <div class="news-pagination" v-if="total > 0">
            <pagination
                :total="total"
                :page.sync="queryParams.pageNum"
                @pagination="getList"
                :limit="20"
                layout="prev, pager, next, jumper"
            />
          </div>
        </section>

        <!-- 联系我们 -->
        <footer class="contact-footer" v-loading="contactLoading">
          <h2 class="section-title">联系我们</h2>
          <div class="contact-body" v-if="contactInfo">
            <p v-if="contactInfo.phone">客服电话：{{ contactInfo.phone }}</p>
            <p v-if="contactInfo.email">邮箱：{{ contactInfo.email }}</p>
            <p v-if="contactInfo.address">地址：{{ contactInfo.address }}</p>
          </div>
          <div class="contact-body" v-else>
            <p>暂无联系信息</p>
          </div>
        </footer>

        <!-- 底部版权信息 -->
        <div class="footer-copyright">
          <p v-if="copyrightInfo">{{ copyrightInfo }}</p>
          <p v-else>© {{ new Date().getFullYear() }} 基于微信小程序校园活动报名与签到平台 版权所有</p>
          <p v-if="recordNumber" class="record-number">备案号：{{ recordNumber }}</p>
        </div>
      </main>
    </div>
  </div>
</template>

<script>
import { listNews } from '@/api/system/news'
import { parseTime } from '@/utils'
import { listCategories } from "@/api/system/categories"
import { listSystemConfig } from "@/api/system/systemConfig"
import { listInfo } from '@/api/system/info'

export default {
  name: 'NewsDashboard',
  data() {
    return {
      // 登录状态
      isLoggedIn: false,
      loading: true,
      total: 0,
      newsList: [],
      categoriesList: [],
      activeCategoryId: '', // 当前选中的分类ID
      activeCategoryName: '', // 当前选中的分类名称
      // 系统配置相关数据
      systemConfig: {},        // 系统配置信息
      configLoading: true,     // 配置加载状态
      systemName: '',          // 系统名称
      recordNumber: '',        // 系统备案号
      copyrightInfo: '',        // 版权信息
      // 联系我们相关数据
      contactInfo: null,        // 联系信息
      contactLoading: true,     // 联系信息加载状态
      queryParams: {
        pageNum: 1,
        pageSize: 20,
        categoryId: '' // 用于分类筛选的参数
      }
    }
  },
  created() {
    this.checkLoginStatus()
    this.getList()
    this.getCategoriesList()
    this.getSystemConfig()
    this.getContactInfo()
  },
  methods: {
    // 检查登录状态
    checkLoginStatus() {
      const token = this.$store.getters.token
      this.isLoggedIn = !!token
    },
    getList() {
      this.loading = true
      listNews(this.queryParams).then(response => {
        this.newsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 查询新闻分类列表 */
    getCategoriesList() {
      this.loading = true
      listCategories(this.queryParams).then(response => {
        this.categoriesList = response.rows
        this.loading = false
      })
    },
    getSystemConfig() {
      this.configLoading = true
      listSystemConfig({}).then(response => {
        // 假设接口返回系统配置列表，取第一条数据
        if (response.rows && response.rows.length > 0) {
          this.systemConfig = response.rows[0]
          this.systemName = this.systemConfig.name || '新闻资讯平台'
          this.recordNumber = this.systemConfig.recordNumber || ''
          this.copyrightInfo = this.systemConfig.copyrightInfo || ''
        } else {
          // 默认值
          this.systemName = '新闻资讯平台'
        }
        this.configLoading = false
      }).catch(error => {
        console.error('获取系统配置失败', error)
        this.systemName = '新闻资讯平台'
        this.configLoading = false
      })
    },

    /** 处理分类点击事件 */
    handleCategoryClick(category) {
      // 如果点击的是当前选中的分类，则取消选中
      if (this.activeCategoryId === category.id) {
        this.activeCategoryId = ''
        this.activeCategoryName = ''
        this.queryParams.categoryId = ''
      } else {
        this.activeCategoryId = category.id
        this.activeCategoryName = category.name
        this.queryParams.categoryId = category.id
      }

      // 重置页码并重新获取新闻列表
      this.queryParams.pageNum = 1
      this.getList()
    },

    /** 处理新闻点击事件 */
    handleNewsClick(news) {
      // 直接跳转到新闻详情页
      this.$router.push({
        name: 'NewsDetails',
        params: { id: news.id },
        meta: { list: this.newsList }
      })
    },

    /** 处理个人中心点击事件 */
    handlePersonalCenterClick() {
      // 检查用户是否已登录
      const token = this.$store.getters.token
      if (!token) {
        // 未登录，跳转到登录页面
        this.$router.push('/loginNews')
      } else {
        // 已登录，跳转到个人中心页面
        this.$router.push('/personalCenter')
      }
    },
    // 获取联系信息
    getContactInfo() {
      this.contactLoading = true
      listInfo({}).then(response => {
        if (response.rows && response.rows.length > 0) {
          // 取第一条联系信息数据
          this.contactInfo = response.rows[0]
        } else {
          this.contactInfo = null
        }
        this.contactLoading = false
      }).catch(error => {
        console.error('获取联系信息失败', error)
        this.contactInfo = null
        this.contactLoading = false
      })
    }
  }
}
</script>

<style scoped>
/* ===== 基础布局样式 ===== */
.news-information {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0f0 0%, #f0ebeb 100%);
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
}

.layout-container {
  display: flex;
  min-height: 100vh;
}

/* ===== 侧边栏样式 ===== */
.sidebar {
  width: 280px;
  min-height: 100vh;
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  color: white;
  display: flex;
  flex-direction: column;
  box-shadow: 4px 0 20px rgba(211, 47, 47, 0.2);
  position: fixed;
  left: 0;
  top: 0;
  z-index: 1000;
}

.sidebar-header {
  padding: 30px 24px 20px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.logo {
  font-size: 24px;
  font-weight: 700;
  margin: 0 0 8px 0;
  color: white;
}

.logo-subtitle {
  font-size: 12px;
  opacity: 0.8;
  font-weight: 300;
}

.sidebar-nav {
  flex: 1;
  padding: 20px 0;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 16px 24px;
  cursor: pointer;
  transition: all 0.3s ease;
  border-left: 4px solid transparent;
}

.nav-item:hover {
  background: rgba(255, 255, 255, 0.1);
  border-left-color: rgba(255, 255, 255, 0.3);
}

.nav-item.active {
  background: rgba(255, 255, 255, 0.15);
  border-left-color: white;
}

.nav-item i {
  width: 24px;
  text-align: center;
  margin-right: 12px;
  font-size: 18px;
}

.nav-item span {
  font-size: 15px;
  font-weight: 500;
}

.sidebar-footer {
  padding: 20px 24px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
}

.user-area {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.login-btn, .register-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 10px 16px;
  border: none;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.login-btn {
  background: rgba(255, 255, 255, 0.2);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.3);
}

.login-btn:hover {
  background: rgba(255, 255, 255, 0.3);
  transform: translateY(-1px);
}

.register-btn {
  background: white;
  color: #d32f2f;
  border: 1px solid white;
}

.register-btn:hover {
  background: rgba(255, 255, 255, 0.9);
  transform: translateY(-1px);
}

/* ===== 主内容区样式 ===== */
.main-content {
  flex: 1;
  margin-left: 280px;
  min-height: 100vh;
}

/* ===== 顶部横幅样式 ===== */
.top-banner {
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  color: white;
  padding: 60px 40px;
  text-align: center;
}

.banner-content {
  max-width: 800px;
  margin: 0 auto;
}

.banner-title {
  font-size: 32px;
  font-weight: 700;
  margin: 0 0 16px 0;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.3);
}

.banner-subtitle {
  font-size: 18px;
  opacity: 0.9;
  margin: 0;
  font-weight: 300;
}

/* ===== 分类区域样式 ===== */
.categories-section {
  background: white;
  margin: 30px;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.section-header {
  padding: 24px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  border-bottom: 1px solid #e0e0e0;
}

.section-title {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 20px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.section-title i {
  color: #d32f2f;
  font-size: 24px;
}

.categories-content {
  padding: 24px;
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.category-tag {
  background: #f8f9fa;
  border: 1px solid #e0e0e0;
  border-radius: 20px;
  padding: 8px 20px;
  font-size: 14px;
  color: #666;
  cursor: pointer;
  transition: all 0.3s ease;
}

.category-tag:hover {
  background: #e9ecef;
  transform: translateY(-1px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.category-tag.active {
  background: #d32f2f;
  color: white;
  border-color: #d32f2f;
  box-shadow: 0 2px 8px rgba(211, 47, 47, 0.3);
}

.empty-categories {
  width: 100%;
  text-align: center;
  padding: 40px;
  color: #999;
  font-size: 14px;
}

/* ===== 新闻列表样式 ===== */
.news-section {
  background: white;
  margin: 30px;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.news-section .section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.section-subtitle {
  font-size: 14px;
  color: #d32f2f;
  background: rgba(211, 47, 47, 0.1);
  padding: 6px 12px;
  border-radius: 6px;
  font-weight: 500;
}

.news-container {
  padding: 0 24px;
}

.news-list {
  display: flex;
  flex-direction: column;
  gap: 0;
}

.news-item {
  padding: 24px 0;
  border-bottom: 1px solid #f0f0f0;
  transition: all 0.3s ease;
}

.news-item:hover {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 24px;
  margin: 0 -24px;
}

.news-item:last-child {
  border-bottom: none;
}

.news-content {
  margin-bottom: 16px;
}

.news-link {
  text-decoration: none;
  color: inherit;
}

.news-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin: 0 0 12px 0;
  line-height: 1.4;
  transition: color 0.3s ease;
}

.news-item:hover .news-title {
  color: #d32f2f;
}

.news-summary {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.news-meta {
  display: flex;
  gap: 20px;
  font-size: 12px;
  color: #999;
}

.news-date {
  color: #d32f2f;
  font-weight: 500;
}

.empty-state {
  text-align: center;
  padding: 60px 40px;
  color: #999;
}

.empty-icon {
  margin-bottom: 16px;
}

.empty-icon i {
  font-size: 48px;
  opacity: 0.5;
}

.empty-text {
  font-size: 14px;
}

.news-pagination {
  margin: 24px 0;
  text-align: center;
}

/* ===== 联系我们样式 ===== */
.contact-footer {
  background: linear-gradient(135deg, #2c3e50 0%, #34495e 100%);
  color: white;
  padding: 60px 40px;
  text-align: center;
  margin: 30px;
  border-radius: 16px;
}

.contact-footer .section-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 24px;
  color: white;
}

.contact-body p {
  font-size: 16px;
  margin: 8px 0;
  opacity: 0.9;
}

/* ===== 底部版权信息 ===== */
.footer-copyright {
  text-align: center;
  padding: 30px;
  color: #666;
  font-size: 14px;
  background: white;
  margin: 30px;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}

.footer-copyright p {
  margin: 8px 0;
}

.record-number {
  color: #999;
  font-size: 12px;
}

/* ===== 响应式设计 ===== */
@media (max-width: 1024px) {
  .sidebar {
    width: 240px;
  }

  .main-content {
    margin-left: 240px;
  }
}

@media (max-width: 768px) {
  .sidebar {
    width: 100%;
    height: auto;
    position: relative;
  }

  .main-content {
    margin-left: 0;
  }

  .layout-container {
    flex-direction: column;
  }

  .categories-section,
  .news-section,
  .contact-footer,
  .footer-copyright {
    margin: 20px;
  }

  .top-banner {
    padding: 40px 20px;
  }

  .banner-title {
    font-size: 24px;
  }

  .banner-subtitle {
    font-size: 16px;
  }
}

@media (max-width: 480px) {
  .categories-content {
    justify-content: center;
  }

  .section-header {
    flex-direction: column;
    gap: 12px;
    align-items: flex-start;
  }

  .news-meta {
    flex-direction: column;
    gap: 8px;
  }

  .news-item:hover {
    margin: 0;
    padding: 16px 0;
  }
}
</style>
