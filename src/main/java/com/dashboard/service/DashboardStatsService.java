package com.dashboard.service;

import com.dashboard.model.DashboardStats;
import com.dashboard.repository.DashboardStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DashboardStatsService {

    @Autowired
    private DashboardStatsRepository dashboardStatsRepository;

    public List<DashboardStats> getAllStats() {
        return dashboardStatsRepository.findAll();
    }

    public DashboardStats createStats(DashboardStats stats) {
        return dashboardStatsRepository.save(stats);
    }
}