package ro.siemens.trainticketing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.siemens.trainticketing.dto.RouteSearchResponse;
import ro.siemens.trainticketing.exception.NotFoundException;
import ro.siemens.trainticketing.model.RouteStation;
import ro.siemens.trainticketing.model.Train;
import ro.siemens.trainticketing.repository.TrainRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteSearchService {

    private final TrainRepository trainRepository;

    public RouteSearchResponse searchRoute(String from, String to) {
        List<Train> trains = trainRepository.findAll();

        for (Train train : trains) {
            if (containsStationsInCorrectOrder(train, from, to)) {
                return RouteSearchResponse.builder()
                        .type("DIRECT")
                        .segments(List.of(createSegment(train, from, to)))
                        .message("Direct route found.")
                        .build();
            }
        }

        for (Train firstTrain : trains) {
            for (Train secondTrain : trains) {
                if (firstTrain.getId().equals(secondTrain.getId())) {
                    continue;
                }

                for (RouteStation firstRouteStation : firstTrain.getRoute().getStations()) {
                    String changeStation = firstRouteStation.getStation().getName();

                    boolean firstPartOk = containsStationsInCorrectOrder(firstTrain, from, changeStation);
                    boolean secondPartOk = containsStationsInCorrectOrder(secondTrain, changeStation, to);

                    if (firstPartOk && secondPartOk) {
                        return RouteSearchResponse.builder()
                                .type("CHANGEOVER")
                                .segments(List.of(
                                        createSegment(firstTrain, from, changeStation),
                                        createSegment(secondTrain, changeStation, to)
                                ))
                                .message("Route with one changeover found at " + changeStation + ".")
                                .build();
                    }
                }
            }
        }

        throw new NotFoundException("No possible route found between the selected stations.");
    }

    private boolean containsStationsInCorrectOrder(Train train, String from, String to) {
        List<RouteStation> routeStations = train.getRoute().getStations();

        int fromIndex = -1;
        int toIndex = -1;

        for (int i = 0; i < routeStations.size(); i++) {
            String stationName = routeStations.get(i).getStation().getName();

            if (stationName.equalsIgnoreCase(from)) {
                fromIndex = i;
            }

            if (stationName.equalsIgnoreCase(to)) {
                toIndex = i;
            }
        }

        return fromIndex != -1 && toIndex != -1 && fromIndex < toIndex;
    }

    private RouteSearchResponse.Segment createSegment(Train train, String from, String to) {
        return RouteSearchResponse.Segment.builder()
                .trainNumber(train.getTrainNumber())
                .from(from)
                .to(to)
                .departureTime(train.getDepartureTime())
                .arrivalTime(train.getArrivalTime())
                .build();
    }
}