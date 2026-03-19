<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="药品名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入药品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属分类" prop="catId">
        <el-select v-model="queryParams.catId" placeholder="请选择分类" clearable>
          <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="药品描述" prop="description">
        <el-input
          v-model="queryParams.description"
          placeholder="请输入药品描述"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value === 'Y' ? 1 : 0"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker clearable
          v-model="queryParams.createTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择创建时间">
        </el-date-picker>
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
          v-hasPermi="['system:products:add']"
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
          v-hasPermi="['system:products:edit']"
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
          v-hasPermi="['system:products:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:products:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
<!--      <el-table-column label="药品ID" align="center" prop="id" />-->
<!--      <el-table-column label="所属分类ID" align="center" prop="catId" />-->
      <el-table-column label="所属分类" align="center" prop="catId">
        <template slot-scope="scope">
          <!-- 通过find找到对应的分类名称 -->
          <span v-if="scope.row.catId">
          {{ getCategoryName(scope.row.catId) }}
         </span>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="药品名称" align="center" prop="name" />
      <el-table-column label="药品描述" align="center" prop="description" />
      <el-table-column label="销售价格" align="center" prop="price" />
      <el-table-column label="原价 (划线价)" align="center" prop="originalPrice" />
      <el-table-column label="库存数量" align="center" prop="stock" />
      <el-table-column label="销量" align="center" prop="salesVolume" />
      <el-table-column label="主图路径" align="center" prop="mainImageUrl" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.mainImageUrl" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="状态 (0=草稿,1=已发布)" align="center" prop="status">
        <template slot-scope="scope">
            <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="规格选项 (颜色/尺码等)" align="center" prop="specOptions" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="修改时间" align="center" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:products:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:products:remove']"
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

    <!-- 添加或修改药品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="药品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入药品名称" />
        </el-form-item>
        <el-form-item label="所属分类" prop="catId">
          <el-select
              v-model="form.catId"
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
        <el-form-item label="药品描述" prop="description">
          <el-input v-model="form.description" placeholder="请输入药品描述" />
        </el-form-item>
        <el-form-item label="销售价格" prop="price">
          <el-input v-model="form.price" placeholder="请输入销售价格" />
        </el-form-item>
        <el-form-item label="原价 (划线价)" prop="originalPrice">
          <el-input v-model="form.originalPrice" placeholder="请输入原价 (划线价)" />
        </el-form-item>
        <el-form-item label="库存数量" prop="stock">
          <el-input v-model="form.stock" placeholder="请输入库存数量" />
        </el-form-item>
        <el-form-item label="主图路径" prop="mainImageUrl">
          <image-upload v-model="form.mainImageUrl"/>
        </el-form-item>
        <el-form-item label="状态 (0=草稿,1=已发布)" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态 (0=草稿,1=已发布)">
            <el-option
              v-for="dict in dict.type.sys_yes_no"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value === 'Y' ? 1 : 0"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="规格选项 (颜色/尺码等)" prop="specOptions">
          <el-input v-model="form.specOptions" placeholder="请输入规格选项 (颜色/尺码等)" />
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
import { listProducts, getProducts, delProducts, addProducts, updateProducts } from "@/api/system/products"
import { listProductCategories } from "@/api/system/productCategories" // 引入分类接口
export default {
  name: "Products",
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
      // 药品表格数据
      productsList: [],
      categories: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        catId: null,
        name: null,
        description: null,
        status: null,
        createTime: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        catId: [
          { required: true, message: "所属分类ID不能为空", trigger: "change" }
        ],
        name: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        price: [
          { required: true, message: "销售价格不能为空", trigger: "blur" }
        ],
        stock: [
          { required: true, message: "库存数量不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
    this.getCategories()
    this.getCategoryName(catId)
  },
  methods: {
    /** 查询药品列表 */
    getList() {
      this.loading = true
      listProducts(this.queryParams).then(response => {
        this.productsList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getCategories() {
      // 设置足够大的pageSize获取所有分类
      listProductCategories({ pageNum: 1, pageSize: 9999 }).then(response => {
        this.categories = response.rows || []
      })
    },
    getCategoryName(catId) {
      const category = this.categories.find(item => item.id === catId)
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
      this.title = "添加药品"
    },
    /** 修改按钮操作 */
    // handleUpdate(row) {
    //   this.reset()
    //   const id = row.id || this.ids
    //   getProducts(id).then(response => {
    //     this.form = response.data
    //     this.open = true
    //     this.title = "修改药品"
    //   })
    // },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getProducts(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改药品"

        // 可选：根据业务需求决定编辑时是否禁用分类选择
        if (this.form.id) {
          this.isEditDisabled = true // 例如：已发布的药品不允许修改分类
        } else {
          this.isEditDisabled = false
        }
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProducts(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addProducts(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除药品编号为"' + ids + '"的数据项？').then(function() {
        return delProducts(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/products/export', {
        ...this.queryParams
      }, `products_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
