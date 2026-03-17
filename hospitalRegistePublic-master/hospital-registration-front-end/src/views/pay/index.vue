<template>
  <div class="pay-container">
    <el-card shadow="never" class="search-card">
      <el-form :inline="true" :model="queryParams" class="demo-form-inline">
        <el-form-item label="用户姓名">
          <el-input v-model="queryParams.username" placeholder="请输入用户姓名" clearable size="small" />
        </el-form-item>
        <el-form-item label="充值金额">
          <el-input-number v-model="queryParams.amount" :min="0" :max="10000" size="small" />
        </el-form-item>
        <el-form-item label="充值时间">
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
          <span>充值管理</span>
        </div>
      </template>
      <el-table v-loading="loading" :data="payList" style="width: 100%">
        <el-table-column prop="id" label="充值ID" width="80" />
        <el-table-column prop="username" label="用户姓名" width="120" />
        <el-table-column prop="amount" label="充值金额" width="120">
          <template slot-scope="scope">
            <span style="color: #409EFF;">{{ scope.row.amount }} 元</span>
          </template>
        </el-table-column>
        <el-table-column prop="payType" label="充值方式" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.payType === '0' ? 'primary' : 'success'">
              {{ scope.row.payType === '0' ? '微信支付' : '支付宝' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="orderNo" label="订单号" width="200" />
        <el-table-column prop="status" label="状态" width="80">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
              {{ scope.row.status === '0' ? '成功' : '失败' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="充值时间" width="180" />
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-view"
              @click="handleView(scope.row)"
              v-hasPermi="['pay:info']"
            >查看</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row.id)"
              v-hasPermi="['pay:remove']"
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
import { listPay, getPay, delPay } from "@/api/system/pay";

export default {
  name: "Pay",
  data() {
    return {
      loading: false,
      payList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        username: null,
        amount: null,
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
      listPay(this.queryParams).then((response) => {
        this.payList = response.rows;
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
        amount: null,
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
        title: "充值详情",
        content: {
          "订单号": row.orderNo,
          "用户姓名": row.username,
          "充值金额": row.amount + " 元",
          "充值方式": row.payType === '0' ? '微信支付' : '支付宝',
          "充值时间": row.createTime,
          "状态": row.status === '0' ? '成功' : '失败'
        },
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
      this.$confirm("确定要删除这条充值记录吗？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        delPay(id).then((response) => {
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
.pay-container {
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

    .pagination-container {
      margin-top: 20px;
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>
