<template>
  <div class="login-container">
    <div class="login-form-wrapper">
      <div class="login-logo">
        <div class="logo-icon">
          <el-icon class="logo-main-icon"><i class="el-icon-s-operation"></i></el-icon>
        </div>
        <h2>医院排班管理系统</h2>
        <p>Welcome to Hospital Scheduling System</p>
      </div>
      <el-form :model="loginForm" :rules="loginRules" ref="loginForm" label-width="80px" class="login-form">
        <el-form-item label="用户名" prop="username">
          <el-input id="login-username" name="username" v-model="loginForm.username" placeholder="请输入用户名" prefix-icon="el-icon-user" autocomplete="off" class="login-input"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input id="login-password" name="password" v-model="loginForm.password" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password autocomplete="off" class="login-input"></el-input>
        </el-form-item>
        <el-form-item>
          <div class="login-options">
            <el-checkbox id="login-remember" name="remember" v-model="loginForm.remember" class="login-remember">记住密码</el-checkbox>
            <el-link type="primary" :underline="false" class="login-forgot">忘记密码？</el-link>
          </div>
        </el-form-item>
        <el-form-item>
          <div class="login-tips">
            <div class="tips-header">
              <el-icon class="tips-icon"><i class="el-icon-info"></i></el-icon>
              <span>测试账号</span>
            </div>
            <div class="tips-content">
              <p><span class="role-tag admin-tag">管理员</span> admin / 默认密码</p>
              <p><span class="role-tag doctor-tag">科室主任</span> director / 默认密码</p>
              <p><span class="role-tag patient-tag">医院职工</span> staff / 默认密码</p>
            </div>
          </div>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" @click="handleLogin" :loading="loading">
            <el-icon class="login-btn-icon"><i class="el-icon-right"></i></el-icon>
            登录系统
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        username: 'admin',
        password: '123456',
        remember: false
      },
      loginRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, max: 32, message: '长度在 6 到 32 个字符', trigger: 'blur' }
        ]
      },
      loading: false
    }
  },
  methods: {
    handleLogin() {
      this.$refs.loginForm.validate((valid) => {
        if (valid) {
          this.loading = true
          // 调用登录接口
          this.$store.dispatch('login', this.loginForm).then(() => {
            this.$router.push('/home')
          }).catch(() => {
            this.loading = false
          }).finally(() => {
            this.loading = false
          })
        } else {
          console.log('表单验证失败')
          return false
        }
      })
    }
  }
}
</script>

<style lang="scss">
.login-container {
  width: 100%;
  height: 100vh;
  background: linear-gradient(135deg, #1e3c72 0%, #2a5298 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  position: relative;

  // 背景装饰
  &::before {
    content: '';
    position: absolute;
    top: -50%;
    left: -50%;
    width: 200%;
    height: 200%;
    background: radial-gradient(circle, rgba(255,255,255,0.1) 1px, transparent 1px);
    background-size: 50px 50px;
    animation: move 20s linear infinite;
  }

  @keyframes move {
    0% {
      transform: translate(0, 0);
    }
    100% {
      transform: translate(50px, 50px);
    }
  }

  .login-form-wrapper {
    width: 90%;
    max-width: 420px;
    background: rgba(255, 255, 255, 0.95);
    border-radius: 20px;
    box-shadow: 0 20px 40px rgba(0, 0, 0, 0.3);
    padding: 40px;
    backdrop-filter: blur(15px);
    z-index: 10;
    transition: all 0.3s ease;
    margin: 0 20px;

    &:hover {
      box-shadow: 0 25px 50px rgba(0, 0, 0, 0.4);
      transform: translateY(-8px);
    }

    .login-logo {
      text-align: center;
      margin-bottom: 35px;

      .logo-icon {
        width: 80px;
        height: 80px;
        background: linear-gradient(135deg, #1e3c72 0%, #2a5298 100%);
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin: 0 auto 20px;
        box-shadow: 0 8px 20px rgba(42, 82, 152, 0.3);

        .logo-main-icon {
          font-size: 40px;
          color: white;
        }
      }

      h2 {
        color: #1e3c72;
        font-size: 28px;
        font-weight: 700;
        margin-bottom: 10px;
        letter-spacing: 1px;
      }

      p {
        color: #667eea;
        font-size: 14px;
        font-weight: 500;
        letter-spacing: 0.5px;
      }
    }

    .login-form {
      .login-input {
        height: 48px;
        font-size: 16px;
        border-radius: 8px;
        border: 1px solid #e0e6ed;
        transition: all 0.3s ease;

        &:focus {
          border-color: #667eea;
          box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.1);
        }
      }

      .login-btn {
          width: 100%;
          height: 52px;
          font-size: 18px;
          font-weight: 600;
          border-radius: 12px;
          background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
          border: none;
          transition: all 0.3s ease;
          display: flex;
          align-items: center;
          justify-content: flex-start;
          padding-left: 20px;

          .login-btn-icon {
            margin-right: 10px;
            font-size: 18px;
          }

          &:hover {
            transform: translateY(-3px);
            box-shadow: 0 12px 25px rgba(102, 126, 234, 0.5);
          }

          &:active {
            transform: translateY(0);
          }
        }

      .login-tips {
        text-align: left;
      }

      .login-options {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20px;

        .login-remember {
          font-size: 14px;
          color: #606266;

          .el-checkbox__label {
            font-size: 14px;
          }
        }

        .login-forgot {
          font-size: 14px;
          color: #667eea;
          transition: color 0.3s ease;

          &:hover {
            color: #764ba2;
          }
        }
      }

      .login-tips {
        background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
        border: 1px solid #e0e6ed;
        border-radius: 12px;
        padding: 20px;
        margin-bottom: 25px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);

        .tips-header {
          display: flex;
          align-items: center;
          margin-bottom: 15px;

          .tips-icon {
            font-size: 18px;
            color: #667eea;
            margin-right: 10px;
          }

          span {
            font-size: 16px;
            font-weight: 600;
            color: #1e3c72;
          }
        }

        .tips-content {
          text-align: left;
          
          p {
            margin: 10px 0;
            font-size: 14px;
            color: #606266;
            display: flex;
            align-items: center;

            .role-tag {
              display: inline-block;
              padding: 4px 12px;
              border-radius: 16px;
              font-size: 13px;
              font-weight: 600;
              margin-right: 12px;
              color: white;
              min-width: 85px;
              text-align: center;
              box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            }

            .admin-tag {
              background: linear-gradient(135deg, #409eff 0%, #66b1ff 100%);
            }

            .doctor-tag {
              background: linear-gradient(135deg, #67c23a 0%, #85ce61 100%);
            }

            .patient-tag {
              background: linear-gradient(135deg, #e6a23c 0%, #ebb563 100%);
            }

            .reception-tag {
              background: linear-gradient(135deg, #f56c6c 0%, #f78989 100%);
            }
          }
        }
      }

      .el-form-item {
        margin-bottom: 22px;
        text-align: left;
      }
    }
  }
}
</style>
