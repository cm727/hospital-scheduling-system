<template>
  <div class="profile-container">
    <el-card shadow="never" class="profile-card">
      <template slot="header">
        <div class="card-header">
          <span>个人信息</span>
        </div>
      </template>
      
      <el-tabs v-model="activeTab">
        <el-tab-pane label="基本信息" name="basic">
          <el-form :model="userInfo" :rules="rules" ref="formRef" label-width="120px">
            <el-form-item label="用户名" prop="userName">
              <el-input v-model="userInfo.userName" disabled></el-input>
            </el-form-item>
            <el-form-item label="姓名" prop="nickName">
              <el-input v-model="userInfo.nickName"></el-input>
            </el-form-item>
            <el-form-item label="部门" prop="deptName">
              <el-input v-model="userInfo.deptName" disabled></el-input>
            </el-form-item>
            <el-form-item label="手机号" prop="phonenumber">
              <el-input v-model="userInfo.phonenumber"></el-input>
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="userInfo.email"></el-input>
            </el-form-item>
            <el-form-item label="状态">
              <el-tag :type="userInfo.status === '0' ? 'success' : 'danger'">
                {{ userInfo.status === '0' ? '正常' : '禁用' }}
              </el-tag>
            </el-form-item>
            <el-form-item label="创建时间">
              <el-input v-model="userInfo.createTime" disabled></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveBasicInfo">保存修改</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
        
        <el-tab-pane label="修改密码" name="password">
          <el-form :model="passwordForm" :rules="passwordRules" ref="passwordRef" label-width="120px">
            <el-form-item label="原密码" prop="oldPassword">
              <el-input v-model="passwordForm.oldPassword" type="password"></el-input>
            </el-form-item>
            <el-form-item label="新密码" prop="newPassword">
              <el-input v-model="passwordForm.newPassword" type="password"></el-input>
            </el-form-item>
            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input v-model="passwordForm.confirmPassword" type="password"></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="changePassword">修改密码</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
        
        <el-tab-pane label="头像设置" name="avatar">
          <div class="avatar-container">
            <el-upload
              class="avatar-uploader"
              action="/system/user/profile/avatar"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
              :before-upload="beforeAvatarUpload"
            >
              <img v-if="userInfo.avatar" :src="userInfo.avatar" class="avatar">
              <i v-else class="el-icon-plus avatar-uploader-icon"></i>
            </el-upload>
            <p class="avatar-tip">点击上传头像</p>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Profile',
  data() {
    return {
      activeTab: 'basic',
      userInfo: {
        userId: null,
        userName: '',
        nickName: '',
        deptName: '',
        phonenumber: '',
        email: '',
        status: '',
        createTime: '',
        avatar: ''
      },
      passwordForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      rules: {
        nickName: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        phonenumber: [
          { required: true, message: '请输入手机号', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
        ]
      },
      passwordRules: {
        oldPassword: [
          { required: true, message: '请输入原密码', trigger: 'blur' }
        ],
        newPassword: [
          { required: true, message: '请输入新密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '请确认新密码', trigger: 'blur' },
          {
            validator: (rule, value, callback) => {
              if (value !== this.passwordForm.newPassword) {
                callback(new Error('两次输入的密码不一致'))
              } else {
                callback()
              }
            },
            trigger: 'blur'
          }
        ]
      }
    }
  },
  created() {
    this.getUserInfo()
  },
  methods: {
    getUserInfo() {
      // 从Vuex store获取当前登录的用户名
      const username = this.$store.state.userInfo.username
      if (username) {
        // 模拟用户信息，根据用户名获取不同的用户详情
        this.getUserInfoByUsername(username)
      }
    },
    getUserInfoByUsername(username) {
      // 模拟用户信息数据
      const mockUsers = {
        'admin': {
          userId: 1,
          userName: 'admin',
          nickName: '系统管理员',
          deptName: '信息科',
          phonenumber: '13800138001',
          email: 'admin@example.com',
          status: '0',
          createTime: '2023-01-01 00:00:00',
          avatar: ''
        },
        'director': {
          userId: 2,
          userName: 'director',
          nickName: '科室主任',
          deptName: '内科',
          phonenumber: '13800138002',
          email: 'director@example.com',
          status: '0',
          createTime: '2023-01-02 00:00:00',
          avatar: ''
        },
        'staff': {
          userId: 3,
          userName: 'staff',
          nickName: '医院职工',
          deptName: '后勤科',
          phonenumber: '13800138003',
          email: 'staff@example.com',
          status: '0',
          createTime: '2023-01-03 00:00:00',
          avatar: ''
        },
        'doctor1': {
          userId: 4,
          userName: 'doctor1',
          nickName: '王医生',
          deptName: '外科',
          phonenumber: '13800138004',
          email: 'doctor1@example.com',
          status: '0',
          createTime: '2023-01-04 00:00:00',
          avatar: ''
        },
        'patient1': {
          userId: 5,
          userName: 'patient1',
          nickName: '张三（患者）',
          deptName: '无',
          phonenumber: '13800138005',
          email: 'patient1@example.com',
          status: '0',
          createTime: '2023-01-05 00:00:00',
          avatar: ''
        },
        'reception1': {
          userId: 6,
          userName: 'reception1',
          nickName: '前台工作人员',
          deptName: '前台',
          phonenumber: '13800138006',
          email: 'reception1@example.com',
          status: '0',
          createTime: '2023-01-06 00:00:00',
          avatar: ''
        }
      }
      
      // 获取模拟用户信息
      const userData = mockUsers[username] || {
        userId: 0,
        userName: username,
        nickName: username,
        deptName: '无',
        phonenumber: '',
        email: '',
        status: '0',
        createTime: new Date().toISOString(),
        avatar: ''
      }
      
      this.userInfo = userData
    },
    saveBasicInfo() {
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          // 模拟保存成功
          setTimeout(() => {
            this.$message.success('保存成功')
          }, 500)
        }
      })
    },
    changePassword() {
      this.$refs.passwordRef.validate((valid) => {
        if (valid) {
          // 模拟密码修改成功
          setTimeout(() => {
            this.$message.success('密码修改成功')
            this.passwordForm = {
              oldPassword: '',
              newPassword: '',
              confirmPassword: ''
            }
          }, 500)
        }
      })
    },
    handleAvatarSuccess(response, file) {
      // 模拟头像上传成功
      const avatarUrl = URL.createObjectURL(file.raw)
      this.userInfo.avatar = avatarUrl
      this.$message.success('头像上传成功')
    },
    beforeAvatarUpload(file) {
      const isJPG = file.type === 'image/jpeg' || file.type === 'image/png'
      const isLt2M = file.size / 1024 / 1024 < 2

      if (!isJPG) {
        this.$message.error('上传头像图片只能是 JPG 或 PNG 格式!')
      }
      if (!isLt2M) {
        this.$message.error('上传头像图片大小不能超过 2MB!')
      }
      return isJPG && isLt2M
    }
  }
}
</script>

<style lang="scss" scoped>
.profile-container {
  padding: 20px;

  .profile-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
  }

  .avatar-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    margin-top: 20px;

    .avatar-uploader {
      width: 150px;
      height: 150px;
      border-radius: 50%;
      overflow: hidden;

      .avatar {
        width: 100%;
        height: 100%;
        object-fit: cover;
      }

      .avatar-uploader-icon {
        width: 150px;
        height: 150px;
        font-size: 32px;
        line-height: 150px;
      }
    }

    .avatar-tip {
      margin-top: 10px;
      color: #999;
    }
  }
}
</style>