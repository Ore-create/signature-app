package com.signature.signatureapp.controller;

import com.signature.signatureapp.entity.Document;
import com.signature.signatureapp.service.DocumentService;
import com.signature.signatureapp.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/api/docs")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private PdfService pdfService;

    // 📄 Upload PDF
    @PostMapping("/upload")
    public Document upload(@RequestParam("file") MultipartFile file) throws Exception {
        return documentService.uploadDocument(file);
    }

    // ✍️ Sign PDF
    @GetMapping("/sign")
    public String sign(@RequestParam String path) throws Exception {
        return pdfService.signPdf(path);
    }

    // 📃 List all documents (Dashboard / Viva important)
    @GetMapping("/all")
    public List<Document> getAll() {
        return documentService.getAllDocuments();
    }

    // ⬇️ Download file (signed or unsigned)
    @GetMapping("/download")
    public Resource download(@RequestParam String path) throws Exception {

        File file = new File(path);

        if (!file.exists()) {
            throw new RuntimeException("File not found: " + path);
        }

        return new UrlResource(file.toURI());
    }
}