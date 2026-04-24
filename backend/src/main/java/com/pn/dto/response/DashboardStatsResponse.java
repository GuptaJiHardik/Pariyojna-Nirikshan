package com.pn.dto.response;
import java.util.List;
import java.util.Map;
public record DashboardStatsResponse(long total, long draft, long submitted, long received, long underReview, long needsClarification, long approved, long rejected, long completed, long withdrawn, long overdue, List<Map<String,Object>> statusChart, List<Map<String,Object>> ministryChart, List<Map<String,Object>> priorityChart, List<Map<String,Object>> monthlyTrend, List<ProposalSummaryResponse> recentProposals) {}
