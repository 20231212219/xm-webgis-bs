package com.example.test.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Point1 {

	private Integer id;

	@TableField(exist = false)
	private String type;

	@TableField(exist = false)
	private Double lon;

	@TableField(exist = false)
	private Double lat;

	private String location;

	private String time;

	private Double scale;

	private Double depth;

	private String dId;

	private String city;
}
