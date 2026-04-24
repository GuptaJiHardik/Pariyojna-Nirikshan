
CREATE TABLE schemes (
    id BIGSERIAL PRIMARY KEY, code VARCHAR(30) UNIQUE NOT NULL, name VARCHAR(200) NOT NULL,
    description TEXT, budget_allocated DECIMAL(15,2), start_date DATE, end_date DATE,
    ministry_id BIGINT REFERENCES ministries(id), is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE TABLE proposals (
    id BIGSERIAL PRIMARY KEY, proposal_number VARCHAR(30) UNIQUE NOT NULL,
    title VARCHAR(300) NOT NULL, description TEXT NOT NULL, objectives TEXT, expected_outcome TEXT,
    estimated_budget DECIMAL(15,2), scheme_id BIGINT NOT NULL REFERENCES schemes(id),
    submitting_ministry_id BIGINT NOT NULL REFERENCES ministries(id),
    submitted_by_user_id BIGINT NOT NULL REFERENCES users(id),
    assigned_reviewer_id BIGINT REFERENCES users(id),
    current_status VARCHAR(50) NOT NULL DEFAULT 'DRAFT', priority VARCHAR(20) NOT NULL DEFAULT 'NORMAL',
    deadline_date DATE, submission_date TIMESTAMPTZ, approved_at TIMESTAMPTZ, rejected_at TIMESTAMPTZ,
    completed_at TIMESTAMPTZ, rejection_reason TEXT, approved_budget DECIMAL(15,2), remarks TEXT,
    is_overdue BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_proposals_status ON proposals(current_status);
CREATE INDEX idx_proposals_ministry ON proposals(submitting_ministry_id);
CREATE INDEX idx_proposals_reviewer ON proposals(assigned_reviewer_id);
CREATE INDEX idx_proposals_scheme ON proposals(scheme_id);
CREATE TABLE proposal_status_history (
    id BIGSERIAL PRIMARY KEY, proposal_id BIGINT NOT NULL REFERENCES proposals(id) ON DELETE CASCADE,
    old_status VARCHAR(50), new_status VARCHAR(50) NOT NULL,
    changed_by_id BIGINT NOT NULL REFERENCES users(id), remarks TEXT,
    changed_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_status_history_proposal ON proposal_status_history(proposal_id);
