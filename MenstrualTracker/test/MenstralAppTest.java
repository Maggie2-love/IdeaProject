import org.junit.jupiter.api.Test;

public class MenstralAppTest<LocalDate> {
@Test 
    public void testCalculateNextPeriod(){
    LocalDate LastPeriod = LocalDate.of(2026, 11, 1);
    LocalDate expected = LocalDate.of(2016, 11, 29);
    LocalDate actual = MenstrualTracker.calculateNextPeriod(lastPeriod, 28)
}

}
