<template>
  <div class="news-dashboard">
    <!-- 全新布局：侧边导航 + 主内容区 -->
    <div class="layout-container">
      <!-- 左侧导航栏 -->
      <aside class="sidebar">
        <div class="sidebar-header">
          <h1 class="logo">{{ systemName }}</h1>
          <div class="logo-subtitle">基于微信小程序校园活动报名与签到平台</div>
        </div>

        <nav class="sidebar-nav">
          <div class="nav-item active">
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
            <h2 class="banner-title">传承红色基因 · 弘扬革命精神</h2>
            <p class="banner-subtitle">探索红色足迹，感受革命情怀</p>
          </div>
        </div>
        <!-- 特色轮播图 -->
        <section class="featured-carousel">
          <div class="carousel-header">
            <h3 class="carousel-title">
              <i class="el-icon-star-on"></i>
              红色文化精选
            </h3>
            <div class="carousel-controls">
              <button class="control-btn prev-btn" @click="prevSlide">
                <i class="el-icon-arrow-left"></i>
              </button>
              <button class="control-btn next-btn" @click="nextSlide">
                <i class="el-icon-arrow-right"></i>
              </button>
            </div>
          </div>

          <div class="carousel-container" ref="swiper" v-if="parsedBanners.length">
            <div class="carousel-track">
              <div class="carousel-item" v-for="(banner, index) in parsedBanners" :key="index">
                <div class="carousel-card">
                  <image-preview :src="banner.images[0]" alt="轮播图" class="carousel-image"></image-preview>
                  <div class="carousel-content">
                    <h4 class="carousel-item-title">{{ banner.title }}</h4>
                    <p class="carousel-desc">{{ banner.description || '探索红色文化，传承革命精神' }}</p>
                  </div>
                </div>
              </div>
            </div>
            <!-- 轮播图指示器 -->
            <div class="carousel-indicators">
              <div
                v-for="(banner, index) in parsedBanners"
                :key="index"
                class="indicator"
                :class="{ active: currentSlide === index }"
                @click="goToSlide(index)"
              ></div>
            </div>
          </div>

          <div class="carousel-placeholder" v-if="parsedBanners.length === 0" v-loading="bannerLoading">
            <div class="placeholder-content">
              <i class="el-icon-picture-outline"></i>
              <p>轮播图加载中...</p>
            </div>
          </div>
        </section>
        <!-- 内容卡片区域 -->
        <div class="content-grid">
          <!-- 关于我们卡片 -->
          <div class="content-card about-card">
            <div class="card-header">
              <div class="card-icon">
                <i class="el-icon-info"></i>
              </div>
              <h3 class="card-title">关于我们</h3>
              <button class="card-more" @click="$router.push('/InfoWeb')">
                更多 <i class="el-icon-arrow-right"></i>
              </button>
            </div>
            <div class="card-body">
              <div class="about-content" v-loading="infoLoading" v-html="infoContent || '加载中...'"></div>
            </div>
          </div>

          <!-- 红色资讯卡片 -->
          <div class="content-card news-card">
            <div class="card-header">
              <div class="card-icon">
                <i class="el-icon-trophy"></i>
              </div>
              <h3 class="card-title">红色资讯</h3>
              <button class="card-more" @click="$router.push('/newsInformation')">
                更多 <i class="el-icon-arrow-right"></i>
              </button>
            </div>
            <div class="card-body">
              <div class="news-list-container" v-loading="newsLoading">
                <div class="news-item" v-for="n in newsList" :key="n.id">
                  <div class="news-main">
                    <router-link
                        :to="{ name: 'NewsDetails', params: { id: n.id }, meta: { list: newsList } }"
                        class="news-link"
                    >
                      <h4 class="news-title" :title="n.title">{{ n.title }}</h4>
                    </router-link>
                    <p class="news-summary" :title="n.summary">{{ n.summary }}</p>
                  </div>
                  <div class="news-footer">
                    <span class="news-date">{{ parseTime(n.publishTime, '{y}-{m}-{d}') }}</span>
                    <span class="news-views">{{ n.viewCount || 0 }}次浏览</span>
                  </div>
                </div>

                <div class="empty-state" v-if="newsList.length === 0">
                  <i class="el-icon-document"></i>
                  <p>暂无新闻数据</p>
                </div>
              </div>

              <div class="news-pagination" v-if="newsTotal > 0">
                <pagination
                    :total="newsTotal"
                    :page.sync="newsQuery.pageNum"
                    :limit="newsQuery.pageSize"
                    layout="prev, pager, next"
                    @pagination="handleNewsPagination"
                />
              </div>
            </div>
          </div>
        </div>

    <!-- 旅游选择 -->
    <section class="product-section">
      <div class="card-hd">
