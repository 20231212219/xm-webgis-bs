package com.example.test.controller;

import com.example.test.entity.Point1;
import com.example.test.service.Point1Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/point")
public class Point1Controller {


	private final Point1Service point1Service;

	public Point1Controller(Point1Service point1Service) {
		this.point1Service = point1Service;
	}

	@GetMapping
	public List<Point1> get(){

		List<Point1> point1s;
		point1s = point1Service.list();

		return point1s;

	}
}
