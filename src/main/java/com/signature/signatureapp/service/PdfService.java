package com.signature.signatureapp.service;

import com.signature.signatureapp.service.DocumentService;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class PdfService {

    @Autowired
    private DocumentService documentService;

    public String signPdf(String inputPath) throws Exception {

        inputPath = inputPath.replace("\\", "/");

        File file = new File(inputPath);

        if (!file.exists()) {
            return "ERROR: File not found -> " + inputPath;
        }

        PDDocument document = PDDocument.load(file);
        PDPage page = document.getPage(0);

        PDPageContentStream contentStream = new PDPageContentStream(
                document,
                page,
                PDPageContentStream.AppendMode.APPEND,
                true,
                true
        );

        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
        contentStream.newLineAtOffset(100, 500);
        contentStream.showText("DIGITALLY SIGNED - APPROVED");
        contentStream.endText();
        contentStream.close();

        String outputPath = "uploads/signed_" + file.getName();

        document.save(outputPath);
        document.close();

        // UPDATE DB STATUS
        documentService.markAsSigned(inputPath);

        return outputPath;
    }
}