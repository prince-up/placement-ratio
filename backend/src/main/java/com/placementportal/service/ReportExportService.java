package com.placementportal.service;

import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.placementportal.dto.analytics.AnalyticsSummaryResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

@Service
public class ReportExportService {

    private final AnalyticsService analyticsService;

    public ReportExportService(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    public byte[] exportAnalyticsExcel() {
        AnalyticsSummaryResponse summary = analyticsService.summary();
        try (XSSFWorkbook workbook = new XSSFWorkbook(); java.io.ByteArrayOutputStream outputStream = new java.io.ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Analytics");
            Row row0 = sheet.createRow(0);
            row0.createCell(0).setCellValue("Metric");
            row0.createCell(1).setCellValue("Value");
            addRow(sheet, 1, "Total Students", summary.totalStudents());
            addRow(sheet, 2, "Placed Students", summary.placedStudents());
            addRow(sheet, 3, "Active Companies", summary.activeCompanies());
            addRow(sheet, 4, "Placement Percentage", summary.placementPercentage());
            addRow(sheet, 5, "Highest Package", summary.highestPackage());
            addRow(sheet, 6, "Average Package", summary.averagePackage());
            workbook.write(outputStream);
            return outputStream.toByteArray();
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to export Excel report", ex);
        }
    }

    public byte[] exportAnalyticsPdf() {
        AnalyticsSummaryResponse summary = analyticsService.summary();
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDocument = new PdfDocument(writer);
            Document document = new Document(pdfDocument);
            document.add(new Paragraph("Smart Placement Management System").setBold().setFontSize(18));
            document.add(new Paragraph("Placement Summary Report"));
            document.add(new Paragraph("Total Students: " + summary.totalStudents()));
            document.add(new Paragraph("Placed Students: " + summary.placedStudents()));
            document.add(new Paragraph("Active Companies: " + summary.activeCompanies()));
            document.add(new Paragraph("Placement Percentage: " + summary.placementPercentage()));
            document.add(new Paragraph("Highest Package: " + summary.highestPackage()));
            document.add(new Paragraph("Average Package: " + summary.averagePackage()));
            document.close();
            return outputStream.toByteArray();
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to export PDF report", ex);
        }
    }

    private void addRow(org.apache.poi.ss.usermodel.Sheet sheet, int rowIndex, String metric, Object value) {
        Row row = sheet.createRow(rowIndex);
        row.createCell(0).setCellValue(metric);
        row.createCell(1).setCellValue(String.valueOf(value));
    }
}
