
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MenstrualTrackerTest {

    MenstrualTracker tracker = new MenstrualTracker();
    @Test
    public void testRecordFirstDayOfPeriod(){
        LocalDate date= LocalDate.of(2026, 11,1);
        tracker.recordPeriod(date, 5, 28);
        assertEquals(date, tracker.getLatestRecord().getStartedDate());

    }
    @Test
    public void testRecordPeriodLength(){
        LocalDate date = LocalDate.of(2026,11,1);
        tracker.recordPeriod(date, 5, 28);
        assertEquals(5, tracker.getLatestRecord().getPeriodLength());
    }
    @Test
    public void testRecordCycleLength(){
        LocalDate date = LocalDate.of(2026,11,1);
        tracker.recordPeriod(date, 5, 28);
        assertEquals(28, tracker.getLatestRecord().getCycleLength());
    }
    @Test
    public void testThatPredictNextPeriodDate(){
        LocalDate date =LocalDate.of(2026, 11, 1);
        tracker.recordPeriod(date, 5, 28);
        LocalDate expected = LocalDate.of(2026, 11, 29);
        assertEquals(expected, tracker.predictNextPeriodDate());
    }
    @Test
    public void testThatPredictPeriodEndDate(){
        LocalDate date =LocalDate.of(2026, 11, 1);
        tracker.recordPeriod(date, 5, 28);
        LocalDate expected = LocalDate.of(2026, 11, 5);
        assertEquals(expected, tracker.predictPeriodEndDate());

}
    @Test
    public void testThatPredictOvulationDate(){
        LocalDate date =LocalDate.of(2026, 11, 1);
        tracker.recordPeriod(date, 5, 28);
        LocalDate expected = LocalDate.of(2026, 11, 15);
        assertEquals(expected, tracker.predictOvulationDate());

    }
    @Test
    public void testThatPredictFertileWindowStartDate() {
        LocalDate date = LocalDate.of(2026, 11, 1);
        tracker.recordPeriod(date, 5, 28);
        LocalDate expected = LocalDate.of(2026, 11, 10);
        assertEquals(expected, tracker.predictFertileWindowStartDate());
    }
    @Test
    public void testThatPredictFertileWindowEndDate() {
        LocalDate date = LocalDate.of(2026, 11, 1);
        tracker.recordPeriod(date, 5, 28);
        LocalDate expected = LocalDate.of(2026, 11, 16);
        assertEquals(expected, tracker.predictFertileWindowEndDate());
    }
    @Test
    public void testThatRejectNegativePeriodLength() {
        LocalDate date = LocalDate.of(2026, 11, 1);
        assertThrows(IllegalArgumentException.class, () -> {
            tracker.recordPeriod(date, -5, 28);
    });
    }



    }
