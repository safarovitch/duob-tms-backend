package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.repository.CargoRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.response.DashboardStatisticsResponse;
import tj.abad.duobtms.service.AnalyticsService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {

    private final RoadRepository roadRepository;
    private final ClientRepository clientRepository;
    private final CargoRepository cargoRepository;
    private final IncomeCargoRepository incomeCargoRepository;

    @Override
    public DashboardStatisticsResponse getDashboardStatistics(LocalDate startDate, LocalDate endDate) {
        // Convert LocalDate to LocalDateTime for database queries
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        // Get basic metrics
        long totalShipments = roadRepository.count();
        long activeShipments = roadRepository.countByStatus(RoadStatus.ACTIVE);
        long activeCargo = cargoRepository.countByStatusIn(Arrays.asList(CargoStatus.FORMALIZED, CargoStatus.ONROAD, CargoStatus.ARRIVED));
        long activeCustomers = clientRepository.count();
        
        // Calculate revenue (simplified - using income cargo amounts)
        BigDecimal totalRevenue = incomeCargoRepository.getTotalRevenue(startDateTime, endDateTime);
        
        // Calculate changes (simplified - using previous period comparison)
        double shipmentsChange = calculateChange(totalShipments, getPreviousPeriodCount(startDate, endDate, "shipments"));
        double cargoChange = calculateChange(activeCargo, getPreviousPeriodCount(startDate, endDate, "cargo"));
        double revenueChange = calculateChange(totalRevenue.doubleValue(), getPreviousPeriodRevenue(startDate, endDate));
        double customersChange = calculateChange(activeCustomers, getPreviousPeriodCount(startDate, endDate, "customers"));

        // Get monthly data
        List<DashboardStatisticsResponse.MonthlyData> monthlyData = getMonthlyData(startDateTime, endDateTime);
        
        // Get top routes
        List<DashboardStatisticsResponse.RouteData> topRoutes = getTopRoutes(startDateTime, endDateTime);
        
        // Get cargo status distribution
        List<DashboardStatisticsResponse.CargoStatusData> cargoStatus = getCargoStatusDistribution();

        DashboardStatisticsResponse.MetricsData metrics = new DashboardStatisticsResponse.MetricsData(
            totalShipments, activeCargo, totalRevenue, activeCustomers,
            shipmentsChange, cargoChange, revenueChange, customersChange
        );

        return new DashboardStatisticsResponse(metrics, monthlyData, topRoutes, cargoStatus);
    }

    private List<DashboardStatisticsResponse.MonthlyData> getMonthlyData(LocalDateTime startDate, LocalDateTime endDate) {
        // Get monthly shipments and revenue data
        List<Object[]> monthlyResults = roadRepository.getMonthlyStatistics(startDate, endDate);
        
        Map<String, Long> monthlyShipments = new HashMap<>();
        Map<String, BigDecimal> monthlyRevenue = new HashMap<>();
        
        for (Object[] result : monthlyResults) {
            String month = (String) result[0];
            Long shipments = ((Number) result[1]).longValue();
            BigDecimal revenue = (BigDecimal) result[2];
            
            monthlyShipments.put(month, shipments);
            monthlyRevenue.put(month, revenue);
        }
        
        // Generate all months in range
        List<DashboardStatisticsResponse.MonthlyData> monthlyData = new ArrayList<>();
        LocalDate current = startDate.toLocalDate().withDayOfMonth(1);
        LocalDate endDateLocal = endDate.toLocalDate();
        
        while (!current.isAfter(endDateLocal)) {
            String monthKey = current.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM"));
            String monthName = current.getMonth().getDisplayName(TextStyle.SHORT, Locale.forLanguageTag("ru"));
            
            Long shipments = monthlyShipments.getOrDefault(monthKey, 0L);
            BigDecimal revenue = monthlyRevenue.getOrDefault(monthKey, BigDecimal.ZERO);
            
            monthlyData.add(new DashboardStatisticsResponse.MonthlyData(monthName, shipments, revenue));
            current = current.plusMonths(1);
        }
        
        return monthlyData;
    }

    private List<DashboardStatisticsResponse.RouteData> getTopRoutes(LocalDateTime startDate, LocalDateTime endDate) {
        List<Object[]> routeResults = roadRepository.getTopRoutes(startDate, endDate);
        
        return routeResults.stream()
            .map(result -> new DashboardStatisticsResponse.RouteData(
                (String) result[0],
                ((Number) result[1]).longValue(),
                (BigDecimal) result[2]
            ))
            .collect(Collectors.toList());
    }

    private List<DashboardStatisticsResponse.CargoStatusData> getCargoStatusDistribution() {
        List<Object[]> statusResults = cargoRepository.getCargoStatusDistribution();
        
        long totalCargo = statusResults.stream()
            .mapToLong(result -> ((Number) result[1]).longValue())
            .sum();
        
        return statusResults.stream()
            .map(result -> {
                String status = (String) result[0];
                Long count = ((Number) result[1]).longValue();
                double percentage = totalCargo > 0 ? (count.doubleValue() / totalCargo) * 100 : 0;
                
                return new DashboardStatisticsResponse.CargoStatusData(status, count, percentage);
            })
            .collect(Collectors.toList());
    }

    private double calculateChange(double current, double previous) {
        if (previous == 0) return current > 0 ? 100.0 : 0.0;
        return ((current - previous) / previous) * 100;
    }

    private long getPreviousPeriodCount(LocalDate startDate, LocalDate endDate, String type) {
        long periodDays = startDate.until(endDate).getDays();
        LocalDateTime prevStart = startDate.minusDays(periodDays).atStartOfDay();
        LocalDateTime prevEnd = startDate.minusDays(1).atTime(23, 59, 59);
        
        switch (type) {
            case "shipments":
                return roadRepository.countByCreatedDateBetween(prevStart, prevEnd);
            case "cargo":
                // Convert LocalDateTime to String format for Cargo entity
                String prevStartStr = prevStart.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                String prevEndStr = prevEnd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                return cargoRepository.countByCreatedDateBetween(prevStartStr, prevEndStr);
            case "customers":
                return clientRepository.countByCreatedDateBetween(prevStart, prevEnd);
            default:
                return 0;
        }
    }

    private double getPreviousPeriodRevenue(LocalDate startDate, LocalDate endDate) {
        long periodDays = startDate.until(endDate).getDays();
        LocalDateTime prevStart = startDate.minusDays(periodDays).atStartOfDay();
        LocalDateTime prevEnd = startDate.minusDays(1).atTime(23, 59, 59);
        
        BigDecimal revenue = incomeCargoRepository.getTotalRevenue(prevStart, prevEnd);
        return revenue != null ? revenue.doubleValue() : 0.0;
    }
}
