import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeAppTest {
    BikeApp bike = new BikeApp();
    @Test
    public void testThatBikeCanBeTurnOn(){
    bike.turnedOn();
    assertTrue(bike.isOn());
    }
    @Test
    public void testThatBikeCanBeTurnedOff(){
        bike.turnedOn();
        bike.turnedOff();
        assertFalse(bike.isOn());

    }
    @Test
    public void testThatBikeCanAccelerate(){
        bike.turnedOn();
        bike.accelerate();
        assertEquals(1, bike.getSpeed());
    }
    @Test
    public void testThatBikeAcceleratesInGearOne(){
        bike.turnedOn();
     for(int count = 0; count < 20; count++) {
     bike.accelerate();
     }
     assertEquals(20, bike.getSpeed());
    }
    @Test
    public void testThatBikeAcceleratesInGearTwo(){
        bike.turnedOn();
        for(int count = 0; count<20; count++){
            bike.accelerate();
        }
        bike.accelerate();
        assertEquals(22, bike.getSpeed());
    }
    @Test
    public void testThatBikeCanDecelerate(){
        bike.turnedOn();
        bike.accelerate();
        bike.decelerate();
        assertEquals(1, bike.getSpeed());
    }
}