package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.response.DashboardResponse;
import com.gustavo.tccjava.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping
    public DashboardResponse dashboard(
            Authentication authentication,
            Pageable pageable
    ) {

        return service.dashboard(authentication, pageable);
    }
}