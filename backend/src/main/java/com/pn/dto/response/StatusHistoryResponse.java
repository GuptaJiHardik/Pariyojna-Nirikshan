package com.pn.dto.response;
import com.pn.domain.enums.ProposalStatus;
import java.time.Instant;
public record StatusHistoryResponse(Long id, ProposalStatus oldStatus, ProposalStatus newStatus, String oldStatusDisplay, String newStatusDisplay, String changedByName, String remarks, Instant changedAt) {}
