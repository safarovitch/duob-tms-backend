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
import tj.abad.duobtms.service.RoadService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("roads")
public class RoadController {
    private final RoadService roadService;

    @PostMapping("")
    public ResponseEntity<RoadDto> create(@RequestBody RoadDto roadDto) {
        return ResponseEntity.ok(roadService.save(roadDto));
    }

    @PutMapping("{part}")
    public ResponseEntity<RoadDto> update(@RequestBody RoadDto roadDto, @PathVariable int part) {
        return ResponseEntity.ok(roadService.update(roadDto, part));
    }

    @DeleteMapping("{roadId}")
    public ResponseEntity delete(@PathVariable Long roadId) {
        roadService.delete(roadId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<RoadProjection>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(roadService.getAll(requestParams));
    }

    @GetMapping("{id}")
    public ResponseEntity<RoadProjection> getById(@PathVariable Long id) {
        return ResponseEntity.ok(roadService.getById(id));
    }

    @GetMapping("{id}/income-cargos")
    public ResponseEntity<Page<RoadIncomeCargosProjection>> getAllIncomeCargoById(@PathVariable Long id, GetAllRequestParams requestParams) {
        return ResponseEntity.ok(roadService.getAllIncomeCargosById(id, requestParams));
    }

    @GetMapping("balance")
    public ResponseEntity<List<RoadWithBalanceResponse>> getRoadWithBalance() {
        return ResponseEntity.ok(roadService.getRoadWithBalance());
    }

    @PutMapping("{id}")
    public ResponseEntity closeRoad(@PathVariable Long id) {
        roadService.closeRoad(id);
        return ResponseEntity.ok().build();
    }
}
