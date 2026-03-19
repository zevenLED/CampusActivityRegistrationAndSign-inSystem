<template>
  <div class="products-dashboard">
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
          <div class="nav-item active">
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
            <h2 class="banner-title">旅游服务 · 享受优质资源</h2>
            <p class="banner-subtitle">发现更多优质旅游服务和资源</p>
          </div>
        </div>
        <!-- 分类展示区域 -->
        <section class="categories-section">
          <div class="section-header">
            <h3 class="section-title">
              <i class="el-icon-collection-tag"></i>
              资源分类
            </h3>
          </div>
          <div class="categories-content" v-loading="loading">
            <div class="category-tag" @click="handleCatClick(null)" :class="{ 'active': !queryParams.catId }">
              全部资源
            </div>
            <div
                class="category-tag"
                v-for="category in catList"
                :key="category.id"
                @click="handleCatClick(category.id)"
                :class="{ 'active': queryParams.catId === category.id }"
            >
              {{ category.name }}
            </div>

            <div class="empty-categories" v-if="catList.length === 0 && !loading">
              暂无分类数据
            </div>
          </div>
        </section>

        <!-- 资源展示区域 -->
        <section class="products-section">
          <div class="section-header">
            <h3 class="section-title">
              <i class="el-icon-suitcase"></i>
              资源列表
            </h3>
            <div class="section-subtitle" v-if="queryParams.catId">
              当前分类：{{ catMap[queryParams.catId] || '' }}
            </div>
          </div>

          <div class="products-container" v-loading="loading">
            <div class="products-grid">
              <div
                  v-for="product in productsList"
                  :key="product.id"
                  class="product-card"
                  @click="handleProductDetail(product.id)"
              >
                <div class="product-image-wrapper">
                  <image-preview
                      :src="product.mainImageUrl"
                      :alt="product.name"
                      class="product-image"
                  />
                  <div class="product-overlay">
                    <span class="quick-view-txt">点击查看详情</span>
                  </div>
                  <div v-if="product.originalPrice" class="discount-badge">
                    -{{ Math.round(((product.originalPrice - product.price) / product.originalPrice) * 100) }}%
                  </div>
                </div>

                <div class="product-info">
                  <h3 class="product-name">{{ product.name }}</h3>
                  <p class="product-description">{{ product.description || '暂无描述' }}</p>
                  <div class="price-container">
                    <span class="current-price">¥{{ product.price }}</span>
                    <span v-if="product.originalPrice" class="original-price">¥{{ product.originalPrice }}</span>
                  </div>
                  <div class="product-meta">
                    <span class="sales">规格 {{ product.specOptions || '暂无描述' }}</span>
                    <span class="stock">库存 {{ product.stock || 0 }}</span>
                  </div>
                </div>
              </div>
            </div>

            <div class="empty-state" v-if="productsList.length === 0 && !loading">
              <div class="empty-icon"><i class="el-icon-suitcase"></i></div>
              <div class="empty-text">暂无资源数据</div>
            </div>
          </div>

          <!-- 分页 -->
          <div class="products-pagination" v-if="total > 0">
            <el-pagination
                background
                layout="prev, pager, next, jumper"
                :total="total"
                :page-size.sync="queryParams.pageSize"
                :current-page.sync="queryParams.pageNum"
                @size-change="handleSizeChange"
                @current-change="handleCurrentChange"
            />
          </div>
        </section>

        <!-- 详情弹窗 -->
        <el-dialog
            title="资源详情"
            :visible.sync="detailOpen"
            width="820px"
            top="8vh"
            append-to-body
            custom-class="product-detail-dialog"
            :close-on-click-modal="false"
        >
          <div v-if="detail" class="detail-modern">
            <!-- 左侧大图 -->
            <div class="detail-gallery">
              <image-preview :src="detail.mainImageUrl" alt="" class="main-img" />
              <div v-if="detail.originalPrice" class="detail-discount">
                -{{ Math.round(((detail.originalPrice - detail.price) / detail.originalPrice) * 100) }}%
              </div>
            </div>

            <!-- 右侧信息 -->
            <div class="detail-info">
              <h1 class="detail-title">{{ detail.name }}</h1>
              <p class="detail-desc">{{ detail.description || '暂无描述' }}</p>

              <div class="detail-price-box">
                <span class="detail-price">¥{{ detail.price }}</span>
                <span v-if="detail.originalPrice" class="detail-old-price">¥{{ detail.originalPrice }}</span>
              </div>

              <div class="detail-meta">
                <div class="meta-item">
                  <span class="meta-label">库存</span>
                  <span class="meta-val">{{ detail.stock || 0 }}</span>
                </div>
                <div class="meta-item">
                  <span class="meta-label">规格</span>
                  <span class="meta-val">{{ detail.specOptions || '暂无描述' }}</span>
                </div>
              </div>
            </div>
          </div>
        </el-dialog>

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
import { listProducts, getProducts } from "@/api/system/products"
import { listProductCategories } from '@/api/system/productCategories'
import { listSystemConfig } from '@/api/system/systemConfig'
import { listInfo } from '@/api/system/info'
export default {
  name: "Products",
  dicts: ['sys_yes_no'],
  data() {
    return {
      // 登录状态
      isLoggedIn: false,
      loading: false,
      // 选中数组
      ids: [],
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      detailOpen: false,   // 弹窗开关
      detail: null,         // 单条详情
      // 药品表格数据
      productsList: [],
      catList: [],        // 所有分类
      catMap: {},         // id -> name 映射，方便回显
      // 系统配置相关数据
      systemConfig: {},        // 系统配置信息
      configLoading: true,     // 配置加载状态
      systemName: '',          // 系统名称
      recordNumber: '',        // 系统备案号
      copyrightInfo: '',        // 版权信息
      // 联系我们相关数据
      contactInfo: null,        // 联系信息
      contactLoading: true,     // 联系信息加载状态
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 12,
        catId: null,
        name: null,
        description: null,
        price: null,
        originalPrice: null,
        stock: null,
        salesVolume: null,
        mainImageUrl: null,
        isTop: null,
        status: null,
        isRecommend: null,
        specOptions: null,
        createTime: null,
        updateTime: null
      },
      quantity: 1,   // 购买数量
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    }
  },
  created() {
    this.checkLoginStatus()
    this.getCategories() // 先拿分类
    this.getList()       // 再拿药品
    this.getSystemConfig()
    this.getContactInfo()
  },
  methods: {
    // 检查登录状态
    checkLoginStatus() {
      const token = this.$store.getters.token
      this.isLoggedIn = !!token
    },
    /** 查询药品列表 */
    getList() {
      this.loading = true
      listProducts(this.queryParams).then(response => {
        this.productsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleSizeChange(val) {
      this.queryParams.pageSize = val
      this.getList()
    },
    handleCurrentChange(val) {
      this.queryParams.pageNum = val
      this.getList()
    },
    handleProductDetail(id) {
      getProducts(id).then(res => {
        this.detail = res.data
        this.detailOpen = true
      })
    },
    /** 获取全部分类并建映射 */
    getCategories() {
      listProductCategories({ pageSize: 999 }).then(res => {
        console.log('分类接口返回', res)
        this.catList = res.rows
        this.catMap = res.rows.reduce((m, c) => (m[c.id] = c.name, m), {})
      })
    },
    /** 面包屑点击分类 */
    handleCatClick(catId) {
      this.queryParams.catId = catId
      this.queryParams.pageNum = 1
      this.getList()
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
  },
  computed: {
    catChain() {
      // 如果当前没选中任何分类，就把所有一级分类都展示出来
      if (!this.queryParams.catId) return this.catList
      // 否则只展示当前选中的那一项
      const cur = this.catList.find(c => c.id === this.queryParams.catId)
      return cur ? [cur] : []
    }
  }

}
</script>

<style scoped>
/* ===== 基础布局样式 ===== */
.products-dashboard {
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

/* ===== 资源列表样式 ===== */
.products-section {
  background: white;
  margin: 30px;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.products-section .section-header {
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

.products-container {
  padding: 0 24px;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 24px;
  padding: 24px 0;
}

.product-card {
  background: #fff;
  border-radius: 16px;
  overflow: hidden;
  transition: all 0.3s cubic-bezier(0.25, 0.46, 0.45, 0.94);
  border: 1px solid #f0f0f0;
  cursor: pointer;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.product-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 16px 32px rgba(211, 47, 47, 0.15);
  border-color: rgba(211, 47, 47, 0.2);
}

.product-image-wrapper {
  position: relative;
  overflow: hidden;
  aspect-ratio: 1;
  background: #f5f5f5;
}

.product-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s ease;
}

.product-card:hover .product-image {
  transform: scale(1.05);
}

.product-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, transparent 0%, rgba(0, 0, 0, 0.75) 100%);
  display: flex;
  align-items: flex-end;
  justify-content: center;
  padding: 20px;
  opacity: 0;
  transition: all 0.4s cubic-bezier(0.25, 0.46, 0.45, 0.94);
}

.product-card:hover .product-overlay {
  opacity: 1;
}

.quick-view-txt {
  color: #fff;
  font-size: 14px;
  font-weight: 500;
  background: rgba(255, 255, 255, 0.2);
  backdrop-filter: blur(10px);
  padding: 8px 16px;
  border-radius: 20px;
  border: 1px solid rgba(255, 255, 255, 0.3);
  text-align: center;
  white-space: nowrap;
}

.discount-badge {
  position: absolute;
  top: 12px;
  right: 12px;
  background: #e74c3c;
  color: #fff;
  padding: 6px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
}

.product-info {
  padding: 20px;
}

.product-name {
  font-size: 17px;
  font-weight: 600;
  color: #222;
  margin-bottom: 8px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.product-description {
  font-size: 14px;
  color: #666;
  line-height: 1.4;
  margin-bottom: 12px;
  height: 38px;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.price-container {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}

.current-price {
  font-size: 20px;
  font-weight: 700;
  color: #d32f2f;
}

.original-price {
  font-size: 14px;
  color: #999;
  text-decoration: line-through;
}

.product-meta {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #888;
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
  color: #d32f2f;
}

.empty-text {
  font-size: 14px;
}

.products-pagination {
  margin: 24px 0;
  text-align: center;
}

/* ===== 详情弹窗样式 ===== */
.product-detail-dialog {
  border-radius: 16px;
  overflow: hidden;
}

.detail-modern {
  display: flex;
  gap: 32px;
  padding: 8px 4px 24px 4px;
}

.detail-gallery {
  position: relative;
  width: 380px;
  height: 380px;
  border-radius: 12px;
  overflow: hidden;
  background: #f5f5f5;
}

.main-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.4s;
}

.main-img:hover {
  transform: scale(1.05);
}

.detail-discount {
  position: absolute;
  top: 12px;
  right: 12px;
  background: linear-gradient(135deg, #d32f2f, #b71c1c);
  color: #fff;
  padding: 6px 14px;
  border-radius: 18px;
  font-size: 14px;
  font-weight: 600;
}

.detail-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.detail-title {
  font-size: 24px;
  font-weight: 600;
  color: #222;
  margin: 0 0 12px;
}

.detail-desc {
  font-size: 15px;
  color: #666;
  line-height: 1.7;
  margin-bottom: 20px;
}

.detail-price-box {
  margin-bottom: 20px;
}

.detail-price {
  font-size: 32px;
  font-weight: 700;
  color: #d32f2f;
  margin-right: 10px;
}

.detail-old-price {
  font-size: 18px;
  color: #999;
  text-decoration: line-through;
}

.detail-meta {
  display: flex;
  gap: 30px;
  margin-bottom: 28px;
}

.meta-item {
  display: flex;
  flex-direction: column;
}

.meta-label {
  font-size: 13px;
  color: #888;
  margin-bottom: 4px;
}

.meta-val {
  font-size: 17px;
  color: #222;
  font-weight: 500;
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
  .products-section,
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

  .products-grid {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
    gap: 16px;
  }

  .detail-modern {
    flex-direction: column;
  }

  .detail-gallery {
    width: 100%;
    height: 300px;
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

  .products-grid {
    grid-template-columns: 1fr;
  }
}
</style>
