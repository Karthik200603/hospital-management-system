package com.hms.hospital_management_system.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

@Service
public class ExcelReportService {

    public ByteArrayInputStream generateExcel(

            Long totalPatients,
            Long totalDoctors,
            Long totalAppointments,
            Long totalBills,
            Double revenue) {

        try (XSSFWorkbook workbook = new XSSFWorkbook();
     ByteArrayOutputStream out = new ByteArrayOutputStream()) {

    XSSFSheet sheet = workbook.createSheet("Hospital Report");

    Row header = sheet.createRow(0);
    header.createCell(0).setCellValue("Report");
    header.createCell(1).setCellValue("Count");

    Row row1 = sheet.createRow(1);
    row1.createCell(0).setCellValue("Total Patients");
    row1.createCell(1).setCellValue(totalPatients);

    Row row2 = sheet.createRow(2);
    row2.createCell(0).setCellValue("Total Doctors");
    row2.createCell(1).setCellValue(totalDoctors);

    Row row3 = sheet.createRow(3);
    row3.createCell(0).setCellValue("Total Appointments");
    row3.createCell(1).setCellValue(totalAppointments);

    Row row4 = sheet.createRow(4);
    row4.createCell(0).setCellValue("Total Bills");
    row4.createCell(1).setCellValue(totalBills);

    Row row5 = sheet.createRow(5);
    row5.createCell(0).setCellValue("Total Revenue");
    row5.createCell(1).setCellValue(revenue);

    sheet.autoSizeColumn(0);
    sheet.autoSizeColumn(1);

    workbook.write(out);

    return new ByteArrayInputStream(out.toByteArray());

} catch (IOException e) {

    throw new RuntimeException("Error while generating Excel", e);

}
    }
}