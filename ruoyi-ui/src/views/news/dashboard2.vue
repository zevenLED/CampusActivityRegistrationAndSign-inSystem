<template>
  <div class="news-dashboard">
    <!-- 头部 -->
    <header class="head-card">
      <div class="sys-bar">
        <h1 class="sys-name">{{ systemName }}</h1>
        <div class="sys-extra"></div>
      </div>
      <nav class="nav-bar">

        <div class="nav-links">
          <a class="active">首页</a>
          <a @click="$router.push('/newsInformation')">红色资讯</a>
          <a @click="$router.push('/ProductsWeb')">旅游服务</a>
          <a @click="$router.push('/InfoWeb')">联系我们</a>
          <a @click="$router.push('/personalCenter')">个人中心</a>
        </div>

        <div class="user-area">
          <button class="text-btn" @click="$router.push('/loginNews')">登录</button>
          <button class="solid-btn" @click="$router.push('/register')">注册</button>
        </div>
      </nav>
    </header>
    <!-- 轮播图 -->
<!--    <section class="banner">-->
<!--      <div class="swiper-container" ref="swiper" v-if="parsedBanners.length">-->
<!--        <div class="swiper-wrapper">-->
<!--          <div class="swiper-slide" v-for="(banner, index) in parsedBanners" :key="index">-->
<!--            <image-preview :src="banner.images[0]" alt="轮播图" class="banner-image"></image-preview>-->
<!--            <div class="swiper-title" v-if="banner.title">{{ banner.title }}</div>-->
<!--          </div>-->
<!--        </div>-->
<!--        <div class="swiper-pagination"></div>-->
<!--        <div class="swiper-button-prev"></div>-->
<!--        <div class="swiper-button-next"></div>-->
<!--      </div>-->

