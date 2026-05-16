package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.ShishiJiankong;
import com.example.licai.service.ShishiJiankongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/shishi_jiankong")
public class ShishiJiankongController {

    @Autowired
    private ShishiJiankongService shishiJiankongService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<ShishiJiankong> queryWrapper = new QueryWrapper<>();
        if (params.get("zhibiaoLeixing") != null && !"".equals(params.get("zhibiaoLeixing"))) {
            queryWrapper.eq("zhibiao_leixing", params.get("zhibiaoLeixing"));
        }
        queryWrapper.orderByDesc("id");
        Page<ShishiJiankong> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                       Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<ShishiJiankong> result = shishiJiankongService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        ShishiJiankong shishiJiankong = shishiJiankongService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", shishiJiankong);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody ShishiJiankong shishiJiankong) {
        boolean success = shishiJiankongService.save(shishiJiankong);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody ShishiJiankong shishiJiankong) {
        boolean success = shishiJiankongService.updateById(shishiJiankong);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = shishiJiankongService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
