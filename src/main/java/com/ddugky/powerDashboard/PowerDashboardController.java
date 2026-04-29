package com.ddugky.powerDashboard;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ddugkyapp/pbApi")
public class PowerDashboardController {

	@Autowired
    private PowerDashboardService powerDashboardService;

    @GetMapping("/power-dashboard")
    public List<PowerDashboardDTO> getDashboardData() {
        return powerDashboardService.getDashboardData();
    }
}
