package ro.siemens.trainticketing.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.siemens.trainticketing.dto.RouteSearchResponse;
import ro.siemens.trainticketing.service.RouteSearchService;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteSearchController {

    private final RouteSearchService routeSearchService;

    @GetMapping("/search")
    public RouteSearchResponse searchRoute(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return routeSearchService.searchRoute(from, to);
    }
}