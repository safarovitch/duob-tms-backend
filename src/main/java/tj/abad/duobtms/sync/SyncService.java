package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.repository.ProductRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SyncService {
    private final WarehouseRepository warehouseRepository;

    private final ProductRepository productRepository;

    public List<String> getUpdatedTables() {
        return List.of();
    }

    public List<Warehouse> getAllNewWarehouses(LocalDateTime updated) {
        return warehouseRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<Product> getAllNewProducts(LocalDateTime updated) {
        return productRepository.findAllByUpdatedDateAfter(updated);
    }
}
