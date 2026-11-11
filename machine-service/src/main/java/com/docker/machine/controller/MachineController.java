package com.docker.machine.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docker.machine.service.MachineService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/machine/api/v1")
@RequiredArgsConstructor
public class MachineController {

	private final MachineService machineService;

	@GetMapping("/getMachineResponse/{id}")
	public String getResponse(@PathVariable int id) {
		return "Machine Response";
	}

	@GetMapping("/reports/{id}")
	public String getReport(@PathVariable Long id) {
		return machineService.getReport(id);
	}

}