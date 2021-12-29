package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.projection.WarehouseStateProjection;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.dto.WarehouseStateResponse;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ExchangeService;
import tj.abad.duobtms.service.WarehouseService;
import tj.abad.duobtms.utils.SessionUtils;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.net.URI;
import java.util.HashMap;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouses")
public class WarehouseController {
    private final WarehouseService service;
    private final ExchangeService exchangeService;

    @PostMapping("")
    public ResponseEntity<WarehouseDto> create(@Valid @RequestBody WarehouseDto warehouseDto) {
        var warehouse = service.create(warehouseDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(warehouse.getId())
                .toUri();
        return ResponseEntity.created(location).body(warehouse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseDto> update(@PathVariable Long id, @Valid @RequestBody WarehouseDto warehouseDto) {
        return ResponseEntity.ok(service.update(id, warehouseDto));
    }

    @GetMapping("")
    public ResponseEntity<Page<WarehouseDto>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("all")
    public ResponseEntity<List<WarehouseDto>> getAll() {
        return ResponseEntity.accepted().body(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseDto> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) throws ConflictToDeleteException {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/balances", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> getBalances() {
        var currentUser = SessionUtils.currentUser();
        var warehouse = service.findByEmployeeId(currentUser.getId());
        if (warehouse == null) {
            return ResponseEntity.ok(null);
        }
        var balances = new HashMap<String, BigDecimal>();
        balances.put("moneyBalanceTJS", warehouse.getMoneyBalanceTJS());
        balances.put("moneyBalanceRUB", warehouse.getMoneyBalanceRUB());
        balances.put("moneyBalanceUSD", warehouse.getMoneyBalanceUSD());
        balances.put("moneyBalanceCNY", warehouse.getMoneyBalanceCNY());
        return ResponseEntity.ok(balances);
    }

    @GetMapping(value = "/secondary-money-unit", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> getSecondaryMoneyUnit() {
        var currentUser = SessionUtils.currentUser();
        var warehouse = service.findByEmployeeId(currentUser.getId());
        if (warehouse == null) {
            return ResponseEntity.ok(null);
        }
        var object = new HashMap<String, Object>();
        object.put("secondaryMoneyUnit", warehouse.getSecondaryMoneyUnit());
        object.put("secondaryMoneyCurrency", exchangeService.getCurrency(warehouse.getSecondaryMoneyUnit()));
        return ResponseEntity.ok(object);
    }

    @GetMapping("/total")
    public ResponseEntity<WarehouseStateProjection> getTotal(GetAllRequestParams requestParams) {
        if (requestParams.getExtraParams().get("warehouseId") != null) {
            return ResponseEntity.ok(service.getTotalByStatusAndWarehouse((String) requestParams.getExtraParams().get("status"),
                    Long.parseLong((String) requestParams.getExtraParams().get("warehouseId"))));
        } else {
            return ResponseEntity.ok(service.getTotalByStatusForAllWarehouses((String) requestParams.getExtraParams().get("status")));
        }
    }

    @GetMapping("/state")
    public ResponseEntity<Page<WarehouseStateResponse>> getWarehouseState(GetAllRequestParams requestParams) {
        var response = service.getAllIncomeCargosFromWarehouseByStatus(requestParams);
        return ResponseEntity.ok(response);
    }
}
