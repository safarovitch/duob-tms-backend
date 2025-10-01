package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.dto.CargoDto;
import tj.abad.duobtms.dto.IncomeCargoDto;
import tj.abad.duobtms.dto.IncomeCargoHistoryDto;
import tj.abad.duobtms.request.application.ApplicationCargoIssueRequest;
import tj.abad.duobtms.response.application.ApplicationCargoIssueSyncResponse;
import tj.abad.duobtms.sync.projection.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("sync")
public class SyncController {

    private final SyncService service;

    @GetMapping("/warehouses")
    public ResponseEntity<List<WarehouseProjection>> getAllWarehouses(@RequestParam Long lastPoint) {
        var result = service.getAllNewWarehouses(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/providers")
    public ResponseEntity<List<ProviderProjection>> getAllProvides(@RequestParam Long lastPoint) {
        var result = service.getAllNewProviders(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductProjection>> getAllProducts(@RequestParam Long lastPoint) {
        var result = service.getAllNewProducts(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/cargo-types")
    public ResponseEntity<List<CargoTypeProjection>> getAllCargoTypes(@RequestParam Long lastPoint) {
        var result = service.getAllNewCargoTypes(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/customs-codes")
    public ResponseEntity<List<CustomsCodeProjection>> getAllCustomsCodes(@RequestParam Long lastPoint) {
        var result = service.getAllNewCustomsCodes(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/clients")
    public ResponseEntity<List<ClientProjection>> getAllClients(@RequestParam Long lastPoint) {
        var result = service.getAllNewClients(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/tariffs")
    public ResponseEntity<List<TariffProjection>> getAllTariffs(@RequestParam Long lastPoint) {
        var result = service.getAllNewTariffs(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/roads")
    public ResponseEntity<List<RoadSyncProjection>> getAllRoads(@RequestParam Long lastPoint) {
        var result = service.getAllNewRoads(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/roads/{id}/status")
    public ResponseEntity changeStatusRoad(@PathVariable Long id) {
        service.changeStatusRoad(id);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/income-cargos")
    public ResponseEntity incomeCargoInsert(@Valid @RequestBody IncomeCargoDto icDto) {
        var id = service.saveNewIncomeCargos(icDto);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("income-cargos")
    public ResponseEntity incomeCargoUpdate(@Valid @RequestBody IncomeCargoDto icDto) {
        service.updateIncomeCargo(icDto);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/income-cargos/count")
    public ResponseEntity<Object> getCountOfIncomeCargo(@RequestParam Long lastPoint) {
        var qty = service.getCountOfIncomeCargo(lastPoint);
        var result = new HashMap<String, Object>();
        result.put("pages", qty);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/income-cargos")
    public ResponseEntity<List<IncomeCargoSyncProjection>> getAllIncomeCargos(@RequestParam Long lastPoint, @RequestParam int page) {
        var result = service.getAllIncomeCargos(lastPoint, page);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/income-cargos/{id}/history")
    public ResponseEntity<List<IncomeCargoHistoryDto>> getIncomeCargoHistory(@PathVariable Long id) {
        var result = service.getIncomeCargoHistory(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/cargos/count")
    public ResponseEntity<Object> getCountOfCargos(@RequestParam Long lastPoint) {
        var qty = service.getCountOfCargo(lastPoint);
        var result = new HashMap<String, Object>();
        result.put("pages", qty);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/cargos")
    public ResponseEntity<List<CargoSyncProjection>> getAllCargos(@RequestParam Long lastPoint, @RequestParam int page) {
        var result = service.getAllNewCargos(lastPoint, page);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/cargos")
    public ResponseEntity cargoLoadRoad(@Valid @RequestBody CargoDto cargoDto) {
        service.updateCargo(cargoDto);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/applications")
    public ResponseEntity applicationCargoIssue(@Valid @RequestBody ApplicationCargoIssueRequest application) {
        return ResponseEntity.ok(service.createApplicationCargoIssue(application));
    }

    @PutMapping("/applications")
    public ResponseEntity updateApplicationCargoIssue(@Valid @RequestBody ApplicationCargoIssueRequest application) {
        return ResponseEntity.ok(service.updateApplicationCargoIssue(application));
    }

    @GetMapping("/applications")
    public ResponseEntity<List<ApplicationCargoIssueSyncResponse>> getAllCargoIssues(@RequestParam Long lastPoint) {
        var result = service.getAllCargoIssues(lastPoint);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/cargo-storages")
    public ResponseEntity<List<CargoStorageProjection>> getAllCargoStorages(@RequestParam Long lastPoint) {
        var result = service.getAllCargoStorages(lastPoint);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/income-cargos/{incomeCargoId}")
    public ResponseEntity editIncomeCargo(@PathVariable Long incomeCargoId, @RequestBody IncomeCargoDto incomeCargoDto) {
        service.editIncomeCargo(incomeCargoId, incomeCargoDto);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/income-cargos/{incomeCargoId}")
    public ResponseEntity<IncomeCargoDto> getByIncomeCargoId(@PathVariable Long incomeCargoId) {
        return ResponseEntity.ok(service.getByIncomeCargoId(incomeCargoId));
    }
}
