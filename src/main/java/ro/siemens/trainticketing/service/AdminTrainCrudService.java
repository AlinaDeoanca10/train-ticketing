package ro.siemens.trainticketing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.siemens.trainticketing.dto.TrainAdminResponse;
import ro.siemens.trainticketing.dto.TrainRequest;
import ro.siemens.trainticketing.exception.NotFoundException;
import ro.siemens.trainticketing.model.Route;
import ro.siemens.trainticketing.model.Train;
import ro.siemens.trainticketing.repository.RouteRepository;
import ro.siemens.trainticketing.repository.TrainRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminTrainCrudService {

    private final TrainRepository trainRepository;
    private final RouteRepository routeRepository;

    public List<TrainAdminResponse> getAllTrains() {
        return trainRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TrainAdminResponse createTrain(TrainRequest request) {
        Route route = routeRepository.findById(request.getRouteId())
                .orElseThrow(() -> new NotFoundException("Route not found."));

        Train train = Train.builder()
                .trainNumber(request.getTrainNumber())
                .capacity(request.getCapacity())
                .route(route)
                .departureTime(request.getDepartureTime())
                .arrivalTime(request.getArrivalTime())
                .delayed(false)
                .delayMinutes(0)
                .build();

        Train savedTrain = trainRepository.save(train);

        return toResponse(savedTrain);
    }

    public TrainAdminResponse updateTrain(Long trainId, TrainRequest request) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new NotFoundException("Train not found."));

        Route route = routeRepository.findById(request.getRouteId())
                .orElseThrow(() -> new NotFoundException("Route not found."));

        train.setTrainNumber(request.getTrainNumber());
        train.setCapacity(request.getCapacity());
        train.setRoute(route);
        train.setDepartureTime(request.getDepartureTime());
        train.setArrivalTime(request.getArrivalTime());

        Train savedTrain = trainRepository.save(train);

        return toResponse(savedTrain);
    }

    public void deleteTrain(Long trainId) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new NotFoundException("Train not found."));

        trainRepository.delete(train);
    }

    private TrainAdminResponse toResponse(Train train) {
        return TrainAdminResponse.builder()
                .id(train.getId())
                .trainNumber(train.getTrainNumber())
                .capacity(train.getCapacity())
                .routeId(train.getRoute().getId())
                .routeName(train.getRoute().getName())
                .departureTime(train.getDepartureTime())
                .arrivalTime(train.getArrivalTime())
                .delayed(train.isDelayed())
                .delayMinutes(train.getDelayMinutes())
                .build();
    }
}