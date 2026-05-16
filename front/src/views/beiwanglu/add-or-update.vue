<template>
  <el-dialog :title="title" :visible.sync="visible" width="600px" append-to-body>
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="事件名称" prop="shijianmingcheng">
        <el-input v-model="form.shijianmingcheng" placeholder="请输入事件名称"></el-input>
      </el-form-item>
      <el-form-item label="内容" prop="neirong">
        <el-input v-model="form.neirong" type="textarea" :rows="3" placeholder="请输入内容"></el-input>
      </el-form-item>
      <el-form-item label="提醒日期" prop="tixingriqi">
        <el-date-picker v-model="form.tixingriqi" type="date" placeholder="选择日期" value-format="yyyy-MM-dd"></el-date-picker>
      </el-form-item>
      <el-form-item label="提醒时间" prop="tixingshijian">
        <el-time-picker v-model="form.tixingshijian" placeholder="选择时间" value-format="HH:mm:ss"></el-time-picker>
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
import { beiwangluGet, beiwangluAdd, beiwangluUpdate } from '@/api/beiwanglu'

export default {
  name: 'BeiwangluAddOrUpdate',
  data() {
    return {
      visible: false, title: '',
      form: { id: null, shijianmingcheng: '', neirong: '', tixingriqi: '', tixingshijian: '', zhuangtai: '未完成', beizhu: '', yonghuId: null },
      rules: {
        shijianmingcheng: [{ required: true, message: '事件名称不能为空', trigger: 'blur' }],
        tixingriqi: [{ required: true, message: '提醒日期不能为空', trigger: 'change' }]
      }
    }
  },
  methods: {
    init(id) {
      const user = JSON.parse(sessionStorage.getItem('user') || '{}')
      if (id) {
        this.title = '修改备忘录'
        beiwangluGet(id).then(res => { this.form = res.data })
      } else {
        this.title = '添加备忘录'
        this.form = { yonghuId: user.id }
      }
      this.visible = true
    },
    cancel() { this.visible = false },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const promise = this.form.id ? beiwangluUpdate(this.form) : beiwangluAdd(this.form)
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
