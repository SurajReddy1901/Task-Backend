package com.dashboard.repository;

import com.dashboard.model.DashboardStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DashboardStatsRepository extends JpaRepository<DashboardStats, Long> {
}