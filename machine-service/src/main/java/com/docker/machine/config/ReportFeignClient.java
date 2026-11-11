package com.docker.machine.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "report-service", path = "/report/api/v1")
public interface ReportFeignClient {

@GetMapping("/getReportResponse/{id}")
String getReportById(@PathVariable Long id);

}
