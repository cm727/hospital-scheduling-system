<template>
  <div class="evaluate-container">
    <el-card shadow="never" class="search-card">
      <el-form :inline="true" :model="queryParams" class="demo-form-inline">
        <el-form-item label="评价人">
          <el-input v-model="queryParams.username" placeholder="请输入评价人" clearable size="small" />
        </el-form-item>
        <el-form-item label="医生姓名">
          <el-input v-model="queryParams.doctorName" placeholder="请输入医生姓名" clearable size="small" />
        </el-form-item>
        <el-form-item label="评价时间">
          <el-date-picker
            v-model="queryParams.createTime"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            size="small"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="small" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="small" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never" class="data-card">
      <template #header>
        <div class="card-header">
          <span>评价管理</span>
        </div>
      </template>
      <el-table v-loading="loading" :data="evaluateList" style="width: 100%">
        <el-table-column prop="id" label="评价ID" width="80" />
        <el-table-column prop="username" label="评价人" width="120" />
        <el-table-column prop="doctorName" label="医生姓名" width="120" />
        <el-table-column prop="score" label="评分" width="80">
          <template slot-scope="scope">
            <div class="score">
              <el-rate v-model="scope.row.score" disabled show-score />
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="content" label="评价内容" />
        <el-table-column prop="createTime" label="评价时间" width="180" />
        <el-table-column prop="status" label="状态" width="80">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
              {{ scope.row.status === '0' ? '正常' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-view"
              @click="handleView(scope.row)"
              v-hasPermi="['evaluate:info']"
            >查看</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row.id)"
              v-hasPermi="['evaluate:remove']"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination-container">
        <el-pagination
          :current-page="queryParams.pageNum"
          :page-size="queryParams.pageSize"
          :total="total"
          :page-sizes="[10, 20, 30, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script>
import { listEvaluate, getEvaluate, delEvaluate } from "@/api/system/evaluate";

export default {
  name: "Evaluate",
  data() {
    return {
      loading: false,
      evaluateList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        username: null,
        doctorName: null,
        createTime: null
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      listEvaluate(this.queryParams).then((response) => {
        this.evaluateList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        username: null,
        doctorName: null,
        createTime: null
      };
      this.getList();
    },
    handleSizeChange(val) {
      this.queryParams.pageSize = val;
      this.getList();
    },
    handleCurrentChange(val) {
      this.queryParams.pageNum = val;
      this.getList();
    },
    handleView(row) {
      this.$modal.show({
        title: "评价详情",
        content: row.content,
        footer: [
          {
            text: "关闭",
            type: "primary",
            click: () => {
              this.$modal.hide();
            }
          }
        ]
      });
    },
    handleDelete(id) {
      this.$confirm("确定要删除这条评价吗？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        delEvaluate(id).then((response) => {
          if (response.code === 200) {
            this.$message.success("删除成功");
            this.getList();
          } else {
            this.$message.error(response.msg);
          }
        });
      });
    }
  }
};
</script>

<style lang="scss" scoped>
.evaluate-container {
  padding: 20px;

  .search-card {
    margin-bottom: 20px;
  }

  .data-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .score {
      display: flex;
      align-items: center;
    }

    .pagination-container {
      margin-top: 20px;
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>
