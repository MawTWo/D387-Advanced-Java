package edu.wgu.d387_sample_code.time_zone;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TimeZoneConvert {

    public static List<String> convertToTimeZones(LocalDateTime presentationTime) {
        ZoneId eastern = ZoneId.of("America/New_York");
        ZoneId mountain = ZoneId.of("America/Denver");
        ZoneId utc = ZoneId.of("UTC");

        ZonedDateTime easternTime = ZonedDateTime.of(presentationTime, eastern);
        ZonedDateTime mountainTime = easternTime.withZoneSameInstant(mountain);
        ZonedDateTime utcTime = easternTime.withZoneSameInstant(utc);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");

        List<String> timeZoneStrings = new ArrayList<>();
        timeZoneStrings.add("ET: " + easternTime.format(formatter));
        timeZoneStrings.add(" MT: " + mountainTime.format(formatter));
        timeZoneStrings.add(" UTC: " + utcTime.format(formatter));

        return timeZoneStrings;
    }
}
