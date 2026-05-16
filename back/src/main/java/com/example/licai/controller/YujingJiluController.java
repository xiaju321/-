package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.YujingJilu;
import com.example.licai.service.YujingJiluService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yujing_jilu")
public class YujingJiluController {

    @Autowired
    private YujingJiluService yujingJiluService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<YujingJilu> queryWrapper = new QueryWrapper<>();
        if (params.get("yonghuId") != null && !"".equals(params.get("yonghuId"))) {
            queryWrapper.eq("yonghu_id", params.get("yonghuId"));
        }
        if (params.get("chuliZhuangtai") != null && !"".equals(params.get("chuliZhuangtai"))) {
            queryWrapper.eq("chuli_zhuangtai", params.get("chuliZhuangtai"));
        }
        if (params.get("yujingDengji") != null && !"".equals(params.get("yujingDengji"))) {
            queryWrapper.eq("yujing_dengji", params.get("yujingDengji"));
        }
        queryWrapper.orderByDesc("id");
        Page<YujingJilu> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                       Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<YujingJilu> result = yujingJiluService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        YujingJilu yujingJilu = yujingJiluService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", yujingJilu);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody YujingJilu yujingJilu) {
        boolean success = yujingJiluService.save(yujingJilu);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody YujingJilu yujingJilu) {
        boolean success = yujingJiluService.updateById(yujingJilu);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = yujingJiluService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
