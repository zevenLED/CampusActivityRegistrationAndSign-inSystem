<template>
  <div class="contact-page">
    <!-- 导航栏 -->
    <nav class="contact-nav">
      <div class="container nav-container">
        <div class="nav-logo" @click="$router.push('/dashboard')">新闻资讯平台</div>
        <div class="nav-links">
          <a @click="$router.push('/dashboard')" :class="activeNav === 'home' ? 'active' : ''">首页</a>
          <a @click="$router.push('/newsInformation')" :class="activeNav === 'news' ? 'active' : ''">红色资讯</a>
          <a @click="$router.push('/ProductsWeb')" :class="activeNav === 'product' ? 'active' : ''">旅游服务</a>
          <a @click="$router.push('/contact')" :class="activeNav === 'contact' ? 'active' : ''">联系我们</a>
        </div>
      </div>
    </nav>

    <!-- 页面标题区（渐变背景） -->
    <section class="page-header">
      <div class="container">
        <h1 class="header-title">联系我们</h1>
        <p class="header-desc">如有任何问题或建议，欢迎通过以下方式与我们联系</p>
      </div>
    </section>

    <!-- 主要内容区 -->
    <main class="contact-content container">
      <!-- 联系信息卡片 -->
      <div class="contact-card">
        <div class="card-title">
          <i class="el-icon-location"></i>
          <h2>联系方式</h2>
        </div>

        <div class="info-grid">
          <!-- 电话信息 -->
          <div class="info-card" @mouseenter="hoverIndex=1" @mouseleave="hoverIndex=0">
            <!-- 修复：使用 :class 绑定动态类名 -->
            <div class="info-icon" :class="{ 'hover': hoverIndex === 1 }">
              <i class="el-icon-phone"></i>
            </div>
            <div class="info-content">
              <h3>客服电话</h3>
              <p class="info-value">400-123-4567</p>
              <p class="info-note">工作时间: 9:00-18:00 (周一至周日)</p>
            </div>
          </div>

          <!-- 邮箱信息 -->
          <div class="info-card" @mouseenter="hoverIndex=2" @mouseleave="hoverIndex=0">
            <!-- 修复：使用 :class 绑定动态类名 -->
            <div class="info-icon" :class="{ 'hover': hoverIndex === 2 }">
              <i class="el-icon-envelope"></i>
            </div>
            <div class="info-content">
              <h3>电子邮箱</h3>
              <p class="info-value">contact@news.com</p>
              <p class="info-note">我们将在24小时内回复您的邮件</p>
            </div>
          </div>

          <!-- 地址信息 -->
          <div class="info-card" @mouseenter="hoverIndex=3" @mouseleave="hoverIndex=0">
            <!-- 修复：使用 :class 绑定动态类名 -->
            <div class="info-icon" :class="{ 'hover': hoverIndex === 3 }">
              <i class="el-icon-map-location"></i>
            </div>
            <div class="info-content">
              <h3>公司地址</h3>
              <p class="info-value">北京市朝阳区建国路88号新闻大厦15层</p>
              <p class="info-note">地铁1号线/14号线大望路站A口出</p>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="contact-footer">
      <div class="container footer-container">
        <div class="footer-top">
          <div class="footer-logo">新闻资讯平台</div>
        </div>
        <div class="footer-divider"></div>
        <div class="footer-bottom">
          <p class="copyright">© {{ new Date().getFullYear() }} 新闻资讯平台 版权所有 | 京ICP备12345678号</p>
          <p class="footer-info">地址：北京市朝阳区建国路88号新闻大厦15层 | 电话：400-123-4567</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'ContactStaticPage',
  data() {
    return {
      activeNav: 'contact',
      hoverIndex: 0
    }
  },
  mounted() {
    setTimeout(() => {
      document.querySelector('.contact-nav').classList.add('nav-loaded');
    }, 100);
  }
}
</script>

<style scoped>
/* 基础全局样式 */
.contact-page {
  min-height: 100vh;
  background-color: #f8f9fa;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  color: #333;
  line-height: 1.6;
}
.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

/* 导航栏样式 */
.contact-nav {
  background-color: #fff;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  position: sticky;
  top: 0;
  z-index: 100;
  opacity: 0;
  transform: translateY(-10px);
  transition: opacity 0.5s, transform 0.5s;
}
.contact-nav.nav-loaded {
  opacity: 1;
  transform: translateY(0);
}
.nav-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 70px;
}
.nav-logo {
  font-size: 1.4rem;
  font-weight: 600;
  color: #2c3e50;
  cursor: pointer;
  transition: color 0.3s;
}
.nav-logo:hover {
  color: #3498db;
}
.nav-links {
  display: flex;
  gap: 30px;
}
.nav-links a {
  color: #666;
  text-decoration: none;
  font-size: 1rem;
  padding: 8px 0;
  position: relative;
  transition: color 0.3s;
}
.nav-links a:hover {
  color: #3498db;
}
.nav-links a.active {
  color: #3498db;
}
.nav-links a.active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #3498db;
  border-radius: 1px;
  transition: width 0.3s;
}