<!--        <span class="tit-cn">旅游选择</span>-->
<!--        <span class="tit-en">PRODUCT</span>-->
        <a class="more" @click="$router.push('/ProductsWeb')">MORE>></a>
      </div>

      <!-- 药品搜索栏 -->
      <div class="product-search-bar">
        <el-input
            v-model="productQuery.keyword"
            placeholder="搜索药品..."
            class="product-search-input"
            @keyup.enter.native="handleProductSearch"
        >
          <template #append>
            <el-button @click="handleProductSearch" class="product-search-btn">
              <i class="el-icon-search"></i>
            </el-button>
          </template>
        </el-input>
      </div>

      <!-- 药品列表 -->
      <div class="product-grid-container" v-loading="productLoading">
        <div class="product-grid">
          <div
              class="product-item"
              v-for="p in productsList"
              :key="p.id"
              @click="handleProductClick(p)">
            <div class="product-img-box">
              <image-preview :src="p.mainImageUrl" alt="药品图片" class="product-image"></image-preview>
            </div>
            <p class="product-name" :title="p.name">{{ p.name }}</p>
            <p class="product-price">¥{{ p.price || '暂无价格' }}</p>
          </div>
        </div>

        <!-- 空状态提示 -->
        <div class="empty-state product-empty" v-if="productsList.length === 0 && !productLoading">
          <div class="empty-icon"><i class="el-icon-shopping-cart-full"></i></div>
          <div class="empty-text">暂无药品数据</div>
          <div class="empty-suggestion">尝试更换搜索关键词</div>
        </div>
      </div>
      <!-- 药品详情弹窗 -->
      <el-dialog
          title="药品详情"
          :visible.sync="detailOpen"
          width="720px"
          top="8vh"
          custom-class="product-detail-dialog"
          :before-close="closeDetail">
        <div v-if="detail" v-loading="detailLoading" class="detail-card">
          <!-- 左图 -->
          <div class="detail-left">
            <image-preview :src="detail.mainImageUrl" alt="药品主图" class="detail-img"></image-preview>
          </div>
          <!-- 右信息 -->
          <div class="detail-right">
            <h2 class="detail-name">{{ detail.name }}</h2>
            <p class="detail-desc">{{ detail.description }}</p>
            <div class="detail-price-row">
              <span class="detail-price">¥{{ detail.price }}</span>
              <span v-if="detail.originalPrice" class="detail-old">¥{{ detail.originalPrice }}</span>
            </div>
            <div class="detail-meta">
              <div class="meta-item">
                <span class="meta-label">库存</span>
                <span class="meta-val">{{ detail.stock }}</span>
              </div>
              <div class="meta-item">
                <span class="meta-label">规格</span>
                <span class="meta-val">{{ detail.specOptions }}</span>
              </div>
            </div>
            <div class="detail-actions">
              <el-button type="primary" round @click="closeDetail">关闭</el-button>
            </div>
          </div>
        </div>
      </el-dialog>
      <!-- 药品分页 -->
      <div class="product-pagination">
        <div class="pagination-container">
          <button
              class="pagination-btn prev-btn"
              :disabled="productQuery.pageNum <= 1"
              @click="handlePrevPage"
          >
            <i class="el-icon-d-arrow-left"></i>
          </button>
          <span class="pagination-info">
      第 {{ productQuery.pageNum }} 页 / 共 {{ totalPages }} 页
    </span>
          <button
              class="pagination-btn next-btn"
              :disabled="productQuery.pageNum >= totalPages"
              @click="handleNextPage"
          >
            <i class="el-icon-d-arrow-right"></i>
          </button>
        </div>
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
import { listProducts,getProducts } from "@/api/system/products"
import { listInfo } from '@/api/system/info'
import { listSystemConfig } from '@/api/system/systemConfig'
import Swiper from 'swiper'
import 'swiper/swiper-bundle.min.css'
export default {
  name: 'NewsDashboard',
  data() {
    return {
      // 登录状态
      isLoggedIn: false,
      // 新闻相关数据
      newsLoading: true,
      newsTotal: 0,
      newsList: [],
      newsQuery: {
        pageNum: 1,
        pageSize: 5
      },
      // 滚动位置记录
      savedScrollTop: null,
      // 药品相关数据
      productLoading: true,
      productTotal: 0,
      productsList: [],
      productQuery: {
        pageNum: 1,
        pageSize: 5,
        keyword: ''
      },
      jumpPage: 1,
      // 详情抽屉
      detail: {},
      detailOpen: false,
      detailLoading: false,
      infoContent: '',
      infoLoading: true,
      banners: [],
      parsedBanners: [], // 解析后的轮播图数据
      bannerLoading: true,
      // 系统配置相关数据
      systemConfig: {},        // 系统配置信息
      configLoading: true,     // 配置加载状态
      systemName: '',          // 系统名称
      recordNumber: '',        // 系统备案号
      copyrightInfo: '',        // 版权信息
      // 联系我们相关数据
      contactInfo: null,        // 联系信息
      contactLoading: true,      // 联系信息加载状态
      // 轮播图相关数据
      currentSlide: 0,          // 当前轮播图索引
      autoPlayInterval: null    // 自动播放定时器
    }
  },
  computed: {
    totalPages() {
      return Math.max(1, Math.ceil(this.productTotal / this.productQuery.pageSize))
    }
  },
  created() {
    this.checkLoginStatus()
    this.getNewsList()
    this.getProductsList()
    this.getInfoList()
    this.getBanners()
    this.getSystemConfig()
    this.getContactInfo()
  },
  mounted() {
    // 新增：在DOM加载完成后初始化轮播图
    this.$nextTick(() => {
      this.initSwiper()
      this.startAutoPlay()
    })
  },
  watch: {
    // 监听轮播图数据变化，确保数据加载后初始化Swiper
    parsedBanners: {
      handler() {
        this.$nextTick(() => {
          this.initSwiper()
        })
      },
      deep: true
    }
  },
  methods: {
    // 检查登录状态
    checkLoginStatus() {
      const token = this.$store.getters.token
      this.isLoggedIn = !!token
    },

    // 处理个人中心点击事件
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
    // 获取新闻列表
    getNewsList() {
      this.newsLoading = true
      return listNews(this.newsQuery).then(response => {
        this.newsList = response.rows || []
        this.newsTotal = response.total || 0
        this.newsLoading = false

        // 如果有保存的滚动位置，恢复滚动位置
        if (this.savedScrollTop !== null) {
          // 使用更长的延迟确保DOM更新完成
          this.$nextTick(() => {
            setTimeout(() => {
              // 强制滚动到保存的位置
              document.documentElement.scrollTop = this.savedScrollTop
              document.body.scrollTop = this.savedScrollTop // 兼容性
              window.scrollTo(0, this.savedScrollTop)

              // 清空保存的位置
              this.savedScrollTop = null
            }, 100) // 增加延迟时间
          })
        }
      }).catch(error => {
        console.error('获取新闻列表失败', error)
        this.newsLoading = false
        throw error
      })
    },

    // 处理新闻分页点击
    handleNewsPagination(pageInfo) {
      // 保存当前滚动位置
      this.savedScrollTop = window.pageYOffset || document.documentElement.scrollTop || document.body.scrollTop || 0

      // 更新分页参数
      this.newsQuery.pageNum = pageInfo.page
      this.newsQuery.pageSize = pageInfo.limit

      // 获取数据
      this.getNewsList()
    },

    // 获取药品列表
    getProductsList() {
      this.productLoading = true
      listProducts({
        pageNum: this.productQuery.pageNum,
        pageSize: this.productQuery.pageSize,
        keyword: this.productQuery.keyword
      }).then(response => {
        this.productsList = response.rows || []
        this.productTotal = response.total || 0
        this.productLoading = false
      }).catch(error => {
        console.error('获取药品列表失败', error)
        this.productLoading = false
      })
    },
    getInfoList() {
      this.infoLoading = true
      listInfo().then(response => {
        // 假设接口返回的数据结构是 { rows: [{ content: '...' }], total: 1 }
        // 取第一条数据的content字段
        if (response.rows && response.rows.length > 0) {
          this.infoContent = response.rows[0].content
        } else {
          this.infoContent = '暂无关于我们的信息'
        }
        this.infoLoading = false
      }).catch(error => {
        console.error('获取关于我们信息失败', error)
        this.infoContent = '获取信息失败'
        this.infoLoading = false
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
    },
    // getBanners() {
    //   this.bannerLoading = true;
    //   listSystemConfig({ type: 'carousel' })
    //       .then(response => {
    //         if (response.rows && response.rows.length) {
    //           this.banners = response.rows;
    //           this.parseBannerImages();
    //           // ⬇️ 保证 DOM 先渲染
    //           this.$nextTick(() => this.initSwiper());
    //         } else {
    //           this.setDefaultBanners();
    //           this.$nextTick(() => this.initSwiper());
    //         }
    //       })
    //       .finally(() => this.bannerLoading = false);
    // },
    getBanners() {
      this.bannerLoading = true;
      listSystemConfig({ type: 'carousel' })
          .then(response => {
            if (response.rows && response.rows.length) {
              this.banners = response.rows;
              this.parseBannerImages();
            } else {
              this.setDefaultBanners();
            }
          })
          .catch(error => {
            console.error('获取轮播图失败', error);
            this.setDefaultBanners();
          })
          .finally(() => {
            this.bannerLoading = false;
          });
    },
    // 解析轮播图图片路径
    // parseBannerImages() {
    //   this.parsedBanners = this.banners.map(banner => {
    //     // 分割多个图片路径
    //     const imageUrls = (banner.carouselChartUrl || '').split(',')
    //     // 处理每个图片路径（添加域名前缀）
    //     const processedUrls = imageUrls.map(url => {
    //       return url
    //     }).filter(url => url) // 过滤空字符串
    //     console.log('✅ 解析后的轮播图数据', this.parsedBanners);
    //     return {
    //       ...banner,
    //       images: processedUrls,
    //       imageCount: processedUrls.length
    //     }
    //   }).filter(banner => banner.images.length > 0)
    // },
    parseBannerImages() {
      this.parsedBanners = this.banners.map(banner => {
        // 分割多个图片路径
        const imageUrls = (banner.carouselChartUrl || '').split(',')
        // 处理每个图片路径（添加域名前缀，如果需要）
        const processedUrls = imageUrls.map(url => {
          return url.trim() // 确保去除前后空格
        }).filter(url => url) // 过滤空字符串

        return {
          ...banner,
          images: processedUrls,
          imageCount: processedUrls.length
        }
      }).filter(banner => banner.images.length > 0)
    },
    // 处理药品搜索
    handleProductSearch() {
      this.productQuery.pageNum = 1
      this.getProductsList()
    },

    // 上一页
    handlePrevPage() {
      if (this.productQuery.pageNum > 1) {
        this.productQuery.pageNum--
        this.getProductsList()
      }
    },

    // 下一页
    handleNextPage() {
      if (this.productQuery.pageNum < this.totalPages) {
        this.productQuery.pageNum++
        this.getProductsList()
      }
    },
    // 处理药品点击
    // 打开药品详情抽屉
    handleProductClick(product) {
      this.detailLoading = true
      this.detailOpen = true
      getProducts(product.id).then(res => {
        this.detail = res.data
        this.detailLoading = false
      }).catch(() => {
        this.detailLoading = false
      })
    },
// 关闭抽屉
    closeDetail() {
      this.detailOpen = false
      this.detail = null
    },
    // 时间格式化（示例函数，需根据实际项目引入）
    parseTime(time, cFormat) {
      if (!time) return ''
      const format = cFormat || '{y}-{m}-{d} {h}:{i}:{s}'
      let date
      if (typeof time === 'object') {
        date = time
      } else {
        if ((typeof time === 'string') && (/^[0-9]+$/.test(time))) {
          time = parseInt(time)
        }
        if ((typeof time === 'number') && (time.toString().length === 10)) {
          time = time * 1000
        }
        date = new Date(time)
      }
      const formatObj = {
        y: date.getFullYear(),
        m: date.getMonth() + 1,
        d: date.getDate(),
        h: date.getHours(),
        i: date.getMinutes(),
        s: date.getSeconds(),
        a: date.getDay()
      }
      const time_str = format.replace(/{(y|m|d|h|i|s|a)+}/g, (result, key) => {
        let value = formatObj[key]
        if (key === 'a') return ['一', '二', '三', '四', '五', '六', '日'][value - 1]
        if (result.length > 0 && value < 10) {
          value = '0' + value
        }
        return value || 0
      })
      return time_str
    },
    // 上一张轮播图
    prevSlide() {
      if (this.parsedBanners.length <= 1) return;
      this.currentSlide = this.currentSlide === 0 ? this.parsedBanners.length - 1 : this.currentSlide - 1;
      this.updateCarouselPosition();
    },

    // 下一张轮播图
    nextSlide() {
      if (this.parsedBanners.length <= 1) return;
      this.currentSlide = this.currentSlide === this.parsedBanners.length - 1 ? 0 : this.currentSlide + 1;
      this.updateCarouselPosition();
    },

    // 跳转到指定轮播图
    goToSlide(index) {
      if (this.parsedBanners.length <= 1) return;
      this.currentSlide = index;
      this.updateCarouselPosition();
    },

    // 更新轮播图位置
    updateCarouselPosition() {
      if (this.$refs.swiper) {
        const track = this.$refs.swiper.querySelector('.carousel-track');
        if (track) {
          track.style.transform = `translateX(-${this.currentSlide * 100}%)`;
        }
      }
    },

    // 开始自动播放
    startAutoPlay() {
      if (this.parsedBanners.length <= 1) return;
      this.autoPlayInterval = setInterval(() => {
        this.nextSlide();
      }, 5000);
    },

    // 停止自动播放
    stopAutoPlay() {
      if (this.autoPlayInterval) {
        clearInterval(this.autoPlayInterval);
        this.autoPlayInterval = null;
      }
    },

    initSwiper() {
      // 确保DOM元素存在且有轮播图数据
      if (!this.$refs.swiper || this.parsedBanners.length === 0) {
        return;
      }

      // 先销毁旧的Swiper实例
      if (this.swiperInstance) {
        this.swiperInstance.destroy(true, true);
        this.swiperInstance = null;
      }

      // 创建新的Swiper实例
      this.$nextTick(() => {
        this.swiperInstance = new Swiper(this.$refs.swiper, {
          loop: true,
          autoplay: {
            delay: 3000,
            disableOnInteraction: false,
          },
          speed: 800,
          pagination: {
            el: '.swiper-pagination',
            clickable: true,
          },
          navigation: {
            nextEl: '.swiper-button-next',
            prevEl: '.swiper-button-prev',
          },
          // 添加更多配置以确保兼容性
          observer: true,
          observeParents: true,
          on: {
            init: function() {
              console.log('Swiper初始化成功');
            }
          }
        });
      });
    }
  },
  // 组件销毁前清理Swiper实例和定时器
  beforeDestroy() {
    if (this.swiperInstance) {
      this.swiperInstance.destroy(true, true);
      this.swiperInstance = null;
    }
    this.stopAutoPlay();
  }
}
</script>

<style scoped>
/* ===== 全新布局样式 ===== */

/* 基础布局 */
.news-dashboard {
  min-height: 100vh;
  background: linear-gradient(135deg, #fef7f7 0%, #f5f0f0 100%);
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
}

.layout-container {
  display: flex;
  min-height: 100vh;
}

/* ===== 侧边栏样式 ===== */
.sidebar {
  width: 280px;
  background: linear-gradient(180deg, #d32f2f 0%, #b71c1c 100%);
  color: white;
  display: flex;
  flex-direction: column;
  box-shadow: 4px 0 20px rgba(211, 47, 47, 0.2);
  position: fixed;
  height: 100vh;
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
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.3);
}

.logo-subtitle {
  font-size: 14px;
  opacity: 0.8;
  color: rgba(255, 255, 255, 0.9);
}

.sidebar-nav {
  flex: 1;
  padding: 20px 0;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 16px 24px;
  margin: 4px 12px;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
  color: rgba(255, 255, 255, 0.8);
}

.nav-item:hover {
  background: rgba(255, 255, 255, 0.1);
  color: white;
  transform: translateX(4px);
}

.nav-item.active {
  background: rgba(255, 255, 255, 0.15);
  color: white;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
}

.nav-item i {
  font-size: 18px;
  margin-right: 12px;
  width: 20px;
  text-align: center;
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
  padding: 12px 16px;
  border: none;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
  width: 100%;
}

.login-btn {
  background: rgba(255, 255, 255, 0.1);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.3);
}

.login-btn:hover {
  background: rgba(255, 255, 255, 0.2);
  transform: translateY(-2px);
}

.register-btn {
  background: white;
  color: #d32f2f;
  font-weight: 600;
}

.register-btn:hover {
  background: #f8f9fa;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* ===== 主内容区样式 ===== */
.main-content {
  flex: 1;
  margin-left: 280px;
  min-height: 100vh;
  padding: 0;
}

/* 顶部横幅 */
.top-banner {
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  color: white;
  padding: 60px 40px;
  text-align: center;
  position: relative;
  overflow: hidden;
}

.top-banner::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><defs><pattern id="dots" width="20" height="20" patternUnits="userSpaceOnUse"><circle cx="10" cy="10" r="2" fill="rgba(255,255,255,0.1)"/></pattern></defs><rect width="100" height="100" fill="url(%23dots)"/></svg>');
  opacity: 0.3;
}

.banner-content {
  position: relative;
  z-index: 2;
}

.banner-title {
  font-size: 36px;
  font-weight: 700;
  margin: 0 0 16px 0;
  text-shadow: 0 4px 8px rgba(0, 0, 0, 0.3);
}

.banner-subtitle {
  font-size: 18px;
  opacity: 0.9;
  margin: 0;
}

/* ===== 特色轮播图样式 ===== */
.featured-carousel {
  padding: 40px;
  background: white;
  margin: 0;
}

.carousel-indicators {
  display: flex;
  justify-content: center;
  gap: 8px;
  margin-top: 20px;
}

.indicator {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: #e0e0e0;
  cursor: pointer;
  transition: all 0.3s ease;
}

.indicator:hover {
  background: #bdbdbd;
}

.indicator.active {
  background: #d32f2f;
  transform: scale(1.2);
}

.carousel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.carousel-title {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 24px;
  font-weight: 600;
  color: #d32f2f;
  margin: 0;
}

.carousel-title i {
  font-size: 28px;
  color: #ff5252;
}

.carousel-controls {
  display: flex;
  gap: 12px;
}

.control-btn {
  width: 48px;
  height: 48px;
  border: 2px solid #e0e0e0;
  background: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 18px;
  color: #666;
}

.control-btn:hover {
  border-color: #d32f2f;
  background: #d32f2f;
  color: white;
  transform: scale(1.1);
}

.carousel-container {
  overflow: hidden;
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
}

.carousel-track {
  display: flex;
  transition: transform 0.5s ease;
}

.carousel-item {
  flex: 0 0 100%;
  min-width: 0;
}

.carousel-card {
  position: relative;
  height: 400px;
  overflow: hidden;
  border-radius: 16px;
}

.carousel-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s ease;
}

.carousel-card:hover .carousel-image {
  transform: scale(1.05);
}

.carousel-content {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: linear-gradient(transparent, rgba(0, 0, 0, 0.8));
  color: white;
  padding: 30px;
}

.carousel-item-title {
  font-size: 24px;
  font-weight: 600;
  margin: 0 0 12px 0;
}

.carousel-desc {
  font-size: 16px;
  opacity: 0.9;
  margin: 0;
  line-height: 1.5;
}

.carousel-placeholder {
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f8f9fa;
  border-radius: 16px;
  color: #666;
}

.placeholder-content {
  text-align: center;
}

.placeholder-content i {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.5;
}

/* ===== 内容网格样式 ===== */
.content-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 30px;
  padding: 40px;
  background: #f8f9fa;
}

