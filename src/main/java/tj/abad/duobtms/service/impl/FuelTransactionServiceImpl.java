package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.database.repository.FuelTransactionRepository;
import tj.abad.duobtms.mapper.FuelTransactionMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelTransactionResponse;
import tj.abad.duobtms.service.FuelTransactionService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FuelTransactionServiceImpl implements FuelTransactionService {

    private final FuelTransactionRepository repository;
    private final FuelTransactionMapper mapper;

    @Override
    public void income(RequestIncomeFuel incomeFuel, User employee) {
        var entity = mapper.toEntity(incomeFuel, employee);
        repository.save(entity);
    }

    @Override
    public void outcome(RequestOutcomeFuel outcomeFuel, User employee) {
        var entity = mapper.toEntity(outcomeFuel, employee);
        repository.save(entity);
    }

    @Override
    public void transfusion(RequestTransfusionFuel transfusionFuel, User employee) {
        var entity = mapper.toEntity(transfusionFuel, employee);
        repository.save(entity);
    }

    @Override
    public List<FuelTransactionResponse> getFuelTransaction(GetAllRequestParams requestParams, User employee) {
        var fuelTransactions = repository.findAll();
        return fuelTransactions.stream()
                .map(entity -> mapper.toResponse(entity, employee)).collect(Collectors.toList());
    }
}
