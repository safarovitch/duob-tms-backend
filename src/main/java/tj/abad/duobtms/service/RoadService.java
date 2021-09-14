package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface RoadService {
    RoadDto save(RoadDto dto);

    RoadDto update(RoadDto dto);

    void delete(Long roadId);

    Page<RoadDto> getAll(GetAllRequestParams requestParams);
}
