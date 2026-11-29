import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Uses Java's built-in Date and Time API to find a person's
 * local time and check if it is a good time to call them.
 */

public class TimeZoneCalc {

    private static int startHour = 9;
    private static int endHour = 21;

    public static void setAvailabilityHours(int start, int end) {
        startHour = start;
        endHour = end;
    }

    public static String getLocalTime(Person person) {
        ZoneId zoneId = ZoneId.of(person.getTimeZone());
        ZonedDateTime zonedDateTime = ZonedDateTime.now(zoneId);
        //diff time zones in diff dates
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return zonedDateTime.format(formatter);
    }

    public static boolean isAvailable(Person person) {
            // Simplified availability check
            ZoneId zoneId = ZoneId.of(person.getTimeZone());
            ZonedDateTime zonedDateTime = ZonedDateTime.now(zoneId);
            
            int hour = zonedDateTime.getHour();

            //assume 9am to 9pm is a good time to call
            if (hour >= startHour && hour < endHour) {
                return true;
            } else {
                return false;
            }
        }

}



