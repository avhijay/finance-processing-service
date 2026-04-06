package com.zorvyn.finance.processing.controller;


import com.zorvyn.finance.processing.dto.DashboardResponse;
import com.zorvyn.finance.processing.service.DashboardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashBoardController {
    private static  final Logger log = LoggerFactory.getLogger(DashBoardController.class);

    private final DashboardService dashBoardService;
    public DashBoardController(DashboardService dashBoardService){
        this.dashBoardService=dashBoardService;
    }


    @GetMapping
    public ResponseEntity<DashboardResponse>getTransactionsResult(){
        log.info("Dashboard summary request : received ");
        DashboardResponse response = dashBoardService.getDashboardSummary();
        return ResponseEntity.ok(response);
    }



}
