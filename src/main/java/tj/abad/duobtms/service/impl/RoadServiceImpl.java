package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.mapper.RoadMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.RoadService;

@Service
@RequiredArgsConstructor
public class RoadServiceImpl implements RoadService {
    @Autowired
    RoadMapper roadMapper;
    @Autowired
    RoadRepository roadRepository;


    @Override
    public RoadDto save(RoadDto dto) {
        var road = roadMapper.roadDtoToRoad(dto);
        return roadMapper.roadToRoadDto(roadRepository.save(road));
    }

    @Override
    public RoadDto update(RoadDto dto) {
        var road = roadMapper.apply(dto);
        return roadMapper.roadToRoadDto(roadRepository.save(road));
    }

    @Override
    public void delete(Long roadId) {
        roadRepository.deleteById(roadId);
    }

    @Override
    public Page<RoadDto> getAll(GetAllRequestParams requestParams) {
        return null;
    }
}
