package com.dashboard.controller;

import com.dashboard.model.DashboardStats;
import com.dashboard.service.DashboardStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardStatsController {

    @Autowired
    private DashboardStatsService dashboardStatsService;

    @GetMapping("/dashboard-stats")
    public ResponseEntity<List<DashboardStats>> getAllStats() {
        return ResponseEntity.ok(dashboardStatsService.getAllStats());
    }

    @PostMapping("/dashboard-stats")
    public ResponseEntity<DashboardStats> createStats(@RequestBody DashboardStats stats) {
        return ResponseEntity.ok(dashboardStatsService.createStats(stats));
    }
}