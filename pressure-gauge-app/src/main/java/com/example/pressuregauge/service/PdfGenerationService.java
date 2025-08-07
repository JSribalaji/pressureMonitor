package com.example.pressuregauge.service;

import com.example.pressuregauge.model.ValidationResult;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

@Service
public class PdfGenerationService {

    public byte[] generatePdfReport(ValidationResult result) throws IOException {
        if (result == null) {
            return new byte[0];
        }

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
                contentStream.newLineAtOffset(50, 700);
                contentStream.showText("Validation Report");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.setLeading(14.5f);
                contentStream.newLineAtOffset(50, 650);

                contentStream.showText("Timestamp: " + result.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                contentStream.newLine();
                contentStream.newLine();

                contentStream.showText("Set Pressure: " + String.format("%.2f", result.getSetPressure()) + " psi");
                contentStream.newLine();
                contentStream.showText("Actual Pressure: " + String.format("%.2f", result.getActualPressure()) + " psi");
                contentStream.newLine();
                contentStream.showText("Tolerance: " + String.format("%.2f", result.getTolerance()) + " psi");
                contentStream.newLine();
                contentStream.newLine();

                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
                contentStream.showText("Result: " + (result.isSuccess() ? "Success" : "Failure"));
                contentStream.endText();
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        }
    }
}
