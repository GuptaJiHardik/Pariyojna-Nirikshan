package com.pn.domain.entity;
import com.pn.domain.enums.DocumentCategory;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="proposal_documents")
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class ProposalDocument {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="proposal_id",nullable=false) private Proposal proposal;
    @Column(name="file_name",nullable=false,length=255) private String fileName;
    @Column(name="original_name",nullable=false,length=255) private String originalName;
    @Column(name="file_path",nullable=false,length=500) private String filePath;
    @Column(name="file_url",length=1000) private String fileUrl;
    @Column(name="file_type",length=100) private String fileType;
    @Column(name="file_size_bytes") private Long fileSizeBytes;
    @Enumerated(EnumType.STRING) @Column(name="document_category",length=50) @Builder.Default private DocumentCategory documentCategory=DocumentCategory.SUPPORTING_DOC;
    @Column(nullable=false) @Builder.Default private Integer version=1;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="uploaded_by_id",nullable=false) private User uploadedBy;
    @Column(name="is_active",nullable=false) @Builder.Default private Boolean isActive=true;
    @Column(name="uploaded_at",nullable=false) @Builder.Default private Instant uploadedAt=Instant.now();
}
