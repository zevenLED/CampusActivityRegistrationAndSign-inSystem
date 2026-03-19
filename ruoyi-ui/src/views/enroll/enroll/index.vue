<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="报名用户姓名" prop="userName">
        <el-input
          v-model="queryParams.userName"
          placeholder="请输入报名用户姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="关联院系/部门表department.id，学生填院系、教职工填部门" prop="departmentId">
        <el-input
          v-model="queryParams.departmentId"
          placeholder="请输入关联院系/部门表department.id，学生填院系、教职工填部门"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="年级" prop="grade">
        <el-input
          v-model="queryParams.grade"
          placeholder="请输入年级"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="学号" prop="studentId">
        <el-input
          v-model="queryParams.studentId"
          placeholder="请输入学号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系电话" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入联系电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input
          v-model="queryParams.email"
          placeholder="请输入邮箱"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核人ID" prop="auditUserId">
        <el-input
          v-model="queryParams.auditUserId"
          placeholder="请输入审核人ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核时间" prop="auditTime">
        <el-date-picker clearable
          v-model="queryParams.auditTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择审核时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="审核备注" prop="auditRemark">
        <el-input
          v-model="queryParams.auditRemark"
          placeholder="请输入审核备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="报名时间" prop="enrollTime">
        <el-date-picker clearable
          v-model="queryParams.enrollTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择报名时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="逻辑删除：0-正常 1-删除" prop="isDeleted">
        <el-input
          v-model="queryParams.isDeleted"
          placeholder="请输入逻辑删除：0-正常 1-删除"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['enroll:enroll:add']"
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
          v-hasPermi="['enroll:enroll:edit']"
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
          v-hasPermi="['enroll:enroll:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['enroll:enroll:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="enrollList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="报名记录唯一ID" align="center" prop="enrollId" />
      <el-table-column label="关联活动主表activity.id，标识报名的具体活动" align="center" prop="activityId" />
      <el-table-column label="关联用户表user.id，标识报名用户" align="center" prop="userId" />
      <el-table-column label="报名用户姓名" align="center" prop="userName" />
      <el-table-column label="用户类型：1-学生 2-教职工 3-校外人员" align="center" prop="userType" />
      <el-table-column label="关联院系/部门表department.id，学生填院系、教职工填部门" align="center" prop="departmentId" />
      <el-table-column label="年级" align="center" prop="grade" />
      <el-table-column label="学号" align="center" prop="studentId" />
      <el-table-column label="联系电话" align="center" prop="phone" />
      <el-table-column label="邮箱" align="center" prop="email" />
      <el-table-column label="报名状态：1-待审核 2-审核通过 3-审核驳回 4-主动取消" align="center" prop="enrollStatus" />
      <el-table-column label="审核人ID" align="center" prop="auditUserId" />
      <el-table-column label="审核时间" align="center" prop="auditTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.auditTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审核备注" align="center" prop="auditRemark" />
      <el-table-column label="报名时间" align="center" prop="enrollTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.enrollTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="报名备注" align="center" prop="remark" />
      <el-table-column label="逻辑删除：0-正常 1-删除" align="center" prop="isDeleted" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['enroll:enroll:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['enroll:enroll:remove']"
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

    <!-- 添加或修改学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="报名用户姓名" prop="userName">
          <el-input v-model="form.userName" placeholder="请输入报名用户姓名" />
        </el-form-item>
        <el-form-item label="关联院系/部门表department.id，学生填院系、教职工填部门" prop="departmentId">
          <el-input v-model="form.departmentId" placeholder="请输入关联院系/部门表department.id，学生填院系、教职工填部门" />
        </el-form-item>
        <el-form-item label="年级" prop="grade">
          <el-input v-model="form.grade" placeholder="请输入年级" />
        </el-form-item>
        <el-form-item label="学号" prop="studentId">
          <el-input v-model="form.studentId" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="审核人ID" prop="auditUserId">
          <el-input v-model="form.auditUserId" placeholder="请输入审核人ID" />
        </el-form-item>
        <el-form-item label="审核时间" prop="auditTime">
          <el-date-picker clearable
            v-model="form.auditTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择审核时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="审核备注" prop="auditRemark">
          <el-input v-model="form.auditRemark" placeholder="请输入审核备注" />
        </el-form-item>
        <el-form-item label="报名时间" prop="enrollTime">
          <el-date-picker clearable
            v-model="form.enrollTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择报名时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="报名备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="逻辑删除：0-正常 1-删除" prop="isDeleted">
          <el-input v-model="form.isDeleted" placeholder="请输入逻辑删除：0-正常 1-删除" />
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
import { listEnroll, getEnroll, delEnroll, addEnroll, updateEnroll } from "@/api/enroll/enroll"

export default {
  name: "Enroll",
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
      // 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果表格数据
      enrollList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        activityId: null,
        userId: null,
        userName: null,
        userType: null,
        departmentId: null,
        grade: null,
        studentId: null,
        phone: null,
        email: null,
        enrollStatus: null,
        auditUserId: null,
        auditTime: null,
        auditRemark: null,
        enrollTime: null,
        isDeleted: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        activityId: [
          { required: true, message: "关联活动主表activity.id，标识报名的具体活动不能为空", trigger: "change" }
        ],
        userId: [
          { required: true, message: "关联用户表user.id，标识报名用户不能为空", trigger: "change" }
        ],
        userName: [
          { required: true, message: "报名用户姓名不能为空", trigger: "blur" }
        ],
        userType: [
          { required: true, message: "用户类型：1-学生 2-教职工 3-校外人员不能为空", trigger: "change" }
        ],
        phone: [
          { required: true, message: "联系电话不能为空", trigger: "blur" }
        ],
        enrollStatus: [
          { required: true, message: "报名状态：1-待审核 2-审核通过 3-审核驳回 4-主动取消不能为空", trigger: "change" }
        ],
        enrollTime: [
          { required: true, message: "报名时间不能为空", trigger: "blur" }
        ],
        isDeleted: [
          { required: true, message: "逻辑删除：0-正常 1-删除不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果列表 */
    getList() {
      this.loading = true
      listEnroll(this.queryParams).then(response => {
        this.enrollList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        enrollId: null,
        activityId: null,
        userId: null,
        userName: null,
        userType: null,
        departmentId: null,
        grade: null,
        studentId: null,
        phone: null,
        email: null,
        enrollStatus: null,
        auditUserId: null,
        auditTime: null,
        auditRemark: null,
        enrollTime: null,
        remark: null,
        isDeleted: null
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
      this.ids = selection.map(item => item.enrollId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const enrollId = row.enrollId || this.ids
      getEnroll(enrollId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.enrollId != null) {
            updateEnroll(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addEnroll(this.form).then(response => {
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
      const enrollIds = row.enrollId || this.ids
      this.$modal.confirm('是否确认删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果编号为"' + enrollIds + '"的数据项？').then(function() {
        return delEnroll(enrollIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('enroll/enroll/export', {
        ...this.queryParams
      }, `enroll_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
