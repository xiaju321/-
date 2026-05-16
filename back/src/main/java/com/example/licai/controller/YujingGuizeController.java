package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.YujingGuize;
import com.example.licai.service.YujingGuizeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yujing_guize")
public class YujingGuizeController {

    @Autowired
    private YujingGuizeService yujingGuizeService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<YujingGuize> queryWrapper = new QueryWrapper<>();
        if (params.get("guizeMingcheng") != null && !"".equals(params.get("guizeMingcheng"))) {
            queryWrapper.like("guize_mingcheng", params.get("guizeMingcheng"));
        }
        if (params.get("guizeLeixing") != null && !"".equals(params.get("guizeLeixing"))) {
            queryWrapper.eq("guize_leixing", params.get("guizeLeixing"));
        }
        queryWrapper.orderByDesc("id");
        Page<YujingGuize> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                       Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<YujingGuize> result = yujingGuizeService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        YujingGuize yujingGuize = yujingGuizeService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", yujingGuize);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody YujingGuize yujingGuize) {
        boolean success = yujingGuizeService.save(yujingGuize);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody YujingGuize yujingGuize) {
        boolean success = yujingGuizeService.updateById(yujingGuize);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = yujingGuizeService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
