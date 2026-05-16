package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.Yonghu;
import com.example.licai.service.YonghuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yonghu")
public class YonghuController {

    @Autowired
    private YonghuService yonghuService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        QueryWrapper<Yonghu> queryWrapper = new QueryWrapper<>();
        if (params.get("zhanghao") != null && !"".equals(params.get("zhanghao"))) {
            queryWrapper.like("zhanghao", params.get("zhanghao"));
        }
        if (params.get("xingming") != null && !"".equals(params.get("xingming"))) {
            queryWrapper.like("xingming", params.get("xingming"));
        }
        if (params.get("shouji") != null && !"".equals(params.get("shouji"))) {
            queryWrapper.like("shouji", params.get("shouji"));
        }
        queryWrapper.orderByDesc("id");
        Page<Yonghu> page = new Page<>(Integer.parseInt(params.getOrDefault("page", "1").toString()),
                                       Integer.parseInt(params.getOrDefault("limit", "10").toString()));
        Page<Yonghu> result = yonghuService.page(page, queryWrapper);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", result.getTotal());
        response.put("data", result.getRecords());
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Yonghu yonghu = yonghuService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", yonghu);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Yonghu yonghu) {
        boolean success = yonghuService.save(yonghu);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Yonghu yonghu) {
        boolean success = yonghuService.updateById(yonghu);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = yonghuService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Yonghu yonghu) {
        QueryWrapper<Yonghu> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("zhanghao", yonghu.getZhanghao());
        queryWrapper.eq("mima", yonghu.getMima());
        Yonghu result = yonghuService.getOne(queryWrapper);
        Map<String, Object> response = new HashMap<>();
        if (result != null) {
            response.put("code", 0);
            response.put("msg", "登录成功");
            response.put("data", result);
        } else {
            response.put("code", 1);
            response.put("msg", "账号或密码错误");
        }
        return response;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Yonghu yonghu) {
        QueryWrapper<Yonghu> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("zhanghao", yonghu.getZhanghao());
        Yonghu exist = yonghuService.getOne(queryWrapper);
        Map<String, Object> response = new HashMap<>();
        if (exist != null) {
            response.put("code", 1);
            response.put("msg", "账号已存在");
        } else {
            yonghu.setZhiwei("用户");
            boolean success = yonghuService.save(yonghu);
            response.put("code", success ? 0 : 1);
            response.put("msg", success ? "注册成功" : "注册失败");
        }
        return response;
    }
}