.content-card {
  background: white;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  transition: all 0.3s ease;
}

.content-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.12);
}

.card-header {
  display: flex;
  align-items: center;
  padding: 24px;
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  color: white;
}

.card-icon {
  width: 48px;
  height: 48px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
}

.card-icon i {
  font-size: 24px;
}

.card-title {
  flex: 1;
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}

.card-more {
  background: rgba(255, 255, 255, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.3);
  color: white;
  padding: 8px 16px;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.card-more:hover {
  background: rgba(255, 255, 255, 0.3);
  transform: translateX(4px);
}

.card-body {
  padding: 24px;
}

.about-content {
  line-height: 1.6;
  color: #666;
  font-size: 15px;
}

.news-list-container {
  max-height: 400px;
  overflow-y: auto;
}

.news-item {
  padding: 16px 0;
  border-bottom: 1px solid #f0f0f0;
  transition: all 0.3s ease;
}

.news-item:hover {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 16px;
  margin: 0 -16px;
}

.news-item:last-child {
  border-bottom: none;
}

.news-main {
  margin-bottom: 12px;
}

.news-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin: 0 0 8px 0;
  line-height: 1.4;
}

.news-summary {
  font-size: 14px;
  color: #666;
  margin: 0;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.news-footer {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #999;
}

.news-date {
  color: #d32f2f;
  font-weight: 500;
}

.empty-state {
  text-align: center;
  padding: 40px 20px;
  color: #999;
}

.empty-state i {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.5;
}

.news-pagination {
  margin-top: 20px;
  text-align: center;
}

/* ===== 旅游选择样式 ===== */
.product-section {
  padding: 40px;
  background: white;
}

.product-section .card-header {
  background: linear-gradient(135deg, #ff9800 0%, #f57c00 100%);
}

.product-search-bar {
  margin-bottom: 30px;
  max-width: 400px;
}

.product-search-input ::v-deep .el-input__inner {
  border-radius: 25px;
  border: 2px solid #e0e0e0;
  padding: 12px 20px;
  font-size: 16px;
}

.product-search-input ::v-deep .el-input__inner:focus {
  border-color: #d32f2f;
  box-shadow: 0 0 0 2px rgba(211, 47, 47, 0.1);
}

.product-search-btn {
  background: #d32f2f;
  border-color: #d32f2f;
  color: white;
}

.product-search-btn:hover {
  background: #b71c1c;
  border-color: #b71c1c;
}

.product-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 24px;
}

.product-item {
  background: white;
  border: 1px solid #f0f0f0;
  border-radius: 12px;
  padding: 20px;
  text-align: center;
  transition: all 0.3s ease;
  cursor: pointer;
}

.product-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
  border-color: #d32f2f;
}

