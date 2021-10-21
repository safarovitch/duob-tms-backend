package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.projection.TruckProjection;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.TruckForRoadResponse;
import tj.abad.duobtms.response.TruckResponse;
import tj.abad.duobtms.service.TruckService;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/trucks")
public class TruckController {

    private final TruckService truckService;

    @PostMapping("")
    public ResponseEntity create(@RequestBody TruckDto truckDto) throws Exception {
        var truck = truckService.create(truckDto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(truck.getId())
                .toUri();

        return ResponseEntity.created(location).body(truck);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody TruckDto truckDto) throws Exception {
        var truck = truckService.update(id, truckDto);
        return ResponseEntity.ok(truck);
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        var truck = truckService.getById(id);
        return ResponseEntity.of(truck);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) throws ConflictToDeleteException {
        truckService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<TruckResponse>> getAll(GetAllRequestParams requestParams) {
        var trucks = truckService.getAll(requestParams);
        return ResponseEntity.ok(trucks);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TruckProjection>> getAll() {
        var trucks = truckService.getAll();
        return ResponseEntity.ok(trucks);
    }

    @GetMapping("/active")
    public ResponseEntity<List<TruckForRoadResponse>> getAllActiveTrucks() {
        var trucks = truckService.getAllActiveTrucks();
        return ResponseEntity.ok(trucks);
    }
}
