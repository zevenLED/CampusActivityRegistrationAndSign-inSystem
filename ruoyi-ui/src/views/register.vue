<template>
  <div class="register">
    <el-form ref="registerForm" :model="registerForm" :rules="registerRules" class="register-form">
      <h3 class="title">{{title}}</h3>
      <el-form-item prop="username">
        <el-input v-model="registerForm.username" type="text" auto-complete="off" placeholder="账号">
          <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      <el-form-item prop="password">
        <el-input
          v-model="registerForm.password"
          type="password"
          auto-complete="off"
          placeholder="密码"
          @keyup.enter.native="handleRegister"
        >
          <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      <el-form-item prop="confirmPassword">
        <el-input
          v-model="registerForm.confirmPassword"
          type="password"
          auto-complete="off"
          placeholder="确认密码"
          @keyup.enter.native="handleRegister"
        >
          <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      <el-form-item prop="code" v-if="captchaEnabled">
        <el-input
          v-model="registerForm.code"
          auto-complete="off"
          placeholder="验证码"
          style="width: 63%"
          @keyup.enter.native="handleRegister"
        >
          <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" />
        </el-input>
        <div class="register-code">
          <img :src="codeUrl" @click="getCode" class="register-code-img"/>
        </div>
      </el-form-item>
      <el-form-item style="width:100%; margin-bottom: 20px;">
        <el-button
          :loading="loading"
          size="medium"
          type="primary"
          style="width:100%;"
          @click.native.prevent="handleRegister"
        >
          <span v-if="!loading">注 册</span>
          <span v-else>注 册 中...</span>
        </el-button>
      </el-form-item>
      <!--  底部  -->
      <div class="login-container">
        <span class="login-tip">已有账号?</span>
        <router-link class="login-link" :to="'/loginNews'">立即登录</router-link>
      </div>
    </el-form>
  </div>
</template>

<script>
import { getCodeImg, register } from "@/api/login"

