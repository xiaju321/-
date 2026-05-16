<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
#app {
  font-family: 'Microsoft YaHei', Arial, sans-serif;
  height: 100vh;
}

/* 操作按钮容器 */
.action-buttons {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}

/* 编辑按钮样式 - 参考淘宝风格 */
.action-buttons .edit-btn {
  background: linear-gradient(135deg, #ff6a00 0%, #ff8c00 100%);
  border: none;
  border-radius: 4px;
  color: #fff;
  padding: 4px 12px;
  font-size: 12px;
  transition: all 0.3s ease;
  box-shadow: 0 2px 8px rgba(255, 106, 0, 0.3);
}

.action-buttons .edit-btn:hover {
  background: linear-gradient(135deg, #ff8c00 0%, #ffa500 100%);
  box-shadow: 0 4px 12px rgba(255, 106, 0, 0.4);
  transform: translateY(-1px);
}

.action-buttons .edit-btn:active {
  transform: translateY(0);
  box-shadow: 0 1px 4px rgba(255, 106, 0, 0.3);
}

/* 删除按钮样式 - 参考淘宝风格 */
.action-buttons .delete-btn {
  background: linear-gradient(135deg, #f53f3f 0%, #f77070 100%);
  border: none;
  border-radius: 4px;
  color: #fff;
  padding: 4px 12px;
  font-size: 12px;
  transition: all 0.3s ease;
  box-shadow: 0 2px 8px rgba(245, 63, 63, 0.3);
}

.action-buttons .delete-btn:hover {
  background: linear-gradient(135deg, #f77070 0%, #f99999 100%);
  box-shadow: 0 4px 12px rgba(245, 63, 63, 0.4);
  transform: translateY(-1px);
}

.action-buttons .delete-btn:active {
  transform: translateY(0);
  box-shadow: 0 1px 4px rgba(245, 63, 63, 0.3);
}

/* 按钮图标间距 */
.action-buttons .el-button .el-icon {
  margin-right: 4px;
}
</style>
