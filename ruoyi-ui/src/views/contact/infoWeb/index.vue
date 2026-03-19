<template>
  <div class="contact-dashboard">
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
          <div class="nav-item active">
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
            <h2 class="banner-title">联系我们 · 沟通无障碍</h2>
            <p class="banner-subtitle">如有任何问题或建议，欢迎通过以下方式与我们联系</p>
          </div>
        </div>

        <!-- 联系信息区域 -->
        <section class="contact-section">
          <div class="section-header">
            <h3 class="section-title">
              <i class="el-icon-phone-outline"></i>
              联系方式
            </h3>
          </div>

          <div class="contact-content" v-loading="isLoading">
            <div class="contact-grid">
              <!-- 电话信息 -->
              <div class="contact-card" @mouseenter="hoverIndex=1" @mouseleave="hoverIndex=0">
                <div class="contact-icon" :class="{ 'hover': hoverIndex === 1 }">
                  <i class="el-icon-phone"></i>
                </div>
                <div class="contact-info">
                  <h3>客服电话</h3>
                  <p class="contact-value">{{ contactInfo.phone || '400-123-4567' }}</p>
                  <p class="contact-note">工作时间: 9:00-18:00 (周一至周日)</p>
                </div>
              </div>

              <!-- 邮箱信息 -->
              <div class="contact-card" @mouseenter="hoverIndex=2" @mouseleave="hoverIndex=0">
                <div class="contact-icon" :class="{ 'hover': hoverIndex === 2 }">
                  <i class="el-icon-envelope"></i>
                </div>
                <div class="contact-info">
                  <h3>电子邮箱</h3>
                  <p class="contact-value">{{ contactInfo.email || 'contact@news.com' }}</p>
                  <p class="contact-note">我们将在24小时内回复您的邮件</p>
                </div>
              </div>

              <!-- 地址信息 -->
              <div class="contact-card" @mouseenter="hoverIndex=3" @mouseleave="hoverIndex=0">
                <div class="contact-icon" :class="{ 'hover': hoverIndex === 3 }">
                  <i class="el-icon-map-location"></i>
                </div>
                <div class="contact-info">
                  <h3>公司地址</h3>
                  <p class="contact-value">{{ contactInfo.address || '北京市朝阳区建国路88号新闻大厦15层' }}</p>
                  <p class="contact-note">地铁1号线/14号线大望路站A口出</p>
                </div>
              </div>
            </div>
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
import { listInfo } from '@/api/system/info' // 引入联系方式API
import { listSystemConfig } from '@/api/system/systemConfig' // 引入系统配置API
export default {
  name: 'ContactDashboard',
  data() {
    return {
      // 登录状态
      isLoggedIn: false,
      hoverIndex: 0,
      // 联系信息
      contactInfo: {
        phone: '',
        email: '',
        address: '',
        content: ''
      },
      // 系统配置相关数据
      systemConfig: {},        // 系统配置信息
      configLoading: true,     // 配置加载状态
      systemName: '',          // 系统名称
      recordNumber: '',        // 系统备案号
      copyrightInfo: '',       // 版权信息
      isLoading: false,        // 数据加载状态
    }
  },
  created() {
    this.checkLoginStatus()
    this.fetchContactInfo() // 页面加载时获取联系方式
    this.getSystemConfig() // 页面加载时获取系统配置
  },
  methods: {
    // 检查登录状态
    checkLoginStatus() {
      const token = this.$store.getters.token
      this.isLoggedIn = !!token
    },
    // 获取联系方式数据
    fetchContactInfo() {
      this.isLoading = true
      listInfo({}).then(response => {
        if (response.code === 200 && response.rows && response.rows.length > 0) {
          this.contactInfo = response.rows[0] // 假设返回单条数据
        } else {
          this.$message.error('获取联系方式失败')
        }
      }).catch(error => {
        console.error('联系方式获取错误', error)
        this.$message.error('联系方式获取失败')
      }).finally(() => {
        this.isLoading = false
      })
    },
    // 获取系统配置数据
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
    }
  }
}
</script>

<style scoped>
/* ===== 基础布局样式 ===== */
.contact-dashboard {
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

/* ===== 联系信息区域样式 ===== */
.contact-section {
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

.contact-content {
  padding: 24px;
}

.contact-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
}

.contact-card {
  background: #f8f9fa;
  border-radius: 16px;
  padding: 32px;
  transition: all 0.3s cubic-bezier(0.25, 0.46, 0.45, 0.94);
  border: 1px solid #e0e0e0;
  cursor: pointer;
  text-align: center;
}

.contact-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 16px 32px rgba(211, 47, 47, 0.15);
  border-color: rgba(211, 47, 47, 0.2);
  background: white;
}

.contact-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 32px;
  margin: 0 auto 20px;
  transition: all 0.3s ease;
}

.contact-card:hover .contact-icon {
  transform: scale(1.1);
}

.contact-icon.hover {
  background: linear-gradient(135deg, #b71c1c 0%, #d32f2f 100%);
  box-shadow: 0 8px 20px rgba(211, 47, 47, 0.3);
}

.contact-info h3 {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin: 0 0 12px;
}

.contact-value {
  font-size: 20px;
  color: #d32f2f;
  font-weight: 600;
  margin: 0 0 8px;
}

.contact-note {
  font-size: 14px;
  color: #666;
  margin: 0;
  opacity: 0.8;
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

  .contact-section,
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

  .contact-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 480px) {
  .contact-card {
    padding: 24px;
  }

  .contact-icon {
    width: 60px;
    height: 60px;
    font-size: 24px;
  }

  .contact-value {
    font-size: 18px;
  }
}
</style>
