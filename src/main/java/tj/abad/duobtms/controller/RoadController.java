package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.response.TotalCargoResponse;
import tj.abad.duobtms.service.RoadService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("roads")
public class RoadController {
    private final RoadService service;

    @PostMapping("")
    public ResponseEntity<RoadDto> create(@Valid @RequestBody RoadDto roadDto) {
        return ResponseEntity.ok(service.save(roadDto));
    }

    @PutMapping("{part}")
    public ResponseEntity<RoadDto> update(@Valid @RequestBody RoadDto roadDto, @PathVariable int part) {
        return ResponseEntity.ok(service.update(roadDto, part));
    }

    @DeleteMapping("{roadId}")
    public ResponseEntity delete(@PathVariable Long roadId) {
        service.delete(roadId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<RoadProjection>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("{id}")
    public ResponseEntity<RoadProjection> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("{id}/income-cargos")
    public ResponseEntity<Page<RoadIncomeCargosProjection>> getAllIncomeCargoById(@PathVariable Long id, GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllIncomeCargosById(id, requestParams));
    }

    @GetMapping("{id}/total-cargos")
    public ResponseEntity<TotalCargoResponse> getTotalOfCargoById(@PathVariable Long id, GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getTotalOfCargo(id, requestParams));
    }

    @GetMapping("balance")
    public ResponseEntity<List<RoadWithBalanceResponse>> getRoadWithBalance() {
        return ResponseEntity.ok(service.getRoadWithBalance());
    }

    @PutMapping("{id}/complete")
    public ResponseEntity closeRoad(@PathVariable Long id) {
        service.closeRoad(id);
        return ResponseEntity.ok().build();
    }
}
