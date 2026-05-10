package ro.siemens.trainticketing.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.siemens.trainticketing.dto.BookingAdminResponse;
import ro.siemens.trainticketing.dto.DelayRequest;
import ro.siemens.trainticketing.service.AdminTrainService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/trains")
@RequiredArgsConstructor
public class AdminTrainController {

    private final AdminTrainService adminTrainService;

    @GetMapping("/{trainId}/bookings")
    public List<BookingAdminResponse> getBookingsForTrain(@PathVariable Long trainId) {
        return adminTrainService.getBookingsForTrain(trainId);
    }

    @PostMapping("/{trainId}/delay")
    public Map<String, String> markTrainAsDelayed(
            @PathVariable Long trainId,
            @Valid @RequestBody DelayRequest request
    ) {
        return adminTrainService.markTrainAsDelayed(trainId, request);
    }
}