package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.Licaijihua;
import com.example.licai.service.LicaijihuaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/licaijihua")
public class LicaijihuaController {

    @Autowired
    private LicaijihuaService licaijihuaService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<Licaijihua> queryWrapper = new QueryWrapper<>();
        if (params.get("xiangmumingcheng") != null && !"".equals(params.get("xiangmumingcheng"))) {
            queryWrapper.like("xiangmumingcheng", params.get("xiangmumingcheng"));
        }
        if (params.get("dengjiriqi") != null && !"".equals(params.get("dengjiriqi"))) {
            queryWrapper.like("kaishiriqi", params.get("dengjiriqi"));
        }
        if (params.get("yonghuId") != null && !"".equals(params.get("yonghuId"))) {
            queryWrapper.eq("yonghu_id", params.get("yonghuId"));
        }
        queryWrapper.orderByDesc("id");
        Page<Licaijihua> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                           Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<Licaijihua> result = licaijihuaService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Licaijihua licaijihua = licaijihuaService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", licaijihua);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Licaijihua licaijihua) {
        boolean success = licaijihuaService.save(licaijihua);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Licaijihua licaijihua) {
        boolean success = licaijihuaService.updateById(licaijihua);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = licaijihuaService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
