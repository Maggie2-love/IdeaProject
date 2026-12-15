import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NotificationChannelTest {

    @Test
    public void testNotificationChannelIsActive() {
        NotificationChannel channels = new Sms();
        assertTrue(channels.isActive());
    }
}


