package com.example.test.entity.vo;

import lombok.Data;

import java.util.List;

@Data
public class G {

	private String type;

	private List<Object> coordinates;

	private String epsg;
}
