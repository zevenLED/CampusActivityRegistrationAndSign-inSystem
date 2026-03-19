<template>
  <div class="news-detail-modern">
    <!-- 导航栏 -->
    <nav class="top-nav">
      <div class="nav-container">
        <a href="/dashboard" class="logo">红色资讯</a>
        <div class="nav-links">
          <a href="/dashboard">首页</a>
          <a href="/newsInformation">新闻列表</a>
          <a href="/InfoWeb">联系我们</a>
        </div>
      </div>
    </nav>

    <!-- 通栏头图 -->
    <div class="hero-banner">
      <image-preview
          :src="news.coverImageUrl"
          :fallback="require('@/assets/images/login-background.jpg')"
          class="hero-image"
      />
      <div class="hero-gradient"></div>
      <div class="hero-content">
        <div class="container">
          <div class="hero-title-box">
            <h1 class="hero-title">{{ news.title }}</h1>
            <div class="hero-meta">
              <span class="date">{{ formatDate(news.publishTime) }}</span>
              <span class="author">作者: {{ news.author||'未知' }}</span>
              <span class="views"><i class="el-icon-view"></i> {{ news.viewCount || 0 }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 正文内容区 -->
    <div class="content-container-fullwidth">
      <div class="main-content-fullwidth">
        <div class="detail-content" v-html="news.content"></div>

        <!-- 图片展示区 -->
        <figure class="image-box" v-if="news.img">
          <img :src="news.img" :alt="news.title + '配图'">
          <figcaption>{{ news.title }}相关图片</figcaption>
        </figure>

        <!-- 底部操作区 -->
        <div class="article-actions">
          <button class="action-btn back-btn" @click="handleGoBack">
            <i class="el-icon-arrow-left"></i> 返回
          </button>
        </div>
      </div>
    </div>

    <!-- 页脚 -->
    <footer class="page-footer" v-loading="systemConfigLoading">
      <div class="container">
        <p v-if="systemConfig.copyrightInfo">{{ systemConfig.copyrightInfo }}</p>
        <p v-else>© {{ new Date().getFullYear() }} 版权所有</p>
        <p v-if="systemConfig.recordNumber" class="record-number">备案号：{{ systemConfig.recordNumber }}</p>
      </div>
    </footer>
  </div>
</template>

<script>
import { getNews} from '@/api/system/news'
import { listSystemConfig } from '@/api/system/systemConfig'

export default {
  name: 'NewsDetail',
  data() {
    return {
      loading: true,
      news: {},
      relatedNews: [],
      hotNews: [],
      // 系统配置相关数据
      systemConfig: {
        recordNumber: '',
        copyrightInfo: ''
      },
      systemConfigLoading: true
    }
  },
  created() {
    this.fetchDetail()
    this.fetchSystemConfig()
  },
  methods: {
    handleGoBack() {
        this.$router.push('/newsInformation')
    },
    async fetchDetail() {
      const id = this.$route.params.id
      try {
        // 获取新闻详情
        const { data } = await getNews(id)
        this.news = data
        console.log('新闻数据:', this.news)
        // 更新浏览量
        this.$set(this.news, 'viewCount', (this.news.viewCount || 0) + 1)
      } catch (error) {
        console.error('获取新闻详情失败:', error)
        this.$message.error('获取新闻详情失败')
      } finally {
        this.loading = false
      }
    },
    formatDate(d) {
      if (!d) return ''
      const date = new Date(d)
      const yyyy = date.getFullYear()
      const mm = String(date.getMonth() + 1).padStart(2, '0')
      const dd = String(date.getDate()).padStart(2, '0')
      const hh = String(date.getHours()).padStart(2, '0')
      const mi = String(date.getMinutes()).padStart(2, '0')
      return `${yyyy}-${mm}-${dd} ${hh}:${mi}`
    },
    // 获取系统配置数据
    fetchSystemConfig() {
      this.systemConfigLoading = true
      listSystemConfig({}).then(response => {
        if (response.rows && response.rows.length > 0) {
          // 取第一条系统配置数据，只获取版权相关字段
          const config = response.rows[0]
          this.systemConfig = {
            recordNumber: config.recordNumber || '',
            copyrightInfo: config.copyrightInfo || ''
          }
        } else {
          console.warn('未获取到系统配置信息，使用默认值')
        }
      }).catch(error => {
        console.error('系统配置获取错误', error)
      }).finally(() => {
        this.systemConfigLoading = false
      })
    }
  }
}
</script>

<style scoped>
.news-detail-modern {
  min-height: 100vh;
  background: #f5f7fb;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  color: #333;
  line-height: 1.6;
}

/* 导航栏 */
.top-nav {
  background-color: #fff;
  box-shadow: 0 4px 20px rgba(38, 86, 182, 0.08);
  position: sticky;
  top: 0;
  z-index: 100;
  border-bottom: 1px solid rgba(38, 86, 182, 0.1);
}
.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 60px;
}
.logo {
  font-size: 1.2rem;
  font-weight: 600;
  color: #2656B6;
  text-decoration: none;
}
.nav-links {
  display: flex;
  gap: 24px;
}
.nav-links a {
  color: #666;
  text-decoration: none;
  font-size: 0.9rem;
  transition: color 0.3s;
}
.nav-links a:hover {
  color: #2656B6;
}

