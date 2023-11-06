package com.example.test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.test.entity.Point1;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface Point1Mapper extends BaseMapper<Point1> {

	@Select("select *,ST_X(geom)as lat,ST_Y(geom)as lon,geometrytype(geom)as type from point1")
	List<Point1> getList();
}
