package com.example.test.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.test.common.Utils;
import com.example.test.entity.Point1;
import com.example.test.entity.vo.G;
import com.example.test.entity.vo.S;
import com.example.test.mapper.Point1Mapper;
import com.example.test.service.Point1Service;
import org.geotools.geometry.jts.JTSFactoryFinder;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Polygon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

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
	public List<Map<Integer, Object>> getAll() {
		int startYear = 2009;
		int endYear = 2023;


		return this.getDataList(startYear, endYear);
	}
//
//	@GetMapping("/year")
//	public Map<Integer, Object> getByYear(@RequestParam int start, @RequestParam int end){
//		return this.getDataList(start, end);
//	}


	public List<Map<Integer, Object>> getDataList(int startYear, int endYear) {
		List<Point1> point1s;
		point1s = point1Mapper.getList();

		Map<Integer, Object> map = new HashMap<>();
		List<Map<Integer, Object>> mapList = new ArrayList<>();

		for (; startYear <= endYear; startYear++) {
			Map<Integer, Object> m = new HashMap<>();

			List<Point1> byYear = Utils.byYear(startYear, point1s);

			for (startMonth = 1; startMonth <= endMonth; startMonth++) {
				List<Point1> byMonth = Utils.byMonth(startMonth, byYear);

				m.put(startMonth, byMonth);
			}
//			map.put(startYear,m);
			Map<Integer, Object> a = new HashMap<>();
			a.put(startYear, m);
			mapList.add(a);

		}


		return mapList;
	}

	@GetMapping("/xy")
	public List<Point1> getOne() {
		return point1Mapper.getList();
	}


	@GetMapping("/rank")
	public Object getByRank() {

		List<Point1> list = point1Service.list();


		return null;
	}

	@GetMapping("/lastOne")
	public Point1 getLastOne() {
//		LambdaQueryWrapper<Point1> queryWrapper = new LambdaQueryWrapper<>();
//		queryWrapper.orderByDesc(Point1::getId);
//		queryWrapper.last("limit 1");


		Point1 one = point1Mapper.getLastOne();

		return one;
	}


	@GetMapping("/getByCity")
	public List<Map<String, Object>> getByCity() {

		List<Map<String, Object>> byCity = point1Mapper.getByCity();

		return byCity;
	}

	@PostMapping("/getByCityName")
	public List<Point1> byCityNameQuery(@RequestBody S s) {

//		LambdaQueryWrapper<Point1> queryWrapper = new LambdaQueryWrapper<>();
//		queryWrapper.like(Point1::getLocation, s.getK());
//
//		List<Point1> list = point1Service.list(queryWrapper);

		return point1Mapper.getByKeyWords("%" + s.getK() + "%");
	}


	@GetMapping("/getByTimeBucket")
	public List<Point1> byTimeBucket(@RequestParam String start, @RequestParam String end) {
		return point1Mapper.getByTimeBucket(start, end);
	}


	@PostMapping("/getByGeometry")
	public List<Point1> byGeometry(@RequestBody G g){

		System.out.println(g.toString());
		System.out.println(g.getS());
//
//		StringBuilder s = new StringBuilder();
//		s.append("SRID=").append(g.getEpsg()).append(";").append(g.getType()).append("((");
//		long count = Arrays.stream(g.getCoordinates()).count();
//		for (int i = 0; i < count; i++) {
//			double[] item  = g.getCoordinates()[i];
//
//			if (i != 0) s.append(",");
//
//			s.append(item[0]).append(" ").append(item[1]);
//		}
//
//		s.append("))");
//		System.out.println(s);

		return point1Mapper.getByGeometry(g.getS());
	}
}
