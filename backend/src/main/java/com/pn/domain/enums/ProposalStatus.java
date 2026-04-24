package com.pn.domain.enums;
import java.util.*;
public enum ProposalStatus {
    DRAFT("Draft"), SUBMITTED("Submitted"), RECEIVED("Received"),
    UNDER_REVIEW("Under Review"), NEEDS_CLARIFICATION("Needs Clarification"),
    APPROVED("Approved"), REJECTED("Rejected"), COMPLETED("Completed"), WITHDRAWN("Withdrawn");
    private final String display;
    ProposalStatus(String d){ this.display=d; }
    public String getDisplay(){ return display; }
    private static final Map<ProposalStatus,Set<ProposalStatus>> T = new EnumMap<>(Map.of(
        DRAFT, EnumSet.of(SUBMITTED,WITHDRAWN),
        SUBMITTED, EnumSet.of(RECEIVED,WITHDRAWN),
        RECEIVED, EnumSet.of(UNDER_REVIEW),
        UNDER_REVIEW, EnumSet.of(APPROVED,REJECTED,NEEDS_CLARIFICATION),
        NEEDS_CLARIFICATION, EnumSet.of(UNDER_REVIEW,SUBMITTED,WITHDRAWN)
    ));
    static { T.put(APPROVED,EnumSet.of(COMPLETED)); T.put(REJECTED,EnumSet.noneOf(ProposalStatus.class));
             T.put(COMPLETED,EnumSet.noneOf(ProposalStatus.class)); T.put(WITHDRAWN,EnumSet.noneOf(ProposalStatus.class)); }
    public boolean canTransitionTo(ProposalStatus n){ return T.getOrDefault(this,EnumSet.noneOf(ProposalStatus.class)).contains(n); }
}
