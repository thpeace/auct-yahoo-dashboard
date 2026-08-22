package com.thpeace.auctdashboard.controller;

import com.thpeace.auctdashboard.model.DashboardSummary;
import com.thpeace.auctdashboard.service.DashboardService;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@Validated
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public DashboardSummary getDashboard(@RequestParam(defaultValue = "") @Size(max = 80) String keyword) {
        return dashboardService.buildSummary(keyword);
    }
}
