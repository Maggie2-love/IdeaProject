import java.time.LocalDate;

public class MenstrualTracker {
    private PeriodRecord latestRecord;


    public void recordPeriod(LocalDate startDate, int periodLength, int cycleLength) {
        if (periodLength <= 0) {
            throw new IllegalArgumentException("Period length must be greater than 0.");
        }
        latestRecord = new PeriodRecord(startDate, periodLength, cycleLength);
    }

    public  PeriodRecord getLatestRecord() {
    return latestRecord;
    }

    public LocalDate predictNextPeriodDate() {
        return latestRecord.getStartedDate().plusDays(28);
    }

    public LocalDate predictPeriodEndDate() {
        return latestRecord.getStartedDate().plusDays(latestRecord.getPeriodLength() - 1);
    }

    public LocalDate predictOvulationDate() {
        return predictNextPeriodDate().minusDays(14);

    }

    public LocalDate predictFertileWindowStartDate() {
        return predictOvulationDate().minusDays(5);
    }

    public LocalDate predictFertileWindowEndDate() {
        return predictFertileWindowStartDate().plusDays(6);
    }

    public class PeriodRecord {

    private LocalDate startedDate;
    private int periodLength;
    private int cycleLength;


    public PeriodRecord(LocalDate startedDate, int periodLength, int cycleLength){
    this.startedDate = startedDate;
    this.periodLength = periodLength;
    this.cycleLength = cycleLength;

    }
    public LocalDate getStartedDate(){
    return startedDate;
    }
    public int getPeriodLength(){
    return periodLength;
    }
    public int getCycleLength(){
    return cycleLength;
    }
    }
}





