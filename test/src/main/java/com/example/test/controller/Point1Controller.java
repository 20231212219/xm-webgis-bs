package com.example.test.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.test.common.ExcelExport;
import com.example.test.common.ExcelUtil;
import com.example.test.common.Utils;
import com.example.test.entity.Point1;
import com.example.test.entity.vo.E;
import com.example.test.entity.vo.G;
import com.example.test.entity.vo.S;
import com.example.test.mapper.Point1Mapper;
import com.example.test.service.Point1Service;
import org.geotools.geometry.jts.JTSFactoryFinder;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Polygon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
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
	public List<Point1> byGeometry(@RequestBody G g) {
		return point1Mapper.getByGeometry(g.getS());
	}


	@PostMapping("/excelExport")
	public void ExcelExport(HttpServletResponse response, @RequestBody E e) throws IOException {
//		String[] arr = new String[]{"ID", "类型", "X", "Y", "发生地", "发生时间", "震级", "深度", "d_id", "city"};
//		System.out.println(e);
//		ExcelExport.export(response, e.getPoints(), arr, e.getTitle());

//		response.setContentType("application/vbn.ms-excel");
//		response.setHeader("Content-Disposition","attachment; filename="+ e.getTitle() +".xls");
		String f = "points.xlsx";
		String fileName = new String(f.getBytes(), StandardCharsets.ISO_8859_1);
		response.setContentType("application/vnd.ms-excel");
		response.setCharacterEncoding("utf8");
		response.setHeader("Content-disposition", "attachment;filename=" + fileName );
		EasyExcel.write(response.getOutputStream())
				.head(Point1.class)
				.excelType(ExcelTypeEnum.XLSX)
				.sheet("sheet1")
				.doWrite(e.getPoints());
	}
}
