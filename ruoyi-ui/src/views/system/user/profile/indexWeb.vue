<template>
  <div class="personal-dashboard">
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
          <div class="nav-item" @click="$router.push('/newsInformation')">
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
          <div class="nav-item active">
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
          <div class="user-area logged-in" v-else>
            <div class="avatar-info">
              <div class="avatar">{{ user.userName ? user.userName.charAt(0) : '用' }}</div>
              <div class="user-name">{{ user.userName || '用户' }}</div>
            </div>
            <button class="logout-btn" @click="handleLogout">
              <i class="el-icon-switch-button"></i>
              退出登录
            </button>
          </div>
        </div>
      </aside>

      <!-- 主内容区 -->
      <main class="main-content">
        <!-- 顶部横幅 -->
        <div class="top-banner">
          <div class="banner-content">
            <h2 class="banner-title">个人中心 · 我的信息</h2>
            <p class="banner-subtitle">管理您的个人信息、修改密码等</p>
          </div>
        </div>

        <!-- 个人中心内容区域 -->
        <section class="content-section">
          <div class="section-header">
            <h3 class="section-title">
              <i class="el-icon-user"></i>
              个人信息管理
            </h3>
          </div>

          <div class="personal-content" v-loading="configLoading">
            <el-row :gutter="24">
              <el-col :span="8" :xs="24">
                <el-card class="profile-card">
                  <div slot="header" class="card-header">
                    <span>个人信息</span>
                  </div>
                  <div class="profile-info">
                    <div class="avatar-container">
                      <userAvatar :user="user" />
                    </div>
                    <ul class="info-list">
                      <li class="info-item">
                        <i class="el-icon-user"></i>
                        <span class="info-label">用户名称</span>
                        <span class="info-value">{{ user.userName || '未设置' }}</span>
                      </li>
                      <li class="info-item">
                        <i class="el-icon-phone"></i>
                        <span class="info-label">手机号码</span>
                        <span class="info-value">{{ user.phonenumber || '未设置' }}</span>
                      </li>
                      <li class="info-item">
                        <i class="el-icon-message"></i>
                        <span class="info-label">用户邮箱</span>
                        <span class="info-value">{{ user.email || '未设置' }}</span>
                      </li>
                      <li class="info-item">
                        <i class="el-icon-date"></i>
                        <span class="info-label">创建日期</span>
                        <span class="info-value">{{ user.createTime || '未知' }}</span>
                      </li>
                    </ul>
                  </div>
                </el-card>
              </el-col>

              <el-col :span="16" :xs="24">
                <el-card class="profile-card">
                  <div slot="header" class="card-header">
                    <span>基本资料</span>
                  </div>
                  <el-tabs v-model="selectedTab" class="profile-tabs">
                    <el-tab-pane label="基本资料" name="userinfo">
                      <userInfo :user="user" />
                    </el-tab-pane>
                    <el-tab-pane label="修改密码" name="resetPwd">
                      <resetPwd />
                    </el-tab-pane>
                  </el-tabs>
                </el-card>
              </el-col>
            </el-row>
          </div>
        </section>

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
import userAvatar from "./userAvatar"
import userInfo from "./userInfo"
import resetPwd from "./resetPwd"
import { getUserProfile } from "@/api/system/user"
import { listSystemConfig } from '@/api/system/systemConfig'

export default {
  name: "PersonalCenter",
  components: { userAvatar, userInfo, resetPwd },
  data() {
    return {
      user: {},
      roleGroup: {},
      postGroup: {},
      selectedTab: "userinfo",
      isLoggedIn: false, // 登录状态
      // 系统配置相关数据
      systemConfig: {},        // 系统配置信息
      configLoading: true,     // 配置加载状态
      systemName: '',          // 系统名称
      recordNumber: '',        // 系统备案号
      copyrightInfo: ''        // 版权信息
    }
  },
  created() {
    this.checkLoginStatus()
    this.getSystemConfig()

    const activeTab = this.$route.params && this.$route.params.activeTab
    if (activeTab) {
      this.selectedTab = activeTab
    }
  },
  methods: {
    // 检查登录状态
    checkLoginStatus() {
      const token = this.$store.getters.token
      this.isLoggedIn = !!token

      // 如果已登录，获取用户信息
      if (this.isLoggedIn) {
        this.getUser()
      }
    },
    // 退出登录
    handleLogout() {
      this.$modal.confirm('确定退出登录吗？').then(() => {
        this.$store.dispatch('LogOut').then(() => {
          this.$router.push('/loginNews')
        })
      }).catch(() => {})
    },
    getUser() {
      getUserProfile().then(response => {
        this.user = response.data
        this.roleGroup = response.roleGroup
        this.postGroup = response.postGroup
      })
    },
    getSystemConfig() {
      this.configLoading = true
      listSystemConfig({}).then(response => {
        // 假设接口返回系统配置列表，取第一条数据
        if (response.rows && response.rows.length > 0) {
          this.systemConfig = response.rows[0]
          this.systemName = this.systemConfig.name || '基于微信小程序校园活动报名与签到平台'
          this.recordNumber = this.systemConfig.recordNumber || ''
          this.copyrightInfo = this.systemConfig.copyrightInfo || ''
        } else {
          // 默认值
          this.systemName = '基于微信小程序校园活动报名与签到平台'
        }
        this.configLoading = false
      }).catch(error => {
        console.error('获取系统配置失败', error)
        this.systemName = '基于微信小程序校园活动报名与签到平台'
        this.configLoading = false
      })
    }
  }
}
</script>

<style scoped>
/* ===== 基础布局样式 ===== */
.personal-dashboard {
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

.login-btn, .register-btn, .logout-btn {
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

.logged-in {
  gap: 16px;
}

.avatar-info {
  display: flex;
  align-items: center;
  gap: 12px;
  background: rgba(255, 255, 255, 0.1);
  padding: 12px;
  border-radius: 8px;
}

.avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  font-weight: 600;
  color: white;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
  color: white;
}

.logout-btn {
  background: rgba(255, 255, 255, 0.1);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.2);
}

.logout-btn:hover {
  background: rgba(255, 255, 255, 0.2);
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

/* ===== 个人中心内容区域样式 ===== */
.content-section {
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

.personal-content {
  padding: 24px;
}

.profile-card {
  border: none;
  border-radius: 12px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
  margin-bottom: 0;
  transition: all 0.3s ease;
}

.profile-card:hover {
  box-shadow: 0 8px 25px rgba(211, 47, 47, 0.12);
}

.card-header {
  border-bottom: 1px solid #f0f0f0;
  padding: 16px 20px;
  background: #fafafa;
  border-radius: 12px 12px 0 0;
}

.card-header span {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.profile-info {
  padding: 20px;
}

.avatar-container {
  text-align: center;
  margin-bottom: 24px;
}

.info-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.info-item {
  display: flex;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.info-item:last-child {
  border-bottom: none;
}

.info-item i {
  width: 20px;
  color: #d32f2f;
  font-size: 16px;
  margin-right: 12px;
}

.info-label {
  flex: 1;
  font-size: 14px;
  color: #666;
}

.info-value {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.profile-tabs {
  padding: 20px;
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

  .el-col-8, .el-col-16 {
    width: 100%;
    margin-bottom: 24px;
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

  .content-section,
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

  .personal-content {
    padding: 16px;
  }
}

@media (max-width: 480px) {
  .profile-info {
    padding: 16px;
  }

  .info-item {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }

  .info-value {
    align-self: flex-start;
  }

  .avatar-info {
    flex-direction: column;
    text-align: center;
  }
}
</style>
