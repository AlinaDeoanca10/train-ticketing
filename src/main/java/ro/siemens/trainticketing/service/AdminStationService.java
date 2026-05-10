package ro.siemens.trainticketing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.siemens.trainticketing.dto.StationRequest;
import ro.siemens.trainticketing.exception.NotFoundException;
import ro.siemens.trainticketing.model.Station;
import ro.siemens.trainticketing.repository.StationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminStationService {

    private final StationRepository stationRepository;

    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }

    public Station createStation(StationRequest request) {
        Station station = Station.builder()
                .name(request.getName())
                .build();

        return stationRepository.save(station);
    }

    public Station updateStation(Long stationId, StationRequest request) {
        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new NotFoundException("Station not found."));

        station.setName(request.getName());

        return stationRepository.save(station);
    }

    public void deleteStation(Long stationId) {
        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new NotFoundException("Station not found."));

        stationRepository.delete(station);
    }
}