package tj.abad.duobtms.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatisticsResponse {
    private MetricsData metrics;
    private List<MonthlyData> monthlyData;
    private List<RouteData> topRoutes;
    private List<CargoStatusData> cargoStatus;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetricsData {
        private Long totalShipments;
        private Long activeCargo;
        private BigDecimal totalRevenue;
        private Long activeCustomers;
        private Double shipmentsChange;
        private Double cargoChange;
        private Double revenueChange;
        private Double customersChange;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MonthlyData {
        private String month;
        private Long shipments;
        private BigDecimal revenue;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RouteData {
        private String route;
        private Long shipments;
        private BigDecimal revenue;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CargoStatusData {
        private String status;
        private Long count;
        private Double percentage;
    }
}

