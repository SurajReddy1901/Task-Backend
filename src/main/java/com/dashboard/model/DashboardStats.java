package com.dashboard.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class DashboardStats {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer invoicesReceived;
    private Integer total_invoicesReceived;
    private Double payableAmount;
    private Double total_payableAmount;
    private Integer overdueCount;
    private Integer total_overdueCount;
    private Double paidAmount;
    private Double total_paidAmount;
    private Integer rejectedCount;
    private Integer total_rejectedCount;
    private Integer disputeCount;
    private Integer total_disputeCount;
    private Integer department;
    private Integer total_department;
    private Integer vendorCount;
    private Integer total_vendorCount;
}