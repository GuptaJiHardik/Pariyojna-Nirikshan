
CREATE TABLE proposal_comments (
    id BIGSERIAL PRIMARY KEY, proposal_id BIGINT NOT NULL REFERENCES proposals(id) ON DELETE CASCADE,
    parent_id BIGINT REFERENCES proposal_comments(id),
    author_id BIGINT NOT NULL REFERENCES users(id), comment_text TEXT NOT NULL,
    is_internal BOOLEAN NOT NULL DEFAULT FALSE, is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE TABLE proposal_documents (
    id BIGSERIAL PRIMARY KEY, proposal_id BIGINT NOT NULL REFERENCES proposals(id) ON DELETE CASCADE,
    file_name VARCHAR(255) NOT NULL, original_name VARCHAR(255) NOT NULL,
    file_path VARCHAR(500) NOT NULL, file_url VARCHAR(1000), file_type VARCHAR(100),
    file_size_bytes BIGINT, document_category VARCHAR(50) NOT NULL DEFAULT 'SUPPORTING_DOC',
    version INTEGER NOT NULL DEFAULT 1, uploaded_by_id BIGINT NOT NULL REFERENCES users(id),
    is_active BOOLEAN NOT NULL DEFAULT TRUE, uploaded_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY, recipient_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title VARCHAR(200) NOT NULL, message TEXT NOT NULL, notification_type VARCHAR(50) NOT NULL,
    reference_id BIGINT, reference_type VARCHAR(50), is_read BOOLEAN NOT NULL DEFAULT FALSE,
    read_at TIMESTAMPTZ, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_notif_unread ON notifications(recipient_id, is_read);
CREATE TABLE audit_logs (
    id BIGSERIAL PRIMARY KEY, actor_id BIGINT, actor_username VARCHAR(50),
    action VARCHAR(100) NOT NULL, entity_type VARCHAR(50), entity_id BIGINT,
    old_value TEXT, new_value TEXT, ip_address VARCHAR(45), user_agent TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_audit_created ON audit_logs(created_at DESC);
