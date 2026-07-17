package com.hms.hospital_management_system.service;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class PdfReportService {

    public ByteArrayInputStream generatePdf(

            Long patients,
            Long doctors,
            Long appointments,
            Long bills,
            Double revenue) {

        Document document = new Document();

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {

            PdfWriter.getInstance(document, out);

            document.open();

            Font titleFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD,
                    22,
                    Color.BLUE);

            Paragraph title =
                    new Paragraph("Hospital Management Report", titleFont);

            title.setSpacingAfter(25);

            document.add(title);

            document.add(new Paragraph("Total Patients : " + patients));
            document.add(new Paragraph("Total Doctors : " + doctors));
            document.add(new Paragraph("Total Appointments : " + appointments));
            document.add(new Paragraph("Total Bills : " + bills));
            document.add(new Paragraph("Total Revenue : ₹ " + revenue));

            document.close();

        } catch (Exception e) {

            System.err.println("Error while generating PDF: " + e.getMessage());

        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}