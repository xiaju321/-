package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.YonghuFengxian;
import com.example.licai.service.YonghuFengxianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yonghu_fengxian")
public class YonghuFengxianController {

    @Autowired
    private YonghuFengxianService yonghuFengxianService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<YonghuFengxian> queryWrapper = new QueryWrapper<>();
        if (params.get("yonghuId") != null && !"".equals(params.get("yonghuId"))) {
            queryWrapper.eq("yonghu_id", params.get("yonghuId"));
        }
        if (params.get("fengxianDengji") != null && !"".equals(params.get("fengxianDengji"))) {
            queryWrapper.eq("fengxian_dengji", params.get("fengxianDengji"));
        }
        queryWrapper.orderByDesc("id");
        Page<YonghuFengxian> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                       Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<YonghuFengxian> result = yonghuFengxianService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        YonghuFengxian yonghuFengxian = yonghuFengxianService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", yonghuFengxian);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody YonghuFengxian yonghuFengxian) {
        boolean success = yonghuFengxianService.save(yonghuFengxian);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody YonghuFengxian yonghuFengxian) {
        boolean success = yonghuFengxianService.updateById(yonghuFengxian);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = yonghuFengxianService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
