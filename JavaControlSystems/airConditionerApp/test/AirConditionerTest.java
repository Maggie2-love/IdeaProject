
    import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AirConditionerTest {

    @Test
    public void testThatAcCanBeTurnedOn() {
        AirConditioner ac = new AirConditioner();
        ac.turnOn();
        assertTrue(ac.isOn());
    }

    @Test
    public void testThatAcCanBeTurnedOff() {
        AirConditioner ac = new AirConditioner();
        ac.turnOn();
        ac.turnOff();
        assertFalse(ac.isOn());
    }

    @Test
    public void testThatAcTemperatureCanIncrease() {
        AirConditioner ac = new AirConditioner();
        ac.turnOn();
        ac.increaseTemperature();
        assertEquals(17, ac.getTemperature());
    }

    @Test
    public void testThatAcTemperatureCanDecrease() {
        AirConditioner ac = new AirConditioner();
        ac.turnOn();
        ac.increaseTemperature();
        ac.decreaseTemperature();
        assertEquals(16, ac.getTemperature());
    }

    @Test
    public void testThatAcTemperatureCannotExceed30() {
        AirConditioner ac = new AirConditioner();
        ac.turnOn();

        for (int count = 0; count < 20; count++) {
            ac.increaseTemperature();
        }

        assertEquals(30, ac.getTemperature());
    }

    @Test
    public void testThatAcTemperatureCannotGoBelow16() {
        AirConditioner ac = new AirConditioner();
        ac.turnOn();
        ac.decreaseTemperature();
        assertEquals(16, ac.getTemperature());
    }
}

