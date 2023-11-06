package com.example.test.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.example.test.common.MyGeometryTypeHandler;
import com.fasterxml.jackson.databind.util.JSONPObject;
import netscape.javascript.JSObject;
import org.postgis.Geometry;
import org.postgis.Point;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class Point1 {

	private Integer id;

	@TableField(exist = false)
	private String type;

	@TableField(exist = false)
	private Double lat;

	@TableField(exist = false)
	private Double lon;

	private String location;

	private LocalDateTime time;

	private Double scale;

	private Double depth;
}
