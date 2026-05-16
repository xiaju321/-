package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.Beiwanglu;
import com.example.licai.service.BeiwangluService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/beiwanglu")
public class BeiwangluController {

    @Autowired
    private BeiwangluService beiwangluService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<Beiwanglu> queryWrapper = new QueryWrapper<>();
        if (params.get("shijianmingcheng") != null && !"".equals(params.get("shijianmingcheng"))) {
            queryWrapper.like("shijianmingcheng", params.get("shijianmingcheng"));
        }
        if (params.get("tixingriqi") != null && !"".equals(params.get("tixingriqi"))) {
            queryWrapper.like("tixingriqi", params.get("tixingriqi"));
        }
        if (params.get("yonghuId") != null && !"".equals(params.get("yonghuId"))) {
            queryWrapper.eq("yonghu_id", params.get("yonghuId"));
        }
        queryWrapper.orderByDesc("id");
        Page<Beiwanglu> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                          Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<Beiwanglu> result = beiwangluService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Beiwanglu beiwanglu = beiwangluService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", beiwanglu);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Beiwanglu beiwanglu) {
        boolean success = beiwangluService.save(beiwanglu);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Beiwanglu beiwanglu) {
        boolean success = beiwangluService.updateById(beiwanglu);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = beiwangluService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
