package com.example.test.controller;

import com.example.test.entity.GPoint;
import com.example.test.service.GPointServece;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/gp")
public class GPointController {

	@Autowired
	private GPointServece gPointServece;

	@GetMapping
	public List<GPoint> index(){
		List<GPoint> list = gPointServece.list();

		return list;
	}
}