.product-img-box {
  width: 100%;
  height: 200px;
  border-radius: 8px;
  overflow: hidden;
  margin-bottom: 16px;
}

.product-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.product-item:hover .product-image {
  transform: scale(1.05);
}

.product-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin: 0 0 8px 0;
}

.product-price {
  font-size: 20px;
  font-weight: 700;
  color: #d32f2f;
  margin: 0;
}

/* ===== 联系我们样式 ===== */
.contact-footer {
  background: linear-gradient(135deg, #2c3e50 0%, #34495e 100%);
  color: white;
  padding: 60px 40px;
  text-align: center;
}

.contact-footer .section-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 24px;
}

.contact-body p {
  font-size: 16px;
  margin: 8px 0;
  opacity: 0.9;
}

/* ===== 响应式设计 ===== */
@media (max-width: 1024px) {
  .sidebar {
    width: 240px;
  }

  .main-content {
    margin-left: 240px;
  }

  .content-grid {
    grid-template-columns: 1fr;
    gap: 24px;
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

  .top-banner {
    padding: 40px 20px;
  }

  .banner-title {
    font-size: 28px;
  }

  .featured-carousel,
  .content-grid,
  .product-section {
    padding: 24px 20px;
  }

  .carousel-header {
    flex-direction: column;
    gap: 16px;
    align-items: flex-start;
  }

  .product-grid {
    grid-template-columns: 1fr;
  }
}
</style>

/* ---------- 轮播图样式 ---------- */
.banner{
  margin: 0 auto 40px;
  width: 90%;
  max-width: 1200px;
  position: relative;
}

.swiper-container {
  width: 100%;
  height: 500px;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 16px 40px rgba(211, 47, 47, 0.2);
  position: relative;
}

.swiper-slide{
  position: relative;
  width: 100%;
  height: 100%;
  display: flex;
  align-items: flex-end;
  padding: 60px;
  background: linear-gradient(180deg, transparent 0%, rgba(0,0,0,0.6) 100%);
}

.banner-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.8s ease;
}

