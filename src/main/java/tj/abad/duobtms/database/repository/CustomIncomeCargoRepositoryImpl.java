package tj.abad.duobtms.database.repository;

import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.TotalCargoResponse;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.math.BigDecimal;
import java.math.RoundingMode;


public class CustomIncomeCargoRepositoryImpl implements CustomIncomeCargoRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public TotalCargoResponse getTotalOfCargos(GetAllRequestParams requestParams) {
        var roadId = (Long) requestParams.getExtraParams().get("roadId");
        var clientCode = (String) requestParams.getExtraParams().get("clientCode");
        var barcode = (String) requestParams.getExtraParams().get("barcode");
        var warehouseId = requestParams.getExtraParams().get("warehouseId") != null ? Long.valueOf((String) requestParams.getExtraParams().get("warehouseId")) : null;
        var status = (String) requestParams.getExtraParams().get("status");
        var from = requestParams.getStartDate();
        var to = requestParams.getEndDate();

        StringBuilder query = new StringBuilder();
        StringBuilder whereClause = new StringBuilder(" where ic.deleted = false ");
        query.append("select sum(ic1.total_volume) as total_volume, ")
                .append("sum(ic1.total_weight) as total_weight, ")
                .append("sum(ic1.amount) as amount, ")
                .append("sum(ic1.qty_in_group) as total_place  ")
                .append("from (select distinct ic.id, ic.amount, count(c.barcode) as qty_in_group, ic.total_volume, ic.total_weight ")
                .append("from income_cargos ic ")
                .append("inner join cargos c on ic.id = c.income_cargo_id ");

        if (roadId != null) {
            whereClause.append("and c.road_id = :roadId ");
        }

        if (warehouseId != null) {
            whereClause.append("and c.warehouse_id = :warehouseId ");
        }

        if (status != null) {
            if (status.equals("ACTIVE")) {
                whereClause.append(" and c.status in('FORMALIZED', 'ONROAD', 'ARRIVED') ");
            } else {
                whereClause.append(" and c.status = :status ");
            }
        }

        if (barcode != null && !barcode.equals("")) {
            whereClause.append("and c.barcode like '%' || :barcode || '%' ");
        }

        if (clientCode != null && !clientCode.equals("")) {
            query.append(" inner join clients cl on cl.id = ic.client_id ")
                    .append(" inner join users u on u.id = cl.id ");
            whereClause.append("and u.code like '%' || :clientCode || '%' ");
        }

        if (from != null) {
            whereClause.append("and ic.created_date >= :from ");
        }

        if (to != null) {
            whereClause.append("and ic.created_date <=:to ");
        }
        query.append(whereClause.toString());
        query.append(" group by ic.id) ic1");

        var q = entityManager.createNativeQuery(query.toString());

        if (roadId != null) {
            q.setParameter("roadId", roadId);
        }

        if (warehouseId != null) {
            q.setParameter("warehouseId", warehouseId);
        }

        if (status != null) {
            if (!status.equals("ACTIVE")) q.setParameter("status", status);
        }

        if (barcode != null && !barcode.equals("")) {
            q.setParameter("barcode", barcode);
        }

        if (clientCode != null && !clientCode.equals("")) {
            q.setParameter("clientCode", clientCode);
        }

        if (from != null) {
            q.setParameter("from", requestParams.parsedFrom());
        }
        if (to != null) {
            q.setParameter("to", requestParams.parsedTo());
        }

        Object[] result = (Object[]) q.getSingleResult();
        if (result[0] != null) {

            return TotalCargoResponse.builder()
                    .totalVolume(((BigDecimal) result[0]).setScale(2, RoundingMode.HALF_EVEN))
                    .totalWeight(((BigDecimal) result[1]).setScale(2, RoundingMode.HALF_EVEN))
                    .amount(((BigDecimal) result[2]).setScale(2, RoundingMode.HALF_EVEN))
                    .totalPlace(((BigDecimal) result[3]).longValue())
                    .build();
        }

        return TotalCargoResponse.builder()
                .totalVolume(BigDecimal.ZERO)
                .totalWeight(BigDecimal.ZERO)
                .amount(BigDecimal.ZERO)
                .totalPlace(0L)
                .build();
    }
}
