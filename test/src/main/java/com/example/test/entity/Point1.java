package com.example.test.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import org.postgis.Point;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Point1 {

	private Integer id;

	@TableField("geom")
	private Point point;

	private String location;

	private LocalDateTime time;

	private Float scale;

	private  Float depth;
}