.swiper-slide:hover .banner-image {
  transform: scale(1.05);
}

.swiper-title{
  background: linear-gradient(90deg, rgba(211, 47, 47, 0.9) 0%, rgba(183, 28, 28, 0.9) 100%);
  color: #fff;
  font-size: 36px;
  font-weight: 600;
  padding: 16px 32px;
  border-radius: 12px;
  max-width: 600px;
  line-height: 1.4;
  text-shadow: 0 2px 8px rgba(0,0,0,0.3);
  backdrop-filter: blur(10px);
}

/* ---------- 双栏：左 关于我们 | 右 红色资讯 ---------- */
.double-card{
  margin: 0 auto 60px;
  width: 90%;
  max-width: 1200px;
  display: flex;
  gap: 30px;
  align-items: stretch;
}

.info-card{
  flex: 1;
  min-height: 480px;
  background: linear-gradient(135deg, #fff 0%, #fef7f7 100%);
  border-radius: 20px;
  padding: 32px;
  box-shadow: 0 8px 32px rgba(211, 47, 47, 0.12);
  display: flex;
  flex-direction: column;
  border: 2px solid rgba(211, 47, 47, 0.1);
  transition: all 0.4s ease;
  position: relative;
  overflow: hidden;
}

.info-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 4px;
  background: linear-gradient(90deg, #d32f2f 0%, #ff5252 100%);
}

.info-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 16px 48px rgba(211, 47, 47, 0.2);
  border-color: rgba(211, 47, 47, 0.2);
}

