package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.TrailerRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.TrailerDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.TrailerMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TrailerService;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class TrailerServiceImpl implements TrailerService {

    private final TruckRepository truckRepository;
    private final TrailerRepository trailerRepository;
    private final TrailerMapper trailerMapper;

    @Override
    public TrailerDto create(TrailerDto trailerDto) throws DuplicateException {

        var trailer = trailerMapper.trailerDtoToTrailer(trailerDto);
        var truck = truckRepository.getById(trailerDto.getTruckId());
        trailer.setTruck(truck);
        try {
            trailerRepository.save(trailer);
            return trailerMapper.trailerToTrailerDto(trailer);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, trailerDto.getNumber(), null);
        }
    }

    @Override
    public Optional<TrailerDto> update(Long id, TrailerDto trailerDto) throws DuplicateException {
        var truck = truckRepository.getById(trailerDto.getTruckId());
        try {
            return trailerRepository.findById(id).map(trailer -> {
                trailer.apply(trailerDto);
                trailer.setTruck(truck);
                return trailerMapper.trailerToTrailerDto(trailerRepository.save(trailer));
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, trailerDto.getNumber(), null);
        }
    }

    @Override
    public Optional<TrailerDto> getById(Long id) {
        return trailerRepository.findById(id).map(trailerMapper::trailerToTrailerDto);
    }

    @Override
    public void delete(Long id) {
        trailerRepository.deleteById(id);
    }

    @Override
    public Page<TrailerDto> getAll(GetAllRequestParams requestParams) {
        var trailers = trailerRepository.findAll(requestParams.page());
        return trailers.map(trailerMapper::trailerToTrailerDto);
    }
}
