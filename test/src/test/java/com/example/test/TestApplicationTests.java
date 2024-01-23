package com.example.test;

import org.geotools.data.DataStore;
import org.geotools.data.FeatureWriter;
import org.geotools.data.Transaction;
import org.geotools.data.postgis.WKBReader;
import org.geotools.feature.FeatureCollection;
import org.geotools.feature.FeatureIterator;
import org.geotools.feature.simple.SimpleFeatureTypeBuilder;
import org.geotools.geojson.feature.FeatureJSON;
import org.geotools.geojson.geom.GeometryJSON;
import org.geotools.geometry.jts.JTS;
import org.geotools.geometry.jts.JTSFactoryFinder;
import org.geotools.referencing.CRS;
import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKBWriter;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;
import org.opengis.geometry.DirectPosition;
import org.opengis.referencing.FactoryException;
import org.opengis.referencing.operation.MathTransform;
import org.opengis.referencing.operation.TransformException;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

@SpringBootTest
class TestApplicationTests {

	@Test
	void contextLoads() throws ParseException, IOException {

//		WKBReader reader = new WKBReader( );
//		Geometry geometry = reader.read(WKBReader.hexToBytes("0101000020E61000002C39382229FD5D4085716007088C3E40"));
//// 设置保留6位小数，否则GeometryJSON默认保留4位小数
//		GeometryJSON geometryJson = new GeometryJSON(7);
//		String s = geometryJson.toString(geometry);
//		System.out.println(s);
//
////{"type":"Point","coordinates":[119.9556356,30.5469975]}
////EWKB->转geojson丢失信息
//		Geometry read = geometryJson.read("{\"type\":\"Point\",\"coordinates\":[119.9556356,30.5469975]}");
//		System.out.println(read.toString());
//		WKBWriter wkbWriter = new WKBWriter();
//		byte[] write = wkbWriter.write(geometry);
//		String s1 = WKBWriter.toHex(write);
//		System.out.println(s1);


		//坐标转
		String source = "EPSG:4326";
		String target = "EPSG:4326";

		Coordinate coordinate = new Coordinate(30,100);

		GeometryFactory geometryFactory = JTSFactoryFinder.getGeometryFactory();



		try {
			MathTransform mathTransform = CRS.findMathTransform(CRS.decode(source), CRS.decode(target));

			Point point = geometryFactory.createPoint(coordinate);

			try {
				Point transform1 = (Point) JTS.transform(point, mathTransform);
				System.out.println(transform1.toString());
			} catch (TransformException e) {
				e.printStackTrace();
			}
		} catch (FactoryException e) {
			e.printStackTrace();
		}


	}



}