.card-hd{
  display: flex;
  align-items: baseline;
  gap: 12px;
  margin-bottom: 24px;
  flex-shrink: 0;
}

.tit-cn{
  font-size: 24px;
  font-weight: 700;
  color: #d32f2f;
  position: relative;
}

.tit-cn::after{
  content: '';
  position: absolute;
  bottom: -8px;
  left: 0;
  width: 40px;
  height: 4px;
  background: linear-gradient(90deg, #d32f2f 0%, #ff5252 100%);
  border-radius: 2px;
}

.tit-en{
  font-size: 16px;
  color: #b71c1c;
  font-weight: 500;
  opacity: 0.8;
}

.more{
  margin-left: auto;
  font-size: 14px;
  color: #d32f2f;
  cursor: pointer;
  font-weight: 500;
  padding: 6px 16px;
  border-radius: 20px;
  background: rgba(211, 47, 47, 0.1);
  transition: all 0.3s ease;
}

.more:hover {
  background: rgba(211, 47, 47, 0.2);
  transform: translateX(4px);
}

.card-txt{
  flex: 1;
  font-size: 16px;
  line-height: 1.8;
  color: #5d4037;
  overflow: hidden;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 8;
  text-overflow: ellipsis;
}

.news-container{
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.news-list{
  flex: 1;
  overflow-y: auto;
  padding: 0;
  margin: 0;
  list-style: none;
}

.news-item{
  padding: 20px 0;
  border-bottom: 2px solid rgba(211, 47, 47, 0.08);
  transition: all 0.3s ease;
}

.news-item:hover {
  background: rgba(211, 47, 47, 0.04);
  border-radius: 12px;
  padding: 20px 16px;
  margin: 0 -16px;
  transform: translateX(4px);
}

.news-item:last-child{
  border-bottom: none;
}

.news-content{
  display: flex;
  flex-direction: column;
  margin-bottom: 12px;
}

.news-title{
  font-size: 18px;
  font-weight: 600;
  color: #3e2723;
  line-height: 1.5;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  margin-bottom: 8px;
}

.news-summary{
  font-size: 14px;
  color: #795548;
  line-height: 1.6;
  margin: 0;
  overflow: hidden;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  text-overflow: ellipsis;
}

.news-meta{
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 13px;
  color: #8d6e63;
}

.news-date{
  color: #b71c1c;
  font-weight: 500;
}

.news-views{
  color: #a1887f;
}

.empty-state{
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #a1887f;
  font-size: 16px;
}

.news-pagination{
  margin-top: 20px;
  text-align: right;
  flex-shrink: 0;
}

/* ---------- 旅游选择样式 ---------- */
.product-section{
  margin: 0 auto 60px;
  width: 90%;
  max-width: 1200px;
  position: relative;
}

.product-section .card-hd {
  margin-bottom: 32px;
}

/* 搜索栏样式 */
.product-search-bar {
  margin-bottom: 32px;
  width: 100%;
  max-width: 480px;
  position: relative;
}

.product-search-input {
  width: 100%;
}

.product-search-input ::v-deep .el-input__inner {
  border-radius: 25px;
  border: 2px solid rgba(211, 47, 47, 0.2);
  padding: 12px 20px;
  font-size: 16px;
  transition: all 0.3s ease;
}

.product-search-input ::v-deep .el-input__inner:focus {
  border-color: #d32f2f;
  box-shadow: 0 4px 16px rgba(211, 47, 47, 0.2);
}

.product-search-btn {
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  border-color: transparent;
  color: #fff;
  border-radius: 0 25px 25px 0;
  padding: 12px 20px;
  transition: all 0.3s ease;
}

.product-search-btn:hover {
  background: linear-gradient(135deg, #b71c1c 0%, #d32f2f 100%);
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(211, 47, 47, 0.3);
}

/* 旅游产品网格 */
.product-grid{
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 24px;
  margin-bottom: 40px;
}

.product-item{
  background: linear-gradient(135deg, #fff 0%, #fef7f7 100%);
  border-radius: 20px;
  padding: 24px;
  box-shadow: 0 8px 32px rgba(211, 47, 47, 0.12);
  text-align: center;
  border: 2px solid rgba(211, 47, 47, 0.1);
  transition: all 0.4s ease;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.product-item::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 4px;
  background: linear-gradient(90deg, #d32f2f 0%, #ff5252 100%);
}

.product-item:hover {
  transform: translateY(-8px);
  box-shadow: 0 16px 48px rgba(211, 47, 47, 0.2);
  border-color: rgba(211, 47, 47, 0.3);
}

.product-img-box {
  width: 100%;
  height: 200px;
  overflow: hidden;
  border-radius: 16px;
  margin-bottom: 20px;
  position: relative;
}

.product-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.6s ease;
}

.product-item:hover .product-image {
  transform: scale(1.1);
}

.product-name{
  font-size: 18px;
  font-weight: 600;
  color: #3e2723;
  margin-bottom: 8px;
  line-height: 1.4;
}

.product-price{
  font-size: 22px;
  font-weight: 700;
  color: #d32f2f;
  background: linear-gradient(135deg, #ffebee 0%, #ffcdd2 100%);
  padding: 8px 16px;
  border-radius: 20px;
  display: inline-block;
  margin-top: 8px;
}

/* ---------- 联系我们样式 ---------- */
.contact-footer{
  background: linear-gradient(135deg, #d32f2f 0%, #b71c1c 100%);
  padding: 60px 5%;
  text-align: center;
  position: relative;
  overflow: hidden;
}

.contact-footer::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><defs><pattern id="grid" width="10" height="10" patternUnits="userSpaceOnUse"><path d="M 10 0 L 0 0 0 10" fill="none" stroke="rgba(255,255,255,0.1)" stroke-width="0.5"/></pattern></defs><rect width="100" height="100" fill="url(%23grid)"/></svg>');
  opacity: 0.3;
}

.section-title{
  font-size: 32px;
  font-weight: 700;
  margin-bottom: 24px;
  letter-spacing: 2px;
  color: #fff;
  text-shadow: 0 4px 8px rgba(0,0,0,0.3);
  position: relative;
}

.contact-body{
  position: relative;
  z-index: 1;
}

.contact-body p{
  margin: 12px 0;
  font-size: 18px;
  color: rgba(255,255,255,0.9);
  font-weight: 500;
  text-shadow: 0 2px 4px rgba(0,0,0,0.2);
}

.contact-body p:hover {
  color: #fff;
  transform: translateX(4px);
  transition: all 0.3s ease;
}

.qr{
  margin-top: 24px;
  position: relative;
  z-index: 1;
}
/* ===== 药品展示美化 ===== */
.product-section {
  margin: 60px auto;
  width: 90%;
  max-width: 1200px;
}
.product-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
  gap: 24px;
  margin-bottom: 40px;
}
.product-item {
  background: #fff;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  transition: all 0.4s;
  cursor: pointer;
}
.product-item:hover {
  transform: translateY(-6px);
  box-shadow: 0 12px 40px rgba(38, 86, 182, 0.15);
  border-color: #2656B6;
}
.product-img-box {
  width: 100%;
  height: 160px;
  overflow: hidden;
  border-radius: 20px 20px 0 0;
}
.product-img-box img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}
.product-item:hover .product-img-box img {
  transform: scale(1.1);
}
.name {
  font-size: 16px;
  font-weight: 600;
  color: #222;
  margin: 12px 16px 4px;
}
.brand {
  font-size: 14px;
  color: #666;
  margin: 0 16px 16px;
}
/* 药品分页样式（简化版） */
.product-pagination {
  text-align: center;
  margin-top: 30px;
}
.pagination-container {
  display: inline-flex;
  align-items: center;
  gap: 12px;
  background: #f5f7fb;
  padding: 8px 16px;
  border-radius: 8px;
  box-shadow: 0 4px 20px rgba(38, 86, 182, 0.08);
  border: 1px solid rgba(38, 86, 182, 0.1);
}
.pagination-btn {
  width: 36px;
  height: 36px;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f3f4f6;
  color: #6b7280;
  cursor: pointer;
  transition: all 0.2s ease;
  border: 1px solid #e5e7eb;
  font-size: 14px;
}
.pagination-btn:hover:not(:disabled) {
  background: #e5e7eb;
  color: #4b5563;
  border-color: #d1d5db;
}
.pagination-btn:disabled {
  background: #f9fafb;
  color: #d1d5db;
  cursor: not-allowed;
  border-color: #e5e7eb;
}
.pagination-info {
  font-size: 14px;
  color: #4b5563;
  min-width: 80px;
  text-align: center;
}
.pagination-jumper {
  display: flex;
  align-items: center;
  gap: 8px;
}
.jumper-input {
  width: 50px;
  height: 36px;
  border-radius: 4px;
  border: 1px solid #d1d5db;
  padding: 0 12px;
  text-align: center;
  font-size: 14px;
}
.to-text {
  font-size: 14px;
  color: #6b7280;
}

/* 响应式适配 - 小屏幕优化 */
@media (max-width: 576px) {
  .pagination-container {
    padding: 8px 12px;
    gap: 8px;
  }
  .pagination-btn {
    width: 32px;
    height: 32px;
    font-size: 12px;
  }
  .pagination-info {
    font-size: 12px;
    min-width: 60px;
  }
  .jumper-input {
    width: 40px;
    height: 32px;
    font-size: 12px;
  }
  .to-text {
    font-size: 12px;
  }
}

/* ---------- 响应式适配 ---------- */
@media (max-width: 992px) {
  .nav-bar {
    flex-direction: column;
    height: auto;
    padding: 15px 24px;
  }
  .nav-logo-container {
    margin-bottom: 15px;
  }
  .nav-links {
    gap: 15px;
    margin-bottom: 15px;
  }
  .user-area {
    position: relative;
    right: 0;
  }
  /* ===== 药品展示美化 ===== */
  .product-section {
    margin: 60px auto;
    width: 90%;
    max-width: 1200px;
  }
  .product-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
    gap: 24px;
    margin-bottom: 40px;
  }
  .product-item {
    background: #fff;
    border-radius: 20px;
    overflow: hidden;
    box-shadow: 0 4px 20px rgba(38, 86, 182, 0.08);
    transition: all 0.4s;
    cursor: pointer;
    border: 1px solid rgba(38, 86, 182, 0.1);
  }
  .product-item:hover {
    transform: translateY(-6px);
    box-shadow: 0 16px 40px rgba(0, 0, 0, 0.12);
  }
  .product-img-box {
    width: 100%;
    height: 160px;
    overflow: hidden;
    border-radius: 20px 20px 0 0;
  }
  .product-img-box img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform 0.5s;
  }
  .product-item:hover .product-img-box img {
    transform: scale(1.1);
  }

  /* 药品分页圆形渐变 */
  .product-pagination {
    text-align: center;
    margin-top: 20px;
  }
  .product-pagination .el-pager li,
  .product-pagination button {
    border-radius: 50%;
    width: 42px;
    height: 42px;
    line-height: 42px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: #fff;
    border: none;
    margin: 0 6px;
    transition: all 0.3s;
  }
  .product-pagination .el-pager li:hover,
  .product-pagination button:hover {
    transform: translateY(-3px);
    box-shadow: 0 6px 16px rgba(102, 126, 234, 0.4);
  }
  .product-pagination .el-pager li.active {
    background: linear-gradient(135deg, #ff4e50 0%, #f9d423 100%);
    box-shadow: 0 6px 16px rgba(255, 78, 80, 0.4);
  }
}
/* 药品详情弹窗美化 */
.product-detail-dialog {
  border-radius: 16px;
  overflow: hidden;
}
.detail-card {
  display: flex;
  gap: 24px;
}
.detail-left {
  width: 320px;
  flex-shrink: 0;
}
.detail-img {
  width: 100%;
  height: 320px;
  object-fit: cover;
  border-radius: 12px;
}
.detail-right {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}
.detail-name {
  font-size: 26px;
  font-weight: 600;
  color: #222;
  margin-bottom: 12px;
}
.detail-desc {
  font-size: 15px;
  color: #666;
  line-height: 1.7;
  margin-bottom: 20px;
}
.detail-price-row {
  margin-bottom: 20px;
}
.detail-price {
  font-size: 32px;
  font-weight: 700;
  color: #e74c3c;
  margin-right: 10px;
}
.detail-old {
  font-size: 18px;
  color: #999;
  text-decoration: line-through;
}
.detail-meta {
  display: flex;
  gap: 30px;
  margin-bottom: 24px;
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
  font-size: 18px;
  color: #222;
  font-weight: 500;
}
.detail-actions {
  text-align: right;
}
.product-img-box,
.detail-left {
  pointer-events: none; /* 禁止整个图片容器的点击事件 */
}
/* 轮播图样式 */
.banner {
  margin: 0 auto 40px;
  width: 90%;
  max-width: 1200px;
  position: relative;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}
.swiper-container {
  width: 100%;
  height: 400px;
}
.swiper-slide {
  position: relative;
  width: 100%;
  height: 100%;
}
.banner-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}
.swiper-slide:hover .banner-image {
  transform: scale(1.02);
}
.swiper-title {
  position: absolute;
  bottom: 30px;
  left: 30px;
  background: rgba(0, 0, 0, 0.6);
  color: #fff;
  font-size: 24px;
  padding: 10px 20px;
  border-radius: 4px;
  max-width: 500px;
  line-height: 1.5;
}
.swiper-pagination {
  bottom: 20px;
  z-index: 10;
}
/* 轮播容器基础样式 */
.swiper-container {
  width: 100%;
  height: 400px; /* 默认高度 */
}

/* 响应式调整 */
@media (max-width: 768px) {
  .swiper-container {
    height: 300px;
  }
}

/* 空状态样式优化 */
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #999;
}

