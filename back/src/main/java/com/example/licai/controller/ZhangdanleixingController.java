package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.Zhangdanleixing;
import com.example.licai.service.ZhangdanleixingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/zhangdanleixing")
public class ZhangdanleixingController {

    @Autowired
    private ZhangdanleixingService zhangdanleixingService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<Zhangdanleixing> queryWrapper = new QueryWrapper<>();
        if (params.get("zhangdanleixing") != null && !"".equals(params.get("zhangdanleixing"))) {
            queryWrapper.eq("zhangdanleixing", params.get("zhangdanleixing"));
        }
        if (params.get("zhangdanleixingming") != null && !"".equals(params.get("zhangdanleixingming"))) {
            queryWrapper.like("zhangdanleixingming", params.get("zhangdanleixingming"));
        }
        queryWrapper.orderByDesc("id");
        Page<Zhangdanleixing> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                                 Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<Zhangdanleixing> result = zhangdanleixingService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/all")
    public Map<String, Object> all() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", zhangdanleixingService.list());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Zhangdanleixing zhangdanleixing = zhangdanleixingService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", zhangdanleixing);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Zhangdanleixing zhangdanleixing) {
        boolean success = zhangdanleixingService.save(zhangdanleixing);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Zhangdanleixing zhangdanleixing) {
        boolean success = zhangdanleixingService.updateById(zhangdanleixing);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = zhangdanleixingService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
