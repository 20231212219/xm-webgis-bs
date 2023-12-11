package com.example.test.common;

import com.example.test.entity.Point1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Utils {

	// 按年分类

	public static List<Point1> byYear(int year, List<Point1> point1List) {
//		return point1List.stream().filter(point1 -> point1.getTime().getYear() == year).collect(Collectors.toList());
		return point1List.stream().filter(point1 -> {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			LocalDateTime dateTime = LocalDateTime.parse(point1.getTime(), formatter);
			return dateTime.getYear() == year;
		}).collect(Collectors.toList());
	}

	public static List<Point1> byMonth(int month, List<Point1> point1List) {
//		return point1List.stream().filter(point1 -> point1.getTime().getMonth().getValue() == month).collect(Collectors.toList());
		return point1List.stream().filter(point1 -> {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			LocalDateTime dateTime = LocalDateTime.parse(point1.getTime(), formatter);
			return dateTime.getMonth().getValue() == month;
		}).collect(Collectors.toList());
	}
}
