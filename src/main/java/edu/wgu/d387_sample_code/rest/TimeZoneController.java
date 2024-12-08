package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.time_zone.TimeZoneConvert;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class TimeZoneController {

    @GetMapping("/presentation")
    public List<String> getPresentationTime() {
        LocalDateTime presentationTime = LocalDateTime.of(2024, 12, 20, 10, 0);
        return TimeZoneConvert.convertToTimeZones(presentationTime);
    }
}
