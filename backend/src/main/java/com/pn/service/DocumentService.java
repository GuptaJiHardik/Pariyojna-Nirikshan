package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.domain.enums.*;
import com.pn.dto.response.DocumentResponse;
import com.pn.exception.ResourceNotFoundException;
import com.pn.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor @Slf4j
public class DocumentService {
    private final ProposalDocumentRepository docRepo;
    private final ProposalRepository proposalRepo;
    private final UserService userService;
    private final AuditService audit;
    @Value("${app.storage.local.path:./uploads}") private String uploadPath;
    @Value("${server.port:8080}") private String port;
    @Transactional
    public DocumentResponse upload(Long proposalId, MultipartFile file, DocumentCategory category, Long userId) throws IOException {
        Proposal p = proposalRepo.findById(proposalId).orElseThrow(()->new ResourceNotFoundException("Proposal",proposalId));
        User uploader = userService.getById(userId);
        Path dir = Paths.get(uploadPath,"proposals",String.valueOf(proposalId)); Files.createDirectories(dir);
        String ext = getExt(file.getOriginalFilename()); String fname = UUID.randomUUID()+"."+ext;
        Path target = dir.resolve(fname); Files.copy(file.getInputStream(),target);
        ProposalDocument doc = ProposalDocument.builder().proposal(p).fileName(fname).originalName(file.getOriginalFilename()).filePath(target.toString()).fileUrl("/api/v1/documents/"+fname+"/download").fileType(file.getContentType()).fileSizeBytes(file.getSize()).documentCategory(category!=null?category:DocumentCategory.SUPPORTING_DOC).uploadedBy(uploader).build();
        doc = docRepo.save(doc);
        audit.log(userId,uploader.getUsername(),AuditAction.DOCUMENT_UPLOADED,"PROPOSAL",proposalId);
        return new DocumentResponse(doc.getId(),doc.getFileName(),doc.getOriginalName(),doc.getFileUrl(),doc.getFileType(),doc.getFileSizeBytes(),doc.getDocumentCategory(),doc.getVersion(),uploader.getFullName(),doc.getUploadedAt());
    }
    @Transactional(readOnly=true)
    public List<DocumentResponse> getForProposal(Long proposalId){ return docRepo.findByProposalIdAndIsActiveTrueOrderByUploadedAtDesc(proposalId).stream().map(d->new DocumentResponse(d.getId(),d.getFileName(),d.getOriginalName(),d.getFileUrl(),d.getFileType(),d.getFileSizeBytes(),d.getDocumentCategory(),d.getVersion(),d.getUploadedBy().getFullName(),d.getUploadedAt())).collect(Collectors.toList()); }
    public Path getFilePath(String fileName){ return Paths.get(uploadPath).resolve(fileName); }
    private String getExt(String name){ if(name==null||!name.contains(".")) return "bin"; return name.substring(name.lastIndexOf('.')+1); }
}