/* 通栏头图 */
.hero-banner {
  position: relative;
  height: 500px;
  background-size: cover;
  background-position: center;
  color: #fff;
  overflow: hidden;
}
.hero-gradient {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(to bottom, rgba(0,0,0,0.2), rgba(0,0,0,0.7));
}
.hero-content {
  position: relative;
  height: 100%;
  display: flex;
  align-items: flex-end;
}
.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}
.hero-title-box {
  padding: 60px 0;
  max-width: 800px;
}
.hero-title {
  font-size: 2.5rem;
  font-weight: 700;
  line-height: 1.3;
  margin: 0 0 20px;
  text-shadow: 0 2px 4px rgba(0,0,0,0.3);
}
.hero-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  font-size: 0.9rem;
  opacity: 0.9;
}
.hero-meta .date,
.hero-meta .author,
.hero-meta .views {
  display: flex;
  align-items: center;
  gap: 6px;
}

/* 全宽度内容容器 */
.content-container-fullwidth {
  width: 100%;
  margin: 0;
  padding: 40px 0;
  background: #fff;
}
.main-content-fullwidth {
  width: 100%;
  max-width: none;
  margin: 0;
  padding: 40px 60px;
  background: #fff;
  box-shadow: none;
  border-radius: 0;
}
.detail-content {
  font-size: 1.1rem;
  color: #444;
  line-height: 1.9;
  max-width: none;
  width: 100%;
  text-align: justify;
  text-justify: inter-ideograph;
  word-wrap: break-word;
  overflow-wrap: break-word;
  margin: 0 auto;
  column-count: 2;
  column-gap: 60px;
  column-rule: 1px solid rgba(38, 86, 182, 0.1);
}
.detail-content p {
  margin: 0 0 1.5rem;
  line-height: 1.9;
  text-indent: 2em;
  text-align: justify;
  word-spacing: 0.1em;
  letter-spacing: 0.03em;
  break-inside: avoid-column;
}
.detail-content h2,
.detail-content h3 {
  margin: 2.5rem 0 1.5rem;
  color: #2656B6;
  font-weight: 600;
  padding: 15px 0 15px 20px;
  border-left: 5px solid #2656B6;
  background: rgba(38, 86, 182, 0.05);
  border-radius: 6px;
  break-inside: avoid-column;
  column-span: all;
}
.detail-content img {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  margin: 1.5rem auto;
  display: block;
  box-shadow: 0 4px 12px rgba(38, 86, 182, 0.1);
  border: 1px solid rgba(38, 86, 182, 0.1);
}

/* 添加更多内容样式 */
.detail-content ul,
.detail-content ol {
  margin: 1rem 0;
  padding-left: 2em;
  line-height: 1.8;
}
.detail-content li {
  margin-bottom: 0.5rem;
}
.detail-content blockquote {
  margin: 1.5rem 0;
  padding: 1rem 1.5rem;
  background: rgba(38, 86, 182, 0.05);
  border-left: 4px solid #2656B6;
  border-radius: 4px;
  font-style: italic;
  color: #555;
}
.detail-content table {
  width: 100%;
  border-collapse: collapse;
  margin: 1.5rem 0;
  font-size: 0.95rem;
}
.detail-content th,
.detail-content td {
  padding: 12px;
  text-align: left;
  border: 1px solid rgba(38, 86, 182, 0.2);
}
.detail-content th {
  background: rgba(38, 86, 182, 0.1);
  font-weight: 600;
  color: #2656B6;
}

/* 图片展示区 */
.image-box {
  margin: 3rem 0;
  text-align: center;
}
.image-box img {
  width: 100%;
  max-height: 600px;
  object-fit: cover;
  border-radius: 12px;
  box-shadow: 0 8px 24px rgba(0,0,0,0.12);
}
.image-box figcaption {
  margin-top: 12px;
  font-size: 0.9rem;
  color: #777;
  font-style: italic;
}

/* 相关推荐 */
.related-news {
  margin: 40px 0;
  padding-top: 30px;
  border-top: 1px solid #f0f0f0;
}
.related-title {
  font-size: 1.2rem;
  margin-bottom: 18px;
  color: #2c3e50;
  font-weight: 600;
}
.related-list {
  list-style: none;
  padding: 0;
  margin: 0;
}
.related-list li {
  margin-bottom: 12px;
  padding-left: 16px;
  position: relative;
}
.related-list li:before {
  content: "";
  position: absolute;
  left: 0;
  top: 10px;
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #3498db;
}
.related-link {
  color: #3498db;
  text-decoration: none;
  transition: color 0.3s;
}
.related-link:hover {
  color: #2980b9;
  text-decoration: underline;
}

