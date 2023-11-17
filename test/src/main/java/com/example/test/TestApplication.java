package com.example.test;

import com.example.test.common.GeoJsonUtils;
import org.geotools.feature.FeatureCollection;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.FileNotFoundException;
import java.util.Map;

@SpringBootApplication
//@MapperScan("com.example.test.mapper")
public class TestApplication {

	public static void main(String[] args) throws FileNotFoundException {
		SpringApplication.run(TestApplication.class, args);

		FeatureCollection featureCollection = GeoJsonUtils.getFeatureCollection("China.json");
		Map<String, Object> properties = GeoJsonUtils.properties(88.26921038, 39.15424809, featureCollection);
		System.out.println(properties);
	}

}
