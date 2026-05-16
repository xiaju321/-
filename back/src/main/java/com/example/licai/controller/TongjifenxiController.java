package com.example.licai.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.licai.entity.Shouruzhangdan;
import com.example.licai.entity.Tongjifenxi;
import com.example.licai.entity.Zhichuzhangdan;
import com.example.licai.service.ShouruzhangdanService;
import com.example.licai.service.TongjifenxiService;
import com.example.licai.service.ZhichuzhangdanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tongjifenxi")
public class TongjifenxiController {

    @Autowired
    private TongjifenxiService tongjifenxiService;
    
    @Autowired
    private ShouruzhangdanService shouruzhangdanService;
    
    @Autowired
    private ZhichuzhangdanService zhichuzhangdanService;

    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        Long yonghuId = null;
        if (params.get("yonghuId") != null && !"".equals(params.get("yonghuId"))) {
            yonghuId = Long.parseLong(params.get("yonghuId").toString());
        }
        
        QueryWrapper<Shouruzhangdan> shouruQuery = new QueryWrapper<>();
        QueryWrapper<Zhichuzhangdan> zhichuQuery = new QueryWrapper<>();
        if (yonghuId != null) {
            shouruQuery.eq("yonghu_id", yonghuId);
            zhichuQuery.eq("yonghu_id", yonghuId);
        }
        
        List<Shouruzhangdan> shouruList = shouruzhangdanService.list(shouruQuery);
        List<Zhichuzhangdan> zhichuList = zhichuzhangdanService.list(zhichuQuery);
        
        Map<String, Tongjifenxi> monthlyStats = new HashMap<>();
        
        for (Shouruzhangdan item : shouruList) {
            String month = extractMonth(item.getDengjiriqi());
            if (!monthlyStats.containsKey(month)) {
                Tongjifenxi stat = new Tongjifenxi();
                stat.setNianyuefen(month);
                stat.setShourue(BigDecimal.ZERO);
                stat.setZhichue(BigDecimal.ZERO);
                stat.setJieyu(BigDecimal.ZERO);
                stat.setBeizhu(month + "月财务统计");
                monthlyStats.put(month, stat);
            }
            BigDecimal amount = item.getJine() != null ? item.getJine() : BigDecimal.ZERO;
            monthlyStats.get(month).setShourue(monthlyStats.get(month).getShourue().add(amount));
        }
        
        for (Zhichuzhangdan item : zhichuList) {
            String month = extractMonth(item.getDengjiriqi());
            if (!monthlyStats.containsKey(month)) {
                Tongjifenxi stat = new Tongjifenxi();
                stat.setNianyuefen(month);
                stat.setShourue(BigDecimal.ZERO);
                stat.setZhichue(BigDecimal.ZERO);
                stat.setJieyu(BigDecimal.ZERO);
                stat.setBeizhu(month + "月财务统计");
                monthlyStats.put(month, stat);
            }
            BigDecimal amount = item.getJine() != null ? item.getJine().abs() : BigDecimal.ZERO;
            monthlyStats.get(month).setZhichue(monthlyStats.get(month).getZhichue().add(amount));
        }
        
        List<Tongjifenxi> allRecords = new ArrayList<>(monthlyStats.values());
        allRecords.sort((a, b) -> a.getNianyuefen().compareTo(b.getNianyuefen()));
        
        BigDecimal cumulativeBalance = BigDecimal.ZERO;
        for (Tongjifenxi record : allRecords) {
            cumulativeBalance = cumulativeBalance.add(record.getShourue()).subtract(record.getZhichue());
            record.setJieyu(cumulativeBalance);
        }
        
        String nianyuefen = params.get("nianyuefen") != null ? params.get("nianyuefen").toString() : "";
        if (!nianyuefen.isEmpty()) {
            allRecords = allRecords.stream()
                .filter(r -> r.getNianyuefen().contains(nianyuefen))
                .collect(java.util.stream.Collectors.toList());
        }
        
        allRecords.sort((a, b) -> b.getNianyuefen().compareTo(a.getNianyuefen()));
        
        int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
        int limit = Integer.parseInt(params.getOrDefault("limit", "10").toString());
        int start = (page - 1) * limit;
        int end = Math.min(start + limit, allRecords.size());
        
        List<Tongjifenxi> pageData = start < allRecords.size() ? allRecords.subList(start, end) : new ArrayList<>();
        
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("count", allRecords.size());
        response.put("data", pageData);
        return response;
    }
    
    private String extractMonth(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return "";
        }
        if (dateStr.length() == 7) {
            return dateStr;
        }
        return dateStr.substring(0, 7);
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Tongjifenxi tongjifenxi = tongjifenxiService.getById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 0);
        response.put("msg", "查询成功");
        response.put("data", tongjifenxi);
        return response;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Tongjifenxi tongjifenxi) {
        boolean success = tongjifenxiService.save(tongjifenxi);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "添加成功" : "添加失败");
        return response;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Tongjifenxi tongjifenxi) {
        boolean success = tongjifenxiService.updateById(tongjifenxi);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "修改成功" : "修改失败");
        return response;
    }

    @DeleteMapping("/delete")
    public Map<String, Object> delete(@RequestParam Long id) {
        boolean success = tongjifenxiService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("code", success ? 0 : 1);
        response.put("msg", success ? "删除成功" : "删除失败");
        return response;
    }
}