/* 底部操作区 */
.article-actions {
  margin-top: 40px;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
  display: flex;
  gap: 16px;
}
.action-btn {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 16px;
  border-radius: 6px;
  border: none;
  font-size: 0.9rem;
  cursor: pointer;
  transition: all 0.3s;
}
.like-btn {
  background-color: #f8f9fa;
  color: #666;
}
.like-btn:hover {
  background-color: #e9f5fe;
  color: #3498db;
}
.share-btn {
  background-color: #f8f9fa;
  color: #666;
}
.share-btn:hover {
  background-color: #f1f8e9;
  color: #66bb6a;
}
.back-btn {
  background-color: #f8f9fa;
  color: #666;
  margin-left: auto;
}
.back-btn:hover {
  background-color: #f5f5f5;
  color: #2c3e50;
}

/* 侧边栏 */
.sidebar {
  display: flex;
  flex-direction: column;
  gap: 30px;
}
.sidebar-block {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
}
.sidebar-title {
  font-size: 1.1rem;
  margin-bottom: 18px;
  color: #2c3e50;
  font-weight: 600;
  padding-bottom: 10px;
  border-bottom: 2px solid #f0f0f0;
}
.hot-news {
  list-style: none;
  padding: 0;
  margin: 0;
}
.hot-news li {
  margin-bottom: 15px;
  padding-bottom: 15px;
  border-bottom: 1px dashed #f0f0f0;
}
.hot-news li:last-child {
  margin-bottom: 0;
  padding-bottom: 0;
  border-bottom: none;
}
.hot-rank {
  display: inline-block;
  width: 22px;
  height: 22px;
  line-height: 22px;
  text-align: center;
  background: #f0f0f0;
  color: #666;
  border-radius: 4px;
  margin-right: 10px;
  font-size: 0.8rem;
}
.hot-news li:nth-child(1) .hot-rank,
.hot-news li:nth-child(2) .hot-rank,
.hot-news li:nth-child(3) .hot-rank {
  background: #e74c3c;
  color: white;
}
.hot-link {
  color: #444;
  text-decoration: none;
  font-size: 0.9rem;
  transition: color 0.3s;
  line-height: 1.4;
}
.hot-link:hover {
  color: #3498db;
}

/* 页脚 */
.page-footer {
  background: #2656B6;
  color: #ecf0f1;
  padding: 40px 0;
  margin-top: 60px;
}
.page-footer p {
  margin: 0;
  text-align: center;
  font-size: 0.9rem;
  opacity: 0.8;
}

.page-footer .record-number {
  margin-top: 8px;
  font-size: 0.8rem;
  opacity: 0.7;
}

/* 添加响应式支持 */
@media (max-width: 1200px) {
  .detail-content {
    column-count: 1;
    column-gap: 0;
    column-rule: none;
  }
  .main-content-fullwidth {
    padding: 30px 40px;
  }
}

@media (max-width: 768px) {
  .main-content-fullwidth {
    padding: 20px 30px;
  }
  .detail-content {
    font-size: 1rem;
    line-height: 1.8;
  }
}

@media (max-width: 768px) {
  .hero-banner {
    height: 400px;
  }
  .hero-title {
    font-size: 1.8rem;
  }
  .main-content {
    padding: 25px;
  }
  .hero-title-box {
    padding: 40px 0;
  }
}

@media (max-width: 576px) {
  .hero-banner {
    height: 320px;
  }
  .hero-title {
    font-size: 1.5rem;
  }
  .hero-meta {
    flex-direction: column;
    gap: 8px;
    align-items: flex-start;
  }
  .article-actions {
    flex-wrap: wrap;
  }
  .back-btn {
    margin-left: 0;
    width: 100%;
    justify-content: center;
  }
}
/* ===== 头图视觉增强 ===== */
.hero-banner {
  position: relative;
  height: 500px;
  overflow: hidden;
  background: #000;               /* 垫底黑，防止透明图穿帮 */
}

/* 让 <image-preview> 里的 img 真正铺满 */
.hero-image {
  position: absolute !important;
  left: 0;
  top: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;              /* 关键：裁剪 + 居中 */
  object-position: center;
  animation: fadeIn 1.2s ease;    /* 优雅淡入 */
}



/* 文字块上移一点点，避免贴底 */
.hero-title-box {
  position: relative;
  z-index: 2;
  padding: 60px 0 50px;
}

/* 微动画 */
@keyframes fadeIn {
  from { opacity: 0; transform: scale(1.05); }
  to   { opacity: 1; transform: scale(1); }
}

/* 移动端高度微调 */
@media (max-width: 768px) {
  .hero-banner { height: 400px; }
}
@media (max-width: 576px) {
  .hero-banner { height: 320px; }
}
</style>
