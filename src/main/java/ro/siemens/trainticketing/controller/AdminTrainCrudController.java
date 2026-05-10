package ro.siemens.trainticketing.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.siemens.trainticketing.dto.TrainAdminResponse;
import ro.siemens.trainticketing.dto.TrainRequest;
import ro.siemens.trainticketing.service.AdminTrainCrudService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/trains")
@RequiredArgsConstructor
public class AdminTrainCrudController {

    private final AdminTrainCrudService adminTrainCrudService;

    @GetMapping
    public List<TrainAdminResponse> getAllTrains() {
        return adminTrainCrudService.getAllTrains();
    }

    @PostMapping
    public TrainAdminResponse createTrain(@Valid @RequestBody TrainRequest request) {
        return adminTrainCrudService.createTrain(request);
    }

    @PutMapping("/{trainId}")
    public TrainAdminResponse updateTrain(
            @PathVariable Long trainId,
            @Valid @RequestBody TrainRequest request
    ) {
        return adminTrainCrudService.updateTrain(trainId, request);
    }

    @DeleteMapping("/{trainId}")
    public Map<String, String> deleteTrain(@PathVariable Long trainId) {
        adminTrainCrudService.deleteTrain(trainId);
        return Map.of("message", "Train deleted successfully.");
    }
}