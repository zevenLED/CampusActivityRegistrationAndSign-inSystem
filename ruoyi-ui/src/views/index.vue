<template>
  <div class="app-container home">
    <el-row :gutter="20" class="mb20">
      <el-col :span="6" v-for="(item, index) in mallStats" :key="index">
        <el-card class="mall-stats-card">
          <div class="stats-content">
            <div class="stats-icon" :style="{ backgroundColor: item.color }">
              <component :is="item.icon" style="width: 24px; height: 24px; color: white" />
            </div>
            <div class="stats-info">
              <div class="stats-title">{{ item.title }}</div>
              <div class="stats-number">{{ item.value }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表和订单区域 -->
    <el-row :gutter="20" class="mb20">
      <!-- 新闻发布统计图表 -->
      <el-col :span="16">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>新闻统计</span>
            </div>
          </template>
          <div class="chart-container">
            <div ref="chartRef" style="height: 300px" />
          </div>
        </el-card>
      </el-col>

      <!-- 最新订单 -->
      <el-col :span="8">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>最新订单</span>
            </div>
          </template>
          <el-table :data="recentOrders" style="width: 100%" max-height="300">
            <el-table-column prop="id" label="订单号" show-overflow-tooltip />
            <el-table-column prop="customer" label="客户" />
            <el-table-column prop="amount" label="金额">
              <template slot-scope="scope"> ¥{{ scope.row.amount.toFixed(2) }}</template>
            </el-table-column>
            <el-table-column prop="status" label="状态">
              <template slot-scope="scope">
                <el-tag :type="getOrderStatusType(scope.row.status)">
                  {{ scope.row.status }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <!-- 药品和用户排行 -->
    <el-row :gutter="20" class="mb20">
      <!-- 热销药品排行 -->
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>热点新闻排行</span>
            </div>
          </template>
          <el-table :data="hotProducts" style="width: 100%">
            <el-table-column prop="rank" label="排名" width="60" />
            <el-table-column prop="name" label="药品名称" show-overflow-tooltip />
            <el-table-column prop="sales" label="销量" width="100" />
            <el-table-column prop="revenue" label="销售额" width="120">
              <template slot-scope="scope"> ¥{{ scope.row.revenue.toFixed(2) }}</template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>

      <!-- 用户消费排行 -->
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>用户消费排行</span>
            </div>
          </template>
          <el-table :data="topUsers" style="width: 100%">
            <el-table-column prop="rank" label="排名" width="60" />
            <el-table-column prop="name" label="用户昵称" show-overflow-tooltip />
            <el-table-column prop="orders" label="订单数" width="100" />
            <el-table-column prop="amount" label="消费金额" width="120">
              <template slot-scope="scope"> ¥{{ scope.row.amount.toFixed(2) }}</template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <el-divider />
  </div>
</template>

<script>
import echarts from 'echarts';
// 引入Element UI图标
import { IconUser, IconShoppingCart, IconMoney, IconDocument } from 'element-ui';

export default {
  name: 'Index',
  data() {
    return {
      chartRef: null,
      myChart: null,
      // 商城统计数据
      mallStats: [
        {
          title: '今日浏览量',
          value: '128',
          icon: IconDocument,
          color: '#40c9c6'
        },
        {
          title: '新闻发布数量',
          value: '¥28,548',
          icon: IconMoney,
          color: '#36a3f7'
        },
        {
          title: '用户数',
          value: '3,482',
          icon: IconUser,
          color: '#f4516c'
        },
        {
          title: '药品数',
          value: '1,864',
          icon: IconShoppingCart,
          color: '#34bfa3'
        }
      ],
      // 最近订单数据
      recentOrders: [
        {
          id: '202305220012',
          customer: '张三',
          amount: 856.8,
          status: '已完成'
        },
        {
          id: '202305220009',
          customer: '李四',
          amount: 1265,
          status: '已发货'
        },
        {
          id: '202305220007',
          customer: '王五',
          amount: 532.9,
          status: '待发货'
        },
        {
          id: '202305220005',
          customer: '赵六',
          amount: 2680.5,
          status: '已完成'
        },
        {
          id: '202305220003',
          customer: '钱七',
          amount: 980,
          status: '已取消'
        }
      ],
      // 热销药品排行
      hotProducts: [
        {
          rank: 1,
          name: 'Apple iPhone 14 Pro Max',
          sales: 128,
          revenue: 128560
        },
        {
          rank: 2,
          name: 'MacBook Pro 14英寸 M2',
          sales: 96,
          revenue: 138240
        },
        {
          rank: 3,
          name: 'AirPods Pro 第二代',
          sales: 265,
          revenue: 53265
        },
        {
          rank: 4,
          name: '小米13 Ultra',
          sales: 89,
          revenue: 45623
        },
        {
          rank: 5,
          name: '华为Mate50 Pro',
          sales: 76,
          revenue: 56892
        }
      ],
      // 用户消费排行
      topUsers: [
        {
          rank: 1,
          name: '购物达人',
          orders: 42,
          amount: 28650.8
        },
        {
          rank: 2,
          name: '科技爱好者',
          orders: 38,
          amount: 25680.5
        },
        {
          rank: 3,
          name: '数码专家',
          orders: 35,
          amount: 22360
        },
        {
          rank: 4,
          name: '品质生活',
          orders: 29,
          amount: 19860.2
        },
        {
          rank: 5,
          name: '时尚达人',
          orders: 26,
          amount: 18560.9
        }
      ]
    };
  },
  methods: {
    // 获取订单状态标签类型
    getOrderStatusType(status) {
      switch (status) {
        case '已完成':
          return 'success';
        case '已发货':
          return 'primary';
        case '待发货':
          return 'warning';
        case '已取消':
          return 'danger';
        default:
          return 'info';
      }
    },
    // 初始化图表
    initChart() {
      if (!this.$refs.chartRef) return;

      this.myChart = echarts.init(this.$refs.chartRef);

      const option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          }
        },
        xAxis: {
          type: 'category',
          data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            data: [1320, 1568, 1865, 1654, 1782, 2365, 2856],
            type: 'line',
            smooth: true,
            itemStyle: {
              color: '#40c9c6'
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                {
                  offset: 0,
                  color: 'rgba(64, 201, 198, 0.8)'
                },
                {
                  offset: 1,
                  color: 'rgba(64, 201, 198, 0.1)'
                }
              ])
            }
          }
        ]
      };

      this.myChart.setOption(option);

      // 监听窗口大小变化
      window.addEventListener('resize', () => {
        if (this.myChart) {
          this.myChart.resize();
        }
      });
    },
    goTarget(url) {
      window.open(url, '__blank');
    }
  },
  mounted() {
    this.initChart();
  }
};
</script>

<style lang="scss" scoped>
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }

  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }

  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: 'open sans', 'Helvetica Neue', Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }

  .mb20 {
    margin-bottom: 20px;
  }

  .mall-stats-card {
    ::v-deep .el-card__body {
      padding: 0;
    }
    .stats-content {
      display: flex;
      padding: 20px;
      align-items: center;

      .stats-icon {
        width: 60px;
        height: 60px;
        border-radius: 8px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-right: 15px;
      }

      .stats-info {
        .stats-title {
          color: #999;
          font-size: 14px;
          margin-bottom: 5px;
        }

        .stats-number {
          font-size: 24px;
          font-weight: bold;
        }
      }
    }
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .chart-container {
    padding: 10px;
  }
}
</style>
