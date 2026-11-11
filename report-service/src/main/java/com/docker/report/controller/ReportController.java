package com.docker.report.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report/api/v1")
public class ReportController {

	@GetMapping("/getReportResponse/{id}")
	public String getResponse(@PathVariable int id) {
		return "Report Response";
	}

}
