package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.sync.projection.*;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("sync")
public class SyncController {

    private final SyncService service;

    @GetMapping("/info-tables")
    public ResponseEntity<List<InfoTable>> getInfoTables() {
        return ResponseEntity.ok(service.getInfoTables());
    }

    @GetMapping("/warehouses")
    public ResponseEntity<List<WarehouseProjection>> getAllWarehouses() {
        var result = service.getAllNewWarehouses(LocalDateTime.of(2021, 8,
                26, 16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/providers")
    public ResponseEntity<List<ProviderProjection>> getAllProvides() {
        var result = service.getAllNewProviders(LocalDateTime.of(2021, 8,
                26, 16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductProjection>> getAllProducts() {
        var result = service.getAllNewProducts(LocalDateTime.of(2021, 8, 26,
                16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/cargo-types")
    public ResponseEntity<List<CargoTypeProjection>> getAllCargoTypes() {
        var result = service.getAllNewCargoTypes(LocalDateTime.of(2021, 8, 26,
                16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/customs-codes")
    public ResponseEntity<List<CustomsCodeProjection>> getAllCustomsCodes() {
        var result = service.getAllNewCustomsCodes(LocalDateTime.of(2021, 8, 25,
                16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/customs-codes")
    public ResponseEntity<List<ClientProjection>> getAllClients() {
        var result = service.getAllNewClients(LocalDateTime.of(2021, 8, 25,
                16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/tariffs")
    public ResponseEntity<List<TariffProjection>> getAllTariffs() {
        var result = service.getAllNewTariffs(LocalDateTime.of(2021, 8, 25,
                16, 53, 12));
        return ResponseEntity.ok(result);
    }

//    @GetMapping("/tariffs")
//    public ResponseEntity<List<IncomeCargoProjection>> getAllTariffs() {
//        var result = service.getAllNewTariffs(LocalDateTime.of(2021, 8, 25,
//                16, 53, 12));
//        return ResponseEntity.ok(result);
//    }

}
