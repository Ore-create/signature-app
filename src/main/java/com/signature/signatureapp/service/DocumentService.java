package com.signature.signatureapp.service;

import com.signature.signatureapp.entity.Document;
import com.signature.signatureapp.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentService {

    private final String UPLOAD_DIR = "uploads/";

    @Autowired
    private DocumentRepository documentRepository;

    // 📄 UPLOAD DOCUMENT
    public Document uploadDocument(MultipartFile file) throws Exception {

        // create uploads folder if not exists
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdir();
        }

        // save file locally
        String filePath = UPLOAD_DIR + file.getOriginalFilename();
        Files.write(Paths.get(filePath), file.getBytes());

        // save metadata in DB
        Document doc = new Document();
        doc.setFileName(file.getOriginalFilename());
        doc.setFilePath(filePath);
        doc.setSigned(false);
        doc.setUploadedAt(LocalDateTime.now());

        return documentRepository.save(doc);
    }

    // 📄 GET ALL DOCUMENTS (for dashboard / viva)
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    // ✍️ MARK DOCUMENT AS SIGNED
    public void markAsSigned(String filePath) {

        List<Document> docs = documentRepository.findAll();

        for (Document d : docs) {
            if (d.getFilePath().equals(filePath)) {
                d.setSigned(true);
                documentRepository.save(d);
                return;
            }
        }
    }
}