package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.Zhichuzhangdan;
import com.example.licai.service.ZhichuzhangdanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/zhichuzhangdan")
public class ZhichuzhangdanController {

    @Autowired
    private ZhichuzhangdanService zhichuzhangdanService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<Zhichuzhangdan> queryWrapper = new QueryWrapper<>();
        
        String zhangdanmingcheng = params.get("zhangdanmingcheng") != null ? params.get("zhangdanmingcheng").toString().trim() : "";
        String startDate = params.get("startDate") != null ? params.get("startDate").toString().trim() : "";
        String endDate = params.get("endDate") != null ? params.get("endDate").toString().trim() : "";
        String yonghuIdStr = params.get("yonghuId") != null ? params.get("yonghuId").toString().trim() : "";
        
        if (!zhangdanmingcheng.isEmpty()) {
            queryWrapper.like("zhangdanmingcheng", zhangdanmingcheng);
        }
        if (params.get("zhangdanleixing") != null && !"".equals(params.get("zhangdanleixing"))) {
            queryWrapper.eq("zhangdanleixing", params.get("zhangdanleixing"));
        }
        if (!startDate.isEmpty()) {
            queryWrapper.ge("dengjiriqi", startDate);
        }
        if (!endDate.isEmpty()) {
            queryWrapper.le("dengjiriqi", endDate);
        }
        if (!yonghuIdStr.isEmpty()) {
            queryWrapper.eq("yonghu_id", Long.parseLong(yonghuIdStr));
        }
        queryWrapper.orderByDesc("dengjiriqi");
        
        int pageNum = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int pageSize = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<Zhichuzhangdan> page = new Page<>(pageNum, pageSize);
        Page<Zhichuzhangdan> result = zhichuzhangdanService.page(page, queryWrapper);
        
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/statistics")
    public Map<String, Object> statistics(@RequestParam Map<String, Object> params) {
        QueryWrapper<Zhichuzhangdan> queryWrapper = new QueryWrapper<>();
        if (params.get("yonghuId") != null && !"".equals(params.get("yonghuId"))) {
            queryWrapper.eq("yonghu_id", params.get("yonghuId"));
        }
        if (params.get("startDate") != null && !"".equals(params.get("startDate"))) {
            queryWrapper.ge("dengjiriqi", params.get("startDate"));
        }
        if (params.get("endDate") != null && !"".equals(params.get("endDate"))) {
            queryWrapper.le("dengjiriqi", params.get("endDate"));
        }
        BigDecimal totalAmount = zhichuzhangdanService.list(queryWrapper)
                .stream()
                .map(Zhichuzhangdan::getJine)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("totalAmount", totalAmount);
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Zhichuzhangdan zhichuzhangdan = zhichuzhangdanService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", zhichuzhangdan);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Zhichuzhangdan zhichuzhangdan) {
        boolean success = zhichuzhangdanService.save(zhichuzhangdan);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Zhichuzhangdan zhichuzhangdan) {
        boolean success = zhichuzhangdanService.updateById(zhichuzhangdan);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = zhichuzhangdanService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