/* 页面标题区样式（渐变背景） */
.page-header {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  color: #fff;
  padding: 70px 0;
  text-align: center;
  margin-bottom: 60px;
  position: relative;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}
.page-header::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: url("data:image/svg+xml,%3Csvg width='100' height='100' viewBox='0 0 100 100' xmlns='http://www.w3.org/2000/svg'%3E%3Cpath d='M50 50L30 30M50 50L70 30M50 50L30 70M50 50L70 70' stroke='%23ffffff' stroke-width='0.5' stroke-opacity='0.2'/%3E%3C/svg%3E");
  opacity: 0.3;
}
.header-title {
  font-size: 2.8rem;
  font-weight: 700;
  margin: 0 0 15px;
  position: relative;
  z-index: 1;
  text-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}
.header-desc {
  font-size: 1.2rem;
  opacity: 0.9;
  max-width: 700px;
  margin: 0 auto;
  position: relative;
  z-index: 1;
}

/* 主要内容区 */
.contact-content {
  padding: 20px 0;
}
.contact-card {
  background-color: #fff;
  border-radius: 16px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
  padding: 40px;
  transition: transform 0.3s, box-shadow 0.3s;
}
.contact-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.12);
}
.card-title {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 40px;
  padding-bottom: 20px;
  border-bottom: 1px solid #f0f0f0;
}
.card-title i {
  font-size: 1.8rem;
  color: #3498db;
}
.card-title h2 {
  font-size: 1.8rem;
  font-weight: 600;
  color: #2c3e50;
  margin: 0;
}

/* 信息网格布局 */
.info-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 30px;
}

/* 信息卡片样式 */
.info-card {
  background-color: #f9fafc;
  border-radius: 12px;
  padding: 30px;
  transition: all 0.3s;
  position: relative;
  overflow: hidden;
  border: 1px solid #ebf2f7;
}
.info-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.06);
  border-color: #d1e8fd;
}
.info-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 4px;
  height: 100%;
  background-color: #3498db;
  opacity: 0;
  transition: opacity 0.3s;
}
.info-card:hover::before {
  opacity: 1;
}

/* 信息图标 */
.info-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background-color: #e9f5fe;
  color: #3498db;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.5rem;
  margin-bottom: 20px;
  transition: all 0.3s;
}
.info-icon.hover {
  background-color: #3498db;
  color: #fff;
  transform: scale(1.1);
}

/* 信息内容 */
.info-content h3 {
  font-size: 1.3rem;
  color: #2c3e50;
  margin: 0 0 10px;
}
.info-value {
  font-size: 1.1rem;
  color: #444;
  margin: 0 0 8px;
  font-weight: 500;
}
.info-note {
  font-size: 0.9rem;
  color: #888;
  margin: 0;
}

/* 页脚样式 */
.contact-footer {
  background-color: #2c3e50;
  color: #ecf0f1;
  padding: 60px 0 30px;
  margin-top: 80px;
}
.footer-container {
  display: flex;
  flex-direction: column;
  gap: 25px;
}
.footer-top {
  display: flex;
  justify-content: center;
  align-items: center;
}
.footer-logo {
  font-size: 1.6rem;
  font-weight: 600;
  color: #fff;
}
.footer-divider {
  height: 1px;
  background-color: rgba(255, 255, 255, 0.1);
  width: 100%;
}
.footer-bottom {
  display: flex;
  flex-direction: column;
  gap: 12px;
  text-align: center;
  font-size: 0.9rem;
}
.copyright {
  opacity: 0.8;
  margin: 0;
}
.footer-info {
  opacity: 0.7;
  margin: 0;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .header-title {
    font-size: 2.2rem;
  }
  .header-desc {
    font-size: 1rem;
  }
  .contact-card {
    padding: 30px 25px;
  }
  .card-title {
    margin-bottom: 30px;
  }
  .info-grid {
    gap: 20px;
  }
  .info-card {
    padding: 25px;
  }
}
@media (max-width: 576px) {
  .nav-container {
    height: 60px;
  }
  .nav-links {
    gap: 15px;
    font-size: 0.9rem;
  }
  .page-header {
    padding: 50px 0;
  }
  .header-title {
    font-size: 1.8rem;
  }
  .contact-card {
    padding: 25px 20px;
  }
  .card-title {
    gap: 10px;
    font-size: 1.5rem;
  }
  .info-icon {
    width: 50px;
    height: 50px;
    font-size: 1.2rem;
  }
  .info-content h3 {
    font-size: 1.1rem;
  }
  .info-value {
    font-size: 1rem;
  }
}
</style>
