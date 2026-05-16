<template>
  <el-dialog :title="title" :visible.sync="visible" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="项目名称" prop="xiangmumingcheng">
        <el-input v-model="form.xiangmumingcheng" placeholder="请输入项目名称"></el-input>
      </el-form-item>
      <el-form-item label="计划金额" prop="jine">
        <el-input-number v-model="form.jine" :precision="2" :step="0.1" placeholder="请输入计划金额"></el-input-number>
      </el-form-item>
      <el-form-item label="计划类型" prop="leixing">
        <el-input v-model="form.leixing" placeholder="请输入计划类型"></el-input>
      </el-form-item>
      <el-form-item label="当前进度" prop="dangqianjindu">
        <el-input v-model="form.dangqianjindu" placeholder="请输入当前进度"></el-input>
      </el-form-item>
      <el-form-item label="开始日期" prop="kaishiriqi">
        <el-date-picker v-model="form.kaishiriqi" type="date" placeholder="选择日期" value-format="yyyy-MM-dd"></el-date-picker>
      </el-form-item>
      <el-form-item label="结束日期" prop="jiesuriqi">
        <el-date-picker v-model="form.jiesuriqi" type="date" placeholder="选择日期" value-format="yyyy-MM-dd"></el-date-picker>
      </el-form-item>
      <el-form-item label="状态" prop="zhuangtai">
        <el-radio-group v-model="form.zhuangtai">
          <el-radio label="已完成"></el-radio>
          <el-radio label="未完成"></el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="备注" prop="beizhu">
        <el-input v-model="form.beizhu" type="textarea" placeholder="请输入备注"></el-input>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button @click="cancel">取 消</el-button>
      <el-button type="primary" @click="submitForm">确 定</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { licaijihuaGet, licaijihuaAdd, licaijihuaUpdate } from '@/api/licaijihua'

export default {
  name: 'LicaijihuaAddOrUpdate',
  data() {
    return {
      visible: false, title: '',
      form: { id: null, xiangmumingcheng: '', jine: 0, leixing: '', dangqianjindu: '', kaishiriqi: '', jiesuriqi: '', zhuangtai: '未完成', beizhu: '', yonghuId: null },
      rules: {
        xiangmumingcheng: [{ required: true, message: '项目名称不能为空', trigger: 'blur' }],
        jine: [{ required: true, message: '计划金额不能为空', trigger: 'blur' }]
      }
    }
  },
  methods: {
    init(id) {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      if (id) {
        this.title = '修改理财计划'
        licaijihuaGet(id).then(res => { this.form = res.data })
      } else {
        this.title = '添加理财计划'
        this.form = { yonghuId: user.id }
      }
      this.visible = true
    },
    cancel() { this.visible = false },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const promise = this.form.id ? licaijihuaUpdate(this.form) : licaijihuaAdd(this.form)
          promise.then(res => {
            if (res.code === 0) { this.$message.success('操作成功'); this.visible = false; this.$emit('refresh') }
            else { this.$message.error(res.msg) }
          })
        }
      })
    }
  }
}
</script>
