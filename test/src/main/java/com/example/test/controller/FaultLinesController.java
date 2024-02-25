package com.example.test.controller;

import com.example.test.entity.FaultLines;
import com.example.test.service.FaultLinesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/line")
public class FaultLinesController {

	@Autowired
	private FaultLinesService faultLinesService;

	@GetMapping
	public List<FaultLines> index(){

		return faultLinesService.list();
	}
}
