package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.model.Warehouse;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("sync")
public class SyncController {

    private final SyncService service;

    @GetMapping("/check")
    public ResponseEntity check() {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/warehouses")
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        var result = service.getAllNewWarehouses(LocalDateTime.of(2021, 8,
                26, 16, 53, 12));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        var result = service.getAllNewProducts(LocalDateTime.of(2021, 8, 26,
                16, 53, 12));
        return ResponseEntity.ok(result);
    }

//    @GetMapping("/products")
//    public ResponseEntity<List<CargoType>> getAllCargoTypes() {
//        var result = service.getAllNewProducts(LocalDateTime.of(2021, 8, 26,
//                16, 53, 12));
//        return ResponseEntity.ok(result);
//    }


}