.empty-state i {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.5;
}

.empty-state p {
  font-size: 16px;
  margin: 0;
}

/* 加载状态优化 */
:deep(.el-loading-mask) {
  background-color: rgba(255, 255, 255, 0.9);
}

:deep(.el-loading-spinner .circular) {
  color: #d32f2f;
}

/* 滚动条美化 */
.news-list-container::-webkit-scrollbar {
  width: 6px;
}

.news-list-container::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

.news-list-container::-webkit-scrollbar-thumb {
  background: #d32f2f;
  border-radius: 3px;
}

.news-list-container::-webkit-scrollbar-thumb:hover {
  background: #b71c1c;
}

/* 动画效果增强 */
@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.content-card {
  animation: fadeInUp 0.6s ease;
}

.featured-carousel {
  animation: fadeInUp 0.8s ease;
}

/* 悬停效果增强 */
.nav-item, .card-more, .control-btn, .product-item {
  transition: all 0.4s cubic-bezier(0.4, 0, 0.2, 1);
}

/* 红色主题色彩系统 */
:root {
  --primary-red: #d32f2f;
  --primary-red-dark: #b71c1c;
  --primary-red-light: #ff5252;
  --secondary-orange: #ff9800;
  --secondary-orange-dark: #f57c00;
  --neutral-dark: #2c3e50;
  --neutral-light: #f8f9fa;
}

