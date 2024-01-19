package com.example.test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.test.entity.GPoint;
import com.example.test.entity.Point1;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface Point1Mapper extends BaseMapper<Point1> {

	@Select("select *,ST_X(geom)as lon,ST_Y(geom)as lat,geometrytype(geom)as type from point1")
	List<Point1> getList();

	@Select("select *,ST_X(geom)as lon,ST_Y(geom)as lat,geometrytype(geom)as type from point1 ORDER BY id DESC limit 1")
	Point1 getLastOne();

	@Select("select *,ST_X(geom)as lon,ST_Y(geom)as lat,geometrytype(geom)as type from point1 where location like #{k}")
	List<Point1> getByKeyWords(@Param("k") String k);

	@Insert("INSERT INTO point1(SCALE,DEPTH,LOCATION,d_id,TIME,GEOM) VALUES(#{gPoint.scale},#{gPoint.depth},#{gPoint.location},#{gPoint.dId},#{gPoint.time},ST_GeomFromText(#{geoStr}, 4326))")
	void saveFn(@Param("gPoint") GPoint gPoint, @Param("geoStr") String geoStr);

	@Select("select * from by_city_view")
	List<Map<String, Object>> getByCity();
}
