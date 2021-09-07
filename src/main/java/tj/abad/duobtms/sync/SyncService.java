package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.sync.projection.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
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

    private final IncomeCargoRepository incomeCargoRepository;

    private final CargoRepository cargoRepository;

    public List<WarehouseProjection> getAllNewWarehouses(Long lastPoint) {
        return warehouseRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<ProviderProjection> getAllNewProviders(Long lastPoint) {
        return providerRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }


    public List<ProductProjection> getAllNewProducts(Long lastPoint) {
        return productRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<CargoTypeProjection> getAllNewCargoTypes(Long lastPoint) {
        return cargoTypeRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<CustomsCodeProjection> getAllNewCustomsCodes(Long lastPoint) {
        return customCodeRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<TariffProjection> getAllNewTariffs(Long lastPoint) {
        return tariffRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<ClientProjection> getAllNewClients(Long lastPoint) {
        return clientRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<IncomeCargoProjection> getAllIncomeCargos(Long lastPoint) {
        return incomeCargoRepository.findAllBySyncDateIsGreaterThan(lastPoint);
    }

    public List<CargoProjection> getAllNewCargos(Long lastPoint) {
        return cargoRepository.findAllBySyncDateIsGreaterThan(lastPoint);
    }

    private LocalDateTime convertToLocalDateTime(Long lastPoint) {
        return Instant.ofEpochMilli(lastPoint).atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

}
