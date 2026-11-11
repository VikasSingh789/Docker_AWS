package com.docker.machine.service;

import org.springframework.stereotype.Service;

import com.docker.machine.config.ReportFeignClient;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MachineService {

	private final ReportFeignClient reportFeignClient;

	public String getReport(Long id) {
		return reportFeignClient.getReportById(id);
	}

}