export default {
  name: "Register",
  data() {
    const equalToPassword = (rule, value, callback) => {
      if (this.registerForm.password !== value) {
        callback(new Error("两次输入的密码不一致"))
      } else {
        callback()
      }
    }
    return {
      title: "欢迎注册",
      codeUrl: "",
      registerForm: {
        username: "",
        password: "",
        confirmPassword: "",
        code: "",
        uuid: ""
      },
      registerRules: {
        username: [
          { required: true, trigger: "blur", message: "请输入您的账号" },
          { min: 2, max: 20, message: '用户账号长度必须介于 2 和 20 之间', trigger: 'blur' }
        ],
        password: [
          { required: true, trigger: "blur", message: "请输入您的密码" },
          { min: 5, max: 20, message: "用户密码长度必须介于 5 和 20 之间", trigger: "blur" },
          { pattern: /^[^<>"'|\\]+$/, message: "不能包含非法字符：< > \" ' \\\ |", trigger: "blur" }
        ],
        confirmPassword: [
          { required: true, trigger: "blur", message: "请再次输入您的密码" },
          { required: true, validator: equalToPassword, trigger: "blur" }
        ],
        code: [{ required: true, trigger: "change", message: "请输入验证码" }]
      },
      loading: false,
      captchaEnabled: true
    }
  },
  created() {
    this.getCode()
  },
  methods: {
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled = res.captchaEnabled === undefined ? true : res.captchaEnabled
        if (this.captchaEnabled) {
          this.codeUrl = "data:image/gif;base64," + res.img
          this.registerForm.uuid = res.uuid
        }
      })
    },
    handleRegister() {
      this.$refs.registerForm.validate(valid => {
        if (valid) {
          this.loading = true
          register(this.registerForm).then(res => {
            const username = this.registerForm.username
            this.$alert("<font color='red'>恭喜你，您的账号 " + username + " 注册成功！</font>", '系统提示', {
              dangerouslyUseHTMLString: true,
              type: 'success'
            }).then(() => {
              this.$router.push("/login")
            }).catch(() => {})
          }).catch(() => {
            this.loading = false
            if (this.captchaEnabled) {
              this.getCode()
            }
          })
        }
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss">
/*  ==================================
 *  现代注册页 - 白色优雅设计
 *  ================================== */
$primary: #2656B6;          // 主色 - 品牌蓝
$accent: #1e4a96;           // 辅色 - 深蓝
$light: #f8fafc;           // 浅灰背景
$card: rgba(255, 255, 255, 0.95); // 卡片背景
$radius: 16px;

.register {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #ffffff 0%, #f1f5f9 50%, #e2e8f0 100%);
  position: relative;
  overflow: hidden;

  /* 几何装饰 - 优雅动效 */
  &::before,
  &::after {
    content: "";
    position: absolute;
    width: 600px;
    height: 600px;
    background: linear-gradient(135deg, rgba(38, 86, 182, 0.08) 0%, rgba(30, 74, 150, 0.12) 100%);
    border-radius: 50%;
    filter: blur(100px);
    animation: floatGentle 20s infinite ease-in-out;
  }
  &::before {
    top: -15%;
    left: -15%;
  }
  &::after {
    bottom: -15%;
    right: -15%;
    animation-delay: -10s;
    background: linear-gradient(135deg, rgba(38, 86, 182, 0.05) 0%, rgba(30, 74, 150, 0.08) 100%);
  }
}

@keyframes floatGentle {
  0%, 100% { transform: translate(0, 0) scale(1) rotate(0deg); }
  50% { transform: translate(20px, -30px) scale(1.1) rotate(2deg); }
}

/* 注册卡片 - 现代卡片设计 */
.register-form {
  width: 460px;
  max-width: 90vw;
  padding: 60px 50px;
  background: $card;
  backdrop-filter: blur(20px);
  border: 1px solid rgba(38, 86, 182, 0.1);
  border-radius: $radius;
  box-shadow:
    0 25px 50px rgba(38, 86, 182, 0.1),
    0 0 0 1px rgba(255, 255, 255, 0.8);
  z-index: 2;
  display: flex;
  flex-direction: column;
  gap: 24px;
}

/* 标题 */
.title {
  font-size: 32px;
  font-weight: 600;
  color: $primary;
  margin: 0 0 40px;
  letter-spacing: 1px;
  text-align: center;
  position: relative;

  &::after {
    content: "";
    position: absolute;
    bottom: -12px;
    left: 50%;
    transform: translateX(-50%);
    width: 60px;
    height: 3px;
    background: linear-gradient(90deg, $primary 0%, $accent 100%);
    border-radius: 2px;
  }
}

/* 输入框组 */
.el-input {
  height: 52px;
  background: rgba(248, 250, 252, 0.8);
  border-radius: $radius;
  overflow: hidden;
  border: 1px solid rgba(38, 86, 182, 0.1);
  transition: all 0.3s ease;
  position: relative;

  &:hover {
    border-color: rgba(38, 86, 182, 0.2);
    background: rgba(248, 250, 252, 1);
  }

  input {
    height: 52px !important;
    border: 0;
    background: transparent;
    color: #334155;
    font-size: 16px;
    padding-left: 50px !important;
    padding-right: 15px;

    &:-webkit-autofill {
      -webkit-text-fill-color: #334155;
      transition: background-color 5000s ease-in-out 0s;
      -webkit-box-shadow: 0 0 0 1000px rgba(248, 250, 252, 0.8) inset;
    }

    &::placeholder {
      color: #94a3b8;
    }

    &:focus {
      background: transparent;
    }
  }

  &.is-focus {
    border-color: $primary;
    box-shadow: 0 0 0 3px rgba(38, 86, 182, 0.1);
  }
}

/* 图标 */
.input-icon {
  position: absolute !important;
  left: 16px !important;
  top: 50% !important;
  transform: translateY(-50%) !important;
  color: $primary;
  font-size: 18px;
  opacity: 0.7;
  z-index: 2;
  pointer-events: none;
  width: 18px;
  height: 18px;
}

/* Element UI 输入框前缀图标覆盖 */
.el-input__prefix {
  left: 16px !important;
  top: 50% !important;
  transform: translateY(-50%) !important;
}

.el-input__inner {
  padding-left: 50px !important;
}

/* 验证码 */
.register-code {
  height: 52px;
  width: 130px;
  margin-left: 12px;
  border-radius: $radius;
  overflow: hidden;
  border: 1px solid rgba(38, 86, 182, 0.1);

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    cursor: pointer;
    transition: transform 0.3s;

    &:hover {
      transform: scale(1.05);
    }
  }
}

.register-code-img {
  height: 52px;
}

/* 注册按钮 */
.el-button--primary {
  width: 100%;
  height: 52px;
  font-size: 16px;
  font-weight: 600;
  letter-spacing: 1px;
  border: 0;
  border-radius: $radius;
  background: linear-gradient(135deg, $primary 0%, $accent 100%);
  box-shadow: 0 8px 25px rgba(38, 86, 182, 0.3);
  transition: all 0.3s ease;

  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 12px 35px rgba(38, 86, 182, 0.4);
    background: linear-gradient(135deg, $accent 0%, $primary 100%);
  }

  &:active {
    transform: translateY(0);
  }

  &.is-loading {
    background: linear-gradient(135deg, rgba(38, 86, 182, 0.8) 0%, rgba(30, 74, 150, 0.8) 100%);
  }
}

/* 响应式 */
@media (max-width: 576px) {
  .register-form {
    width: 90vw;
    padding: 40px 30px;
  }

  .title {
    font-size: 28px;
  }
}

/* 表单项对齐 */
.el-form-item__content {
  display: flex;
  align-items: center;
}

/* 登录链接样式 */
.login-container {
  text-align: center;
  margin-top: 0;
  padding-top: 5px;
  padding-bottom: 0;
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-wrap: wrap;
}

.login-tip {
  color: #64748b;
  font-size: 14px;
  margin-right: 6px;
  white-space: nowrap;
}

.login-link {
  color: $primary;
  font-size: 14px;
  font-weight: 500;
  text-decoration: none;
  transition: all 0.3s;
  white-space: nowrap;

  &:hover {
    color: $accent;
    text-decoration: underline;
  }
}

/* 确保底部链接不受表单项样式影响 */
.login-container {
  position: relative;
  z-index: 1;
}

/* 按钮区域间距 */
.el-form-item:last-of-type {
  margin-bottom: 20px !important;
}

/* 表单验证错误样式优化 */
.el-form-item.is-error .el-input {
  border-color: #f56565;
  box-shadow: 0 0 0 3px rgba(245, 101, 101, 0.1);
}

/* 表单项间距优化 */
.el-form-item {
  margin-bottom: 24px;
}

/* 整体布局优化 */
.register {
  align-items: center;
  padding: 40px 20px;
}
</style>