/* 确保所有红色元素使用统一色彩 */
.sidebar {
  background: linear-gradient(180deg, var(--primary-red) 0%, var(--primary-red-dark) 100%);
}

.top-banner {
  background: linear-gradient(135deg, var(--primary-red) 0%, var(--primary-red-dark) 100%);
}

.card-header {
  background: linear-gradient(135deg, var(--primary-red) 0%, var(--primary-red-dark) 100%);
}

.product-section .card-header {
  background: linear-gradient(135deg, var(--secondary-orange) 0%, var(--secondary-orange-dark) 100%);
}

.contact-footer {
  background: linear-gradient(135deg, var(--neutral-dark) 0%, #34495e 100%);
}

/* 轮播图指示器样式 */
.carousel-indicators {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  gap: 8px;
  z-index: 10;
}

.indicator {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.5);
  cursor: pointer;
  transition: all 0.3s ease;
}

.indicator:hover {
  background: rgba(255, 255, 255, 0.8);
  transform: scale(1.2);
}

.indicator.active {
  background: #d32f2f;
  transform: scale(1.2);
}

/* 打印样式优化 */
@media print {
  .sidebar, .top-banner, .carousel-controls {
    display: none;
  }

  .main-content {
    margin-left: 0;
  }

  .content-card {
    break-inside: avoid;
    box-shadow: none;
    border: 1px solid #ddd;
  }
}
</style>
