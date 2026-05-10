package ro.siemens.trainticketing.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DelayRequest {

    @Min(1)
    private int delayMinutes;
}