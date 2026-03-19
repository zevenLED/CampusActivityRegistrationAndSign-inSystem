<template>
  <div class="login">
    <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
      <h3 class="title">{{title}}-后台系统</h3>
      <el-form-item prop="username">
        <el-input
          v-model="loginForm.username"
          type="text"
          auto-complete="off"
          placeholder="账号"
        >
          <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      <el-form-item prop="password">
        <el-input
          v-model="loginForm.password"
          type="password"
          auto-complete="off"
          placeholder="密码"
          @keyup.enter.native="handleLogin"
        >
          <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
        </el-input>
      </el-form-item>
      <el-form-item prop="code" v-if="captchaEnabled">
        <el-input
          v-model="loginForm.code"
          auto-complete="off"
          placeholder="验证码"
          style="width: 63%"
          @keyup.enter.native="handleLogin"
        >
          <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" />
        </el-input>
        <div class="login-code">
          <img :src="codeUrl" @click="getCode" class="login-code-img"/>
        </div>
      </el-form-item>
      <el-checkbox v-model="loginForm.rememberMe" style="margin:0px 0px 25px 0px;">记住密码</el-checkbox>
      <el-form-item style="width:100%;">
        <el-button
          :loading="loading"
          size="medium"
          type="primary"
          style="width:100%;"
          @click.native.prevent="handleLogin"
        >
          <span v-if="!loading">登 录</span>
          <span v-else>登 录 中...</span>
        </el-button>
<!--        <div style="float: right;" v-if="register">-->
<!--          <router-link class="link-type" :to="'/register'">立即注册</router-link>-->
<!--        </div>-->
      </el-form-item>
    </el-form>
    <!--  底部  -->
<!--    <div class="el-login-footer">-->
<!--      <span>Copyright © 2018-2025 ruoyi.vip All Rights Reserved.</span>-->
<!--    </div>-->
  </div>
</template>

<script>
import { getCodeImg } from "@/api/login"
import Cookies from "js-cookie"
import { encrypt, decrypt } from '@/utils/jsencrypt'

export default {
  name: "Login",
  data() {
    return {
      title: "欢迎登录",
      codeUrl: "",
      loginForm: {
        username: "",
        password: "",
        rememberMe: false,
        code: "",
        uuid: ""
      },
      loginRules: {
        username: [
          { required: true, trigger: "blur", message: "请输入您的账号" }
        ],
        password: [
          { required: true, trigger: "blur", message: "请输入您的密码" }
        ],
        code: [{ required: true, trigger: "change", message: "请输入验证码" }]
      },
      loading: false,
      // 验证码开关
      captchaEnabled: true,
      // 注册开关
      register: true,
      redirect: undefined
    }
  },
  watch: {
    $route: {
      handler: function(route) {
        this.redirect = route.query && route.query.redirect
      },
      immediate: true
    }
  },
  created() {
    this.getCode()
    this.getCookie()
  },
  methods: {
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled = res.captchaEnabled === undefined ? true : res.captchaEnabled
        if (this.captchaEnabled) {
          this.codeUrl = "data:image/gif;base64," + res.img
          this.loginForm.uuid = res.uuid
        }
      })
    },
    getCookie() {
      const username = Cookies.get("username")
      const password = Cookies.get("password")
      const rememberMe = Cookies.get('rememberMe')
      this.loginForm = {
        username: username === undefined ? this.loginForm.username : username,
        password: password === undefined ? this.loginForm.password : decrypt(password),
        rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
      }
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          if (this.loginForm.rememberMe) {
            Cookies.set("username", this.loginForm.username, { expires: 30 })
            Cookies.set("password", encrypt(this.loginForm.password), { expires: 30 })
            Cookies.set('rememberMe', this.loginForm.rememberMe, { expires: 30 })
          } else {
            Cookies.remove("username")
            Cookies.remove("password")
            Cookies.remove('rememberMe')
          }
          this.$store.dispatch("Login", this.loginForm).then(() => {
            this.$router.push({ path: this.redirect || "/index" }).catch(()=>{})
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
 *  管理员登录页 - 专业后台风格
 *  ================================== */
$primary: #2656B6;          // 主色 - 品牌蓝
$accent: #1e4a96;           // 辅色 - 深蓝
$admin-bg: #f0f2f5;         // 管理后台灰色背景
$card: #ffffff;             // 纯白卡片
$radius: 8px;               // 较小圆角，更商务

.login {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, $admin-bg 0%, #e6e9f0 100%);
  position: relative;
  padding: 20px;

  /* 简洁的几何装饰 */
  &::before {
    content: "";
    position: absolute;
    top: 10%;
    right: 10%;
    width: 200px;
    height: 200px;
    background: linear-gradient(45deg, rgba(38, 86, 182, 0.05), rgba(30, 74, 150, 0.03));
    border-radius: 50%;
    filter: blur(60px);
  }

  &::after {
    content: "";
    position: absolute;
    bottom: 15%;
    left: 15%;
    width: 150px;
    height: 150px;
    background: linear-gradient(45deg, rgba(38, 86, 182, 0.03), rgba(30, 74, 150, 0.02));
    border-radius: 50%;
    filter: blur(40px);
  }
}

/* 管理员登录卡片 - 商务风格 */
.login-form {
  width: 420px;
  max-width: 90vw;
  padding: 45px 40px;
  background: $card;
  border-radius: $radius;
  box-shadow:
    0 4px 25px rgba(0, 0, 0, 0.1),
    0 0 1px rgba(38, 86, 182, 0.2);
  border: 1px solid rgba(38, 86, 182, 0.08);
  z-index: 2;
}

/* 标题 - 专业风格 */
.title {
  font-size: 24px;
  font-weight: 600;
  color: $primary;
  margin: 0 0 35px;
  text-align: center;
  position: relative;

  &::after {
    content: "";
    position: absolute;
    bottom: -10px;
    left: 50%;
    transform: translateX(-50%);
    width: 40px;
    height: 2px;
    background: $primary;
    border-radius: 1px;
  }
}

/* 输入框组 - 简洁商务风格 */
.el-input {
  height: 45px;
  background: #fafbfc;
  border-radius: $radius;
  border: 1px solid #e4e7ed;
  transition: all 0.3s ease;
  position: relative;

  &:hover {
    border-color: rgba(38, 86, 182, 0.3);
    background: #ffffff;
  }

  input {
    height: 45px !important;
    border: 0;
    background: transparent;
    color: #303133;
    font-size: 14px;
    padding-left: 45px !important;
    padding-right: 15px;

    &:-webkit-autofill {
      -webkit-text-fill-color: #303133;
      transition: background-color 5000s ease-in-out 0s;
      -webkit-box-shadow: 0 0 0 1000px #fafbfc inset;
    }

    &::placeholder {
      color: #c0c4cc;
    }

    &:focus {
      background: transparent;
    }
  }

  &.is-focus {
    border-color: $primary;
    box-shadow: 0 0 0 2px rgba(38, 86, 182, 0.2);
  }
}

/* 图标 */
.input-icon {
  position: absolute !important;
  left: 15px !important;
  top: 50% !important;
  transform: translateY(-50%) !important;
  color: $primary;
  font-size: 16px;
  opacity: 0.8;
  z-index: 2;
  pointer-events: none;
  width: 16px;
  height: 16px;
}

/* Element UI 覆盖 */
.el-input__prefix {
  left: 15px !important;
  top: 50% !important;
  transform: translateY(-50%) !important;
}

.el-input__inner {
  padding-left: 45px !important;
}

/* 验证码 */
.login-code {
  height: 45px;
  width: 110px;
  margin-left: 10px;
  border-radius: $radius;
  overflow: hidden;
  border: 1px solid #e4e7ed;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    cursor: pointer;
    transition: opacity 0.3s;

    &:hover {
      opacity: 0.8;
    }
  }
}

.login-code-img {
  height: 45px;
}

/* 记住密码 */
.el-checkbox {
  color: #606266;
  margin: 0 0 25px !important;
  font-size: 14px;

  &__input.is-checked + &__label {
    color: $primary !important;
  }

  &__inner {
    border-color: #dcdfe6;

    &:hover {
      border-color: $primary;
    }
  }

  &__input.is-checked &__inner {
    background-color: $primary;
    border-color: $primary;
  }
}

/* 登录按钮 - 商务风格 */
.el-button--primary {
  width: 100%;
  height: 45px;
  font-size: 16px;
  font-weight: 500;
  border: 0;
  border-radius: $radius;
  background: linear-gradient(135deg, $primary 0%, $accent 100%);
  box-shadow: 0 4px 15px rgba(38, 86, 182, 0.3);
  transition: all 0.3s ease;

  &:hover {
    transform: translateY(-1px);
    box-shadow: 0 6px 20px rgba(38, 86, 182, 0.4);
    background: linear-gradient(135deg, $accent 0%, $primary 100%);
  }

  &:active {
    transform: translateY(0);
  }

  &.is-loading {
    background: linear-gradient(135deg, rgba(38, 86, 182, 0.7) 0%, rgba(30, 74, 150, 0.7) 100%);
  }
}

/* 注册链接 */
.link-type {
  color: $primary;
  font-size: 13px;
  text-decoration: none;
  transition: color 0.3s;

  &:hover {
    color: $accent;
    text-decoration: underline;
  }
}

/* 表单项间距 */
.el-form-item {
  margin-bottom: 22px;
}

/* 表单项对齐 */
.el-form-item__content {
  display: flex;
  align-items: center;
}

/* 表单验证错误样式 */
.el-form-item.is-error .el-input {
  border-color: #f56c6c;
  box-shadow: 0 0 0 2px rgba(245, 108, 108, 0.2);
}

/* 响应式 */
@media (max-width: 576px) {
  .login-form {
    width: 90vw;
    padding: 35px 25px;
  }

  .title {
    font-size: 22px;
  }
}

/* 整体布局优化 */
.login {
  align-items: center;
  padding: 40px 20px;
}
</style>
