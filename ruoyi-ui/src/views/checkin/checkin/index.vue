<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="签到用户姓名" prop="userName">
        <el-input
          v-model="queryParams.userName"
          placeholder="请输入签到用户姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="签到时间" prop="checkinTime">
        <el-date-picker clearable
          v-model="queryParams.checkinTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择签到时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="签退时间" prop="checkoutTime">
        <el-date-picker clearable
          v-model="queryParams.checkoutTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择签退时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="迟到分钟数" prop="lateMinute">
        <el-input
          v-model="queryParams.lateMinute"
          placeholder="请输入迟到分钟数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="早退分钟数" prop="earlyMinute">
        <el-input
          v-model="queryParams.earlyMinute"
          placeholder="请输入早退分钟数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="签到操作员ID" prop="checkinOperatorId">
        <el-input
          v-model="queryParams.checkinOperatorId"
          placeholder="请输入签到操作员ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="签到备注" prop="checkinRemark">
        <el-input
          v-model="queryParams.checkinRemark"
          placeholder="请输入签到备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['checkin:checkin:add']"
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
          v-hasPermi="['checkin:checkin:edit']"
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
          v-hasPermi="['checkin:checkin:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['checkin:checkin:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="checkinList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="签到记录唯一ID" align="center" prop="checkinId" />
      <el-table-column label="关联活动主表activity.id，标识签到的活动" align="center" prop="activityId" />
      <el-table-column label="关联报名表activity_enroll.enroll_id" align="center" prop="enrollId" />
      <el-table-column label="关联用户表user.id，标识签到用户" align="center" prop="userId" />
      <el-table-column label="签到用户姓名" align="center" prop="userName" />
      <el-table-column label="用户类型：1-学生 2-教职工 3-校外人员" align="center" prop="userType" />
      <el-table-column label="签到方式：1-扫码签到 2-刷卡签到 3-人工录入 4-人脸签到" align="center" prop="checkinType" />
      <el-table-column label="签到时间" align="center" prop="checkinTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkinTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="签退时间" align="center" prop="checkoutTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkoutTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="签到状态：1-正常签到 2-迟到 3-早退 4-缺席 5-补签" align="center" prop="checkinStatus" />
      <el-table-column label="迟到分钟数" align="center" prop="lateMinute" />
      <el-table-column label="早退分钟数" align="center" prop="earlyMinute" />
      <el-table-column label="签到操作员ID" align="center" prop="checkinOperatorId" />
      <el-table-column label="签到备注" align="center" prop="checkinRemark" />
      <el-table-column label="逻辑删除：0-正常 1-删除" align="center" prop="isDeleted" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['checkin:checkin:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['checkin:checkin:remove']"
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

    <!-- 添加或修改学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="签到用户姓名" prop="userName">
          <el-input v-model="form.userName" placeholder="请输入签到用户姓名" />
        </el-form-item>
        <el-form-item label="签到时间" prop="checkinTime">
          <el-date-picker clearable
            v-model="form.checkinTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择签到时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="签退时间" prop="checkoutTime">
          <el-date-picker clearable
            v-model="form.checkoutTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择签退时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="迟到分钟数" prop="lateMinute">
          <el-input v-model="form.lateMinute" placeholder="请输入迟到分钟数" />
        </el-form-item>
        <el-form-item label="早退分钟数" prop="earlyMinute">
          <el-input v-model="form.earlyMinute" placeholder="请输入早退分钟数" />
        </el-form-item>
        <el-form-item label="签到操作员ID" prop="checkinOperatorId">
          <el-input v-model="form.checkinOperatorId" placeholder="请输入签到操作员ID" />
        </el-form-item>
        <el-form-item label="签到备注" prop="checkinRemark">
          <el-input v-model="form.checkinRemark" placeholder="请输入签到备注" />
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
import { listCheckin, getCheckin, delCheckin, addCheckin, updateCheckin } from "@/api/checkin/checkin"

export default {
  name: "Checkin",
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
      // 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式表格数据
      checkinList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        activityId: null,
        enrollId: null,
        userId: null,
        userName: null,
        userType: null,
        checkinType: null,
        checkinTime: null,
        checkoutTime: null,
        checkinStatus: null,
        lateMinute: null,
        earlyMinute: null,
        checkinOperatorId: null,
        checkinRemark: null,
        isDeleted: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        activityId: [
          { required: true, message: "关联活动主表activity.id，标识签到的活动不能为空", trigger: "change" }
        ],
        userId: [
          { required: true, message: "关联用户表user.id，标识签到用户不能为空", trigger: "change" }
        ],
        userName: [
          { required: true, message: "签到用户姓名不能为空", trigger: "blur" }
        ],
        userType: [
          { required: true, message: "用户类型：1-学生 2-教职工 3-校外人员不能为空", trigger: "change" }
        ],
        checkinType: [
          { required: true, message: "签到方式：1-扫码签到 2-刷卡签到 3-人工录入 4-人脸签到不能为空", trigger: "change" }
        ],
        checkinTime: [
          { required: true, message: "签到时间不能为空", trigger: "blur" }
        ],
        checkinStatus: [
          { required: true, message: "签到状态：1-正常签到 2-迟到 3-早退 4-缺席 5-补签不能为空", trigger: "change" }
        ],
        createTime: [
          { required: true, message: "记录创建时间不能为空", trigger: "blur" }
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
    /** 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式列表 */
    getList() {
      this.loading = true
      listCheckin(this.queryParams).then(response => {
        this.checkinList = response.rows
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
        checkinId: null,
        activityId: null,
        enrollId: null,
        userId: null,
        userName: null,
        userType: null,
        checkinType: null,
        checkinTime: null,
        checkoutTime: null,
        checkinStatus: null,
        lateMinute: null,
        earlyMinute: null,
        checkinOperatorId: null,
        checkinRemark: null,
        createTime: null,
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
      this.ids = selection.map(item => item.checkinId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const checkinId = row.checkinId || this.ids
      getCheckin(checkinId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.checkinId != null) {
            updateCheckin(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addCheckin(this.form).then(response => {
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
      const checkinIds = row.checkinId || this.ids
      this.$modal.confirm('是否确认删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式编号为"' + checkinIds + '"的数据项？').then(function() {
        return delCheckin(checkinIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('checkin/checkin/export', {
        ...this.queryParams
      }, `checkin_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
