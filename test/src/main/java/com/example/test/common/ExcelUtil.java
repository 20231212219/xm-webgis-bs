package com.example.test.common;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.example.test.entity.Point1;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ExcelUtil {

	public static void writeExcel(HttpServletResponse response, List<Point1> points)throws IOException {
		ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream()).build();

		WriteSheet sheet = EasyExcel.writerSheet(0,"sheet").head(Point1.class).build();

		excelWriter.write(points,sheet);
		excelWriter.finish();
	}
}
