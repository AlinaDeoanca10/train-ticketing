package ro.siemens.trainticketing.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.siemens.trainticketing.dto.StationRequest;
import ro.siemens.trainticketing.model.Station;
import ro.siemens.trainticketing.service.AdminStationService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/stations")
@RequiredArgsConstructor
public class AdminStationController {

    private final AdminStationService adminStationService;

    @GetMapping
    public List<Station> getAllStations() {
        return adminStationService.getAllStations();
    }

    @PostMapping
    public Station createStation(@Valid @RequestBody StationRequest request) {
        return adminStationService.createStation(request);
    }

    @PutMapping("/{stationId}")
    public Station updateStation(
            @PathVariable Long stationId,
            @Valid @RequestBody StationRequest request
    ) {
        return adminStationService.updateStation(stationId, request);
    }

    @DeleteMapping("/{stationId}")
    public Map<String, String> deleteStation(@PathVariable Long stationId) {
        adminStationService.deleteStation(stationId);
        return Map.of("message", "Station deleted successfully.");
    }
}