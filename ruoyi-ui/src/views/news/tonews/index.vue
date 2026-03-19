<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="文章标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入文章标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- 搜索表单中的分类搜索 -->
      <el-form-item label="所属分类" prop="categoryId">
        <el-select v-model="queryParams.categoryId" placeholder="请选择分类" clearable>
          <el-option
              v-for="item in categoryOptions"
              :key="item.categoryId"
              :label="item.name"
              :value="item.categoryId" />
        </el-select>
      </el-form-item>
      <el-form-item label="作者名称" prop="author">
        <el-input
          v-model="queryParams.author"
          placeholder="请输入作者名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发布时间" prop="publishTime">
        <el-date-picker clearable
          v-model="queryParams.publishTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择发布时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:news:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:news:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:news:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:news:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="newsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
<!--      <el-table-column label="新闻ID" align="center" prop="id" />-->
<!--      <el-table-column label="所属分类ID" align="center" prop="categoryId" />-->
      <!-- 原分类ID列修改为分类名称 -->
      <el-table-column label="所属分类" align="center" prop="catId">
        <template slot-scope="scope">
          <!-- 通过find找到对应的分类名称 -->
          <span v-if="scope.row.categoryId">
          {{ getCategoryName(scope.row.categoryId) }}
         </span>
          <span v-else>-</span>
        </template>
      </el-table-column>
<!--      <el-table-column label="文章标题" align="center" prop="title" />-->
      <el-table-column label="文章标题" align="center" width="200">
        <template slot-scope="scope">
          <div class="text-container" @click="toggleExpand(scope.row, 'title')">
            <div class="text-content" :class="{ expanded: isExpand(scope.row, 'title') }">
              {{ isExpand(scope.row, 'title') ? scope.row.title : truncateText(scope.row.title, 15) }}
            </div>
            <span class="toggle-indicator" v-if="scope.row.title && scope.row.title.length > 15">
        {{ isExpand(scope.row, 'title') ? '↑ 收起' : '↓ 展开' }}
      </span>
          </div>
        </template>
      </el-table-column>
<!--      <el-table-column label="文章摘要" align="center" prop="summary" />-->
      <el-table-column label="文章摘要" align="center" width="200">
        <template slot-scope="scope">
          <div class="text-container" @click="toggleExpand(scope.row, 'summary')">
            <div class="text-content" :class="{ expanded: isExpand(scope.row, 'summary') }">
              {{ isExpand(scope.row, 'summary') ? scope.row.summary : truncateText(scope.row.summary, 15) }}
            </div>
            <span class="toggle-indicator" v-if="scope.row.summary && scope.row.summary.length > 15">
        {{ isExpand(scope.row, 'summary') ? '↑ 收起' : '↓ 展开' }}
      </span>
          </div>
        </template>
      </el-table-column>
<!--      <el-table-column label="文章内容" align="center" prop="content" />-->
      <el-table-column label="文章内容" align="center" width="200">
        <template slot-scope="scope">
          <div class="text-container" @click="toggleExpand(scope.row, 'content')">
            <div class="text-content" :class="{ expanded: isExpand(scope.row, 'content') }">
              {{ isExpand(scope.row, 'content') ? scope.row.content : truncateText(scope.row.content, 15) }}
            </div>
            <span class="toggle-indicator" v-if="scope.row.content && scope.row.content.length > 15">
        {{ isExpand(scope.row, 'content') ? '↑ 收起' : '↓ 展开' }}
      </span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="封面图路径" align="center" prop="coverImageUrl" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.coverImageUrl" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="作者名称" align="center" prop="author" />
      <el-table-column label="发布时间" align="center" prop="publishTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.publishTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="修改时间" align="center" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="浏览次数" align="center" prop="viewCount" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:news:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:news:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改新闻文章对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="文章标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入文章标题" />
        </el-form-item>
        <!-- 添加/修改对话框中的分类选择 -->
        <el-form-item label="所属分类" prop="categoryId">
          <el-select
              v-model="form.categoryId"
              placeholder="请选择药品分类"
          >
            <el-option
                v-for="category in categories"
                :key="category.id"
                :label="category.name"
                :value="category.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="文章摘要" prop="summary">
          <el-input v-model="form.summary" placeholder="请输入文章摘要" />
        </el-form-item>
        <el-form-item label="文章内容">
          <editor v-model="form.content" :min-height="192"/>
        </el-form-item>
        <el-form-item label="封面图路径" prop="coverImageUrl">
          <image-upload v-model="form.coverImageUrl"/>
        </el-form-item>
        <el-form-item label="作者名称" prop="author">
          <el-input v-model="form.author" placeholder="请输入作者名称" />
        </el-form-item>
        <el-form-item label="状态 (0=草稿,1=已发布)" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态 (0=草稿,1=已发布)">
            <el-option
              v-for="dict in dict.type.sys_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listNews, getNews, delNews, addNews, updateNews } from "@/api/system/news"
import { listCategories } from '@/api/system/categories'
export default {
  name: "News",
  dicts: ['sys_yes_no'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 新闻文章表格数据
      newsList: [],
      expandMap: {},
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      categoryOptions: [],
      categories: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        categoryId: null,   // ← 只存 ID
        title: null,
        author: null,
        publishTime: null,
        status: null,
        name: null
      },
      // 表单参数（只存 id）
      form: {
        id: null,
        categoryId: null,   // ← 只存 ID
        title: null,
        summary: null,
        content: null,
        coverImageUrl: null,
        author: null,
        publishTime: null,
        updateTime: null,
        viewCount: null,
        isTop: null,
        status: null,
        name: null
      },
      // 表单校验
      rules: {
        categoryId: [
          { required: true, message: "所属分类ID不能为空", trigger: "change" }
        ],
        title: [
          { required: true, message: "文章标题不能为空", trigger: "blur" }
        ],
        summary: [
          { required: true, message: "文章摘要不能为空", trigger: "blur" }
        ],
        content: [
          { required: true, message: "文章内容不能为空", trigger: "blur" }
        ],
        author: [
          { required: true, message: "作者名称不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
    this.getCategories()
    this.getCategoryName(categoryId)
  },
  methods: {
    /** 查询新闻文章列表 */
    getList() {
      this.loading = true
      listNews(this.queryParams).then(response => {
        this.newsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getCategories() {
      // 设置足够大的pageSize获取所有分类
      listCategories({ pageNum: 1, pageSize: 9999 }).then(response => {
        this.categories = response.rows || []
        // 同步更新搜索表单的分类选项
        this.categoryOptions = this.categories.map(item => ({
          categoryId: item.id,
          name: item.name
        }))
      })
    },
    getCategoryName(categoryId) {
      const category = this.categories.find(item => item.id === categoryId)
      return category ? category.name : '未分类'
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        categoryId: null,
        title: null,
        summary: null,
        content: null,
        coverImageUrl: null,
        author: null,
        publishTime: null,
        updateTime: null,
        viewCount: null,
        isTop: null,
        status: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加新闻文章"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getNews(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改新闻文章"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateNews(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addNews(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除新闻文章编号为"' + ids + '"的数据项？').then(function() {
        return delNews(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/news/export', {
        ...this.queryParams
      }, `news_${new Date().getTime()}.xlsx`)
    },
    /* ===== 展开/收起功能 ===== */
// 文本截断
    truncateText(text, len) {
      if (!text) return ''
      return text.length > len ? text.substring(0, len) + '...' : text
    },
// 切换展开状态
    toggleExpand(row, field) {
      const id = row.id
      if (!this.expandMap[id]) this.$set(this.expandMap, id, {})
      const expandField = `expand${field.charAt(0).toUpperCase() + field.slice(1)}`
      this.$set(this.expandMap[id], expandField, !this.expandMap[id][expandField])
    },
// 获取展开状态
    isExpand(row, field) {
      const id = row.id
      const expandField = `expand${field.charAt(0).toUpperCase() + field.slice(1)}`
      return this.expandMap[id] && this.expandMap[id][expandField]
    }
  }
}
</script>

<style scoped>
/* 文本容器样式 */
.text-container {
  cursor: pointer;
  position: relative;
  padding: 4px 0;
  transition: all 0.2s ease;
}

/* 文本内容样式 */
.text-content {
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2; /* 默认显示2行 */
  -webkit-box-orient: vertical;
  line-height: 1.5;
  transition: all 0.3s ease;
}

/* 展开状态样式 */
.text-content.expanded {
  -webkit-line-clamp: unset; /* 展开时显示所有行 */
  white-space: normal;
}

/* 展开/收起指示器样式 */
.toggle-indicator {
  display: inline-block;
  color: #409eff;
  font-size: 12px;
  margin-top: 4px;
  transition: all 0.2s ease;
}

/* 鼠标悬停效果 */
.text-container:hover {
  background-color: #f5f7fa;
}
</style>
