package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.response.RoadProjection;

public interface RoadService {
    RoadDto save(RoadDto dto);

    RoadDto update(RoadDto dto, int part);

    void delete(Long roadId);

    Page<RoadProjection> getAll(GetAllRequestParams requestParams);

    RoadProjection getById(Long id);

    Page<RoadIncomeCargosProjection> getAllIncomeCargosById(Long id, GetAllRequestParams requestParams);
}
