package tj.abad.duobtms.service;

import tj.abad.duobtms.response.DashboardStatisticsResponse;

import java.time.LocalDate;

public interface AnalyticsService {
    DashboardStatisticsResponse getDashboardStatistics(LocalDate startDate, LocalDate endDate);
}

