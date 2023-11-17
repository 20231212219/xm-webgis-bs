package com.example.test.controller;

import com.example.test.common.Utils;
import com.example.test.entity.Point1;
import com.example.test.mapper.Point1Mapper;
import com.example.test.service.Point1Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/point")
public class Point1Controller {


	@Autowired
	private Point1Mapper point1Mapper;

	private final Point1Service point1Service;

	public Point1Controller(Point1Service point1Service) {
		this.point1Service = point1Service;
	}
	int startMonth = 1;
	int endMonth = 12;
	@GetMapping
	public Map<Integer, Object> getAll(){
		int startYear = 2009;
		int endYear = 2023;


		return this.getDataList(startYear, endYear);
	}

	@GetMapping("/year")
	public Map<Integer, Object> getByYear(@RequestParam int start, @RequestParam int end){
		return this.getDataList(start, end);
	}


	public Map<Integer, Object> getDataList(int startYear, int endYear){
		List<Point1> point1s;
		point1s = point1Mapper.getList();

		Map<Integer,Object> map = new HashMap<>();

		for (;startYear <= endYear; startYear ++){
			Map<Integer,Object> m = new HashMap<>();

			List<Point1> byYear = Utils.byYear(startYear, point1s);

			for (startMonth = 1; startMonth <= endMonth; startMonth++) {
				List<Point1> byMonth = Utils.byMonth(startMonth, byYear);

				m.put(startMonth, byMonth);
			}
			map.put(startYear,m);
		}

		return map;
	}

	@GetMapping("/xy")
	public List<Point1> getOne(){
		return point1Mapper.getList();
	}


	@GetMapping("/rank")
	public Object getByRank(){

		List<Point1> list = point1Service.list();




		return null;
	}
}