<!--      <div class="banner-placeholder" v-if="parsedBanners.length === 0" v-loading="bannerLoading">-->
<!--        <div class="placeholder-text">轮播图加载中...</div>-->
<!--      </div>-->
<!--    </section>-->
    <section class="banner">
      <div class="swiper-container" ref="swiper" v-if="parsedBanners.length">
        <div class="swiper-wrapper">
          <div class="swiper-slide" v-for="(banner, index) in parsedBanners" :key="index">
            <image-preview :src="banner.images[0]" alt="轮播图" class="banner-image"></image-preview>
            <div class="swiper-title" v-if="banner.title">{{ banner.title }}</div>
          </div>
        </div>
        <div class="swiper-pagination"></div>
        <div class="swiper-button-prev"></div>
        <div class="swiper-button-next"></div>
      </div>

      <div class="banner-placeholder" v-if="parsedBanners.length === 0" v-loading="bannerLoading">
        <div class="placeholder-text">轮播图加载中...</div>
      </div>
    </section>
    <!-- 双栏：左 关于我们 | 右 红色资讯 -->
    <section class="double-card">
      <!-- 左侧：关于我们 -->
      <div class="info-card about-card">
        <div class="card-hd">
          <span class="tit-cn">关于我们</span>
          <span class="tit-en">ABOUT US</span>
          <a class="more" @click="$router.push('/InfoWeb')">MORE</a>
        </div>
        <p class="card-txt" v-loading="infoLoading">
          {{ infoContent || '加载中...' }}
        </p>
      </div>

      <!-- 右侧：红色资讯 -->
      <div class="info-card news-card">
        <div class="card-hd">
          <span class="tit-cn">红色资讯</span>
          <span class="tit-en">NEWS</span>
          <a class="more" @click="$router.push('/newsInformation')">MORE>></a>
        </div>

        <div class="news-container" v-loading="newsLoading">
          <ul class="news-list">
            <li v-for="n in newsList" :key="n.id" class="news-item">
              <div class="news-content">
                <router-link
                    :to="{ name: 'NewsDetails', params: { id: n.id }, meta: { list: newsList } }"
                    class="news-link"
                >
                  <h3 class="news-title" :title="n.title">{{ n.title }}</h3>
                </router-link>
                <p class="news-summary" :title="n.summary">{{ n.summary }}</p>
              </div>
              <div class="news-meta">
                <span class="news-date">{{ parseTime(n.publishTime, '{y}-{m}-{d}') }}</span>
                <span class="news-views">{{ n.viewCount || 0 }}次浏览</span>
              </div>
            </li>

            <li class="empty-state" v-if="newsList.length === 0">
              <div class="empty-text">暂无新闻数据</div>
            </li>
          </ul>
        </div>

        <div class="news-pagination">
          <pagination
              v-show="newsTotal > 0"
              :total="newsTotal"
              :page.sync="newsQuery.pageNum"
              :limit="newsQuery.pageSize"
              layout="prev, pager, next, jumper"
              @pagination="getNewsList"
          />
        </div>
      </div>
    </section>

    <!-- 旅游选择 -->
    <section class="product-section">
      <div class="card-hd">
        <span class="tit-cn">旅游选择</span>
        <span class="tit-en">PRODUCT</span>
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
                <span class="meta-label">销量</span>
                <span class="meta-val">{{ detail.salesVolume }}</span>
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
    <footer class="contact-footer">
      <h2 class="section-title">联系我们</h2>
      <div class="contact-body">
        <p>客服电话：400-123-4567</p>
        <p>邮箱：contact@news.com</p>
        <p>地址：北京市朝阳区建国路 88 号</p>
      </div>
    </footer>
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
      // 新闻相关数据
      newsLoading: true,
      newsTotal: 0,
      newsList: [],
      newsQuery: {
        pageNum: 1,
        pageSize: 5
      },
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
      copyrightInfo: ''        // 版权信息
    }
  },
  computed: {
    totalPages() {
      return Math.max(1, Math.ceil(this.productTotal / this.productQuery.pageSize))
    }
  },
  created() {
    this.getNewsList()
    this.getProductsList()
    this.getInfoList()
    this.getBanners()
    this.getSystemConfig()
  },
  mounted() {
    // 新增：在DOM加载完成后初始化轮播图
    this.$nextTick(() => {
      this.initSwiper()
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
    // 获取新闻列表
    getNewsList() {
      this.newsLoading = true
      listNews(this.newsQuery).then(response => {
        this.newsList = response.rows || []
        this.newsTotal = response.total || 0
        this.newsLoading = false
      }).catch(error => {
        console.error('获取新闻列表失败', error)
        this.newsLoading = false
      })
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
  // 组件销毁前清理Swiper实例
  beforeDestroy() {
    if (this.swiperInstance) {
      this.swiperInstance.destroy(true, true);
      this.swiperInstance = null;
    }
    // initSwiper() {
    //   // 先销毁
    //   if (this.swiperInstance) {
    //     this.swiperInstance.destroy(true, true);
    //   }
    //   // 再新建
    //   this.$nextTick(() => {
    //     if (!this.$refs.swiper) return;
    //
    //     this.swiperInstance = new Swiper(this.$refs.swiper, {
    //       loop: true,
    //       autoplay: {
    //         delay: 5000,
    //         disableOnInteraction: false,
    //       },
    //       speed: 1000,
    //       pagination: {
    //         el: '.swiper-pagination',
    //         clickable: true,
    //       },
    //       navigation: {
    //         nextEl: '.swiper-button-next',
    //         prevEl: '.swiper-button-prev',
    //       },
    //     });
    //   });
    // }
  }
}
</script>

<style scoped>
.nav-bar {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 32px;
  height: 64px;
  padding: 0 24px;
  background: #fff;
  position: relative;
}
.nav-bar a {
  font-size: 15px;
  color: #333;
  cursor: pointer;
  transition: color .3s;
  position: relative;
}

.nav-bar a.active {
  color: #0066cc;
}
.nav-bar a.active::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #0066cc;
  border-radius: 1px;
}
/* ---------- 基础 ---------- */
.news-dashboard{ background: #f4f6f9; min-height: 100vh; font-family: -apple-system,BlinkMacSystemFont,'Segoe UI',Roboto,'Helvetica Neue',Arial,sans-serif; }

/* ---------- 头部 ---------- */
.head-card{
  margin: 0;
  width: 100%;
  max-width: 100%;
  background: #fff;
  border-radius: 0;
  box-shadow: 0 4px 16px rgba(0,0,0,.08);
  overflow: hidden;
}
.sys-bar{ display: flex; justify-content: space-between; align-items: center; height: 52px; padding: 0 24px; background: linear-gradient(90deg, #ff4e50, #f9d423); }
.sys-name{ font-size: 24px; font-weight: 800; font-style: italic; color: #fff; letter-spacing: 1px; text-shadow: 0 2px 4px rgba(0,0,0,.2); }
.nav-bar{ display: flex; align-items: center; justify-content: space-between; height: 64px; padding: 0 24px; background: #fff; position: relative; }

/* 导航logo样式 */
.nav-logo-container {
  display: flex;
  align-items: center;
}
.nav-logo {
  font-size: 1.4rem;
  font-weight: 600;
  color: #2c3e50;
  cursor: pointer;
  transition: color 0.3s;
  margin-right: 40px; /* 增加与导航链接的间距 */
}
.nav-logo:hover {
  color: #3498db;
}

.nav-links {
  display: flex;
  gap: 32px;
  align-items: center;
}
.nav-links a{ font-size: 15px; color: #333; cursor: pointer; transition: color .3s; }
.nav-links a:hover{ color: #0066cc; }
.user-area{ display: flex; align-items: center; gap: 12px; }
.text-btn{ border: none; background: none; font-size: 14px; color: #666; cursor: pointer; }
.solid-btn{ border: none; background: #0066cc; color: #fff; padding: 6px 16px; border-radius: 4px; font-size: 14px; cursor: pointer; }
.avatar{ width: 32px; height: 32px; border-radius: 50%; background: #f0f0f0; display: grid; place-items: center; font-size: 14px; color: #666; }

/* ---------- 轮播图 ---------- */
.banner{ margin: 0 auto 20px; width: 90%; max-width: 1200px; }
.swiper{ position: relative; height: 400px; border-radius: 12px; overflow: hidden; display: flex; scroll-snap-type: x mandatory; overflow-x: auto; }
.swiper-slide{ flex: 0 0 100%; height: 100%; background-size: cover; background-position: center; display: flex; align-items: flex-end; padding: 40px; }
.swiper-title{ background: rgba(0,0,0,.5); color: #fff; font-size: 32px; padding: 12px 24px; border-radius: 4px; }

/* ---------- 双栏：左 关于我们 | 右 红色资讯 ---------- */
.double-card{ margin: 0 auto; width: 90%; max-width: 1200px; display: flex; gap: 20px; align-items: flex-start; }
.info-card{ width: 580px; height: 420px; background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 2px 8px rgba(0,0,0,.06); display: flex; flex-direction: column; }
.card-hd{ display: flex; align-items: baseline; gap: 8px; margin-bottom: 16px; flex-shrink: 0; }
.tit-cn{ font-size: 20px; font-weight: 600; color: #222; }
.tit-en{ font-size: 14px; color: #999; }
.more{ margin-left: auto; font-size: 13px; color: #0066cc; cursor: pointer; }
.card-txt{ flex: 1; font-size: 14px; line-height: 1.8; color: #555; overflow: hidden; display: -webkit-box; -webkit-box-orient: vertical; -webkit-line-clamp: 3; text-overflow: ellipsis; }

.news-container{ flex: 1; display: flex; flex-direction: column; overflow: hidden; }
.news-list{ flex: 1; overflow-y: auto; padding: 0; margin: 0; list-style: none; }
.news-item{ padding: 12px 0; border-bottom: 1px solid #f5f5f5; }
.news-item:last-child{ border-bottom: none; }
.news-content{ display: flex; flex-direction: column; margin-bottom: 8px; }
.news-title{ font-size: 15px; font-weight: 500; color: #333; line-height: 1.4; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.news-summary{ font-size: 13px; color: #666; line-height: 1.5; margin: 4px 0 0 0; overflow: hidden; display: -webkit-box; -webkit-box-orient: vertical; -webkit-line-clamp: 2; text-overflow: ellipsis; }
.news-meta{ display: flex; justify-content: space-between; align-items: center; font-size: 12px; color: #999; }
.news-date{ color: #999; }
.news-views{ color: #bbb; }
.empty-state{ flex: 1; display: flex; align-items: center; justify-content: center; color: #999; font-size: 14px; }
.news-pagination{ margin-top: 10px; text-align: right; flex-shrink: 0; }

/* ---------- 旅游选择 ---------- */
.product-section{ margin: 0 auto 40px; width: 90%; max-width: 1200px; }
.product-grid{ display: flex; gap: 20px; }
.product-item{ background: #fff; border-radius: 12px; padding: 16px; box-shadow: 0 2px 8px rgba(0,0,0,.06); text-align: center; width: 200px; }
.product-item img{ width: 100%; height: 150px; object-fit: cover; border-radius: 8px; margin-bottom: 12px; }
.name{ font-size: 15px; color: #222; margin-bottom: 4px; }
.brand{ font-size: 13px; color: #666; }

/* ---------- 联系我们 ---------- */
.contact-footer{ background: #fff; padding: 40px 5%; text-align: center; }
.section-title{ font-size: 24px; font-weight: 600; margin-bottom: 20px; letter-spacing: 1px; }
.contact-body p{ margin: 8px 0; font-size: 15px; color: #555; }
.qr{ margin-top: 16px; }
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
  background: #fff;
  padding: 8px 16px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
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
    box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
    transition: all 0.4s;
    cursor: pointer;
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

/* 解决6+版本按钮位置问题 */
.swiper-button-prev, .swiper-button-next {
  top: 50%; /* 垂直居中 */
  transform: translateY(-50%);
}

/* 确保分页器显示在正确位置 */
.swiper-pagination {
  bottom: 20px;
  z-index: 10;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .swiper-container {
    height: 300px;
  }
}
.banner-placeholder {
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
  color: #999;
}
</style>
