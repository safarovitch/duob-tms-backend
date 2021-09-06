package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.sync.projection.*;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SyncService {
    private final InfoTableRepository infoTableRepository;

    private final WarehouseRepository warehouseRepository;

    private final ProviderRepository providerRepository;

    private final ProductRepository productRepository;

    private final CargoTypeRepository cargoTypeRepository;

    private final CustomCodeRepository customCodeRepository;

    private final TariffRepository tariffRepository;

    private final ClientRepository clientRepository;

//    private final IncomeCargoRepository incomeCargoRepository;

    public List<InfoTable> getInfoTables() {
        return infoTableRepository.findAll();
    }

    public List<WarehouseProjection> getAllNewWarehouses(LocalDateTime updated) {
        return warehouseRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<ProviderProjection> getAllNewProviders(LocalDateTime updated) {
        return providerRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<ProductProjection> getAllNewProducts(LocalDateTime updated) {
        return productRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<CargoTypeProjection> getAllNewCargoTypes(LocalDateTime updated) {
        return cargoTypeRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<CustomsCodeProjection> getAllNewCustomsCodes(LocalDateTime updated) {
        return customCodeRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<TariffProjection> getAllNewTariffs(LocalDateTime updated) {
        return tariffRepository.findAllByUpdatedDateAfter(updated);
    }

    public List<ClientProjection> getAllNewClients(LocalDateTime updated) {
        return clientRepository.findAllByUpdatedDateAfter(updated);
    }

//    public List<IncomeCargoProjection> getAllNewClients(LocalDateTime updated) {
//        return clientRepository.findAllByUpdatedDateAfter(updated);
//    }

}
