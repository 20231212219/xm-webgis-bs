package com.example.test.common;

import com.example.test.entity.Point1;
import org.geotools.geometry.jts.JTS;
import org.geotools.geometry.jts.JTSFactoryFinder;
import org.geotools.referencing.CRS;
import org.locationtech.jts.geom.*;
import org.opengis.referencing.FactoryException;
import org.opengis.referencing.operation.MathTransform;
import org.opengis.referencing.operation.TransformException;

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


	public static Point projectTransform(Point point, String source, String target) throws FactoryException, TransformException {

		MathTransform mathTransform = CRS.findMathTransform(CRS.decode(source), CRS.decode(target));

		return (Point) JTS.transform(point, mathTransform);
	}

	public static Polygon projectTransform(Polygon polygon, String source, String target) throws FactoryException, TransformException {

		MathTransform mathTransform = CRS.findMathTransform(CRS.decode(source), CRS.decode(target));

		return (Polygon) JTS.transform(polygon, mathTransform);
	}

	public static LineString projectTransform(LineString lineString, String source, String target) throws FactoryException, TransformException {

		MathTransform mathTransform = CRS.findMathTransform(CRS.decode(source), CRS.decode(target));
		return (LineString) JTS.transform(lineString, mathTransform);
	}

}
