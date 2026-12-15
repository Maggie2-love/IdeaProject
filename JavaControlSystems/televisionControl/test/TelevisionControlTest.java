import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TelevisionControlTest {
    TelevisionControl television = new TelevisionControl();

    @Test
    public void testThatTelevisionCanBeTurnedOn() {
        television.turnedOn();
        assertTrue(television.isOn());
    }

    @Test
    public void testThatTelevisionCanBeTurnedOff() {
        television.turnedOn();
        television.turnedOff();
        assertFalse(television.isOn());
    }

    @Test
    public void testThatTelevisionVolumeCanIncrease() {
        television.turnedOn();
        television.increaseVolume();
        assertEquals(1, television.getVolume());
    }

    @Test
    public void testThatTelevisionVolumeCanDecrease() {
        television.turnedOn();
        television.increaseVolume();
        television.increaseVolume();
        television.decreaseVolume();
        assertEquals(1, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotIncreaseWhenTelevisionIsOff() {
        television.increaseVolume();
        assertEquals(0, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotDecreaseBelowZero() {
        television.turnedOn();
        television.decreaseVolume();
        assertEquals(0, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotIncreaseBeyond100() {
        television.turnedOn();
        for (int count = 0; count < 105; count++) television.increaseVolume();
        assertEquals(100, television.getVolume());
    }

    @Test
    public void testThatTelevisionChannelCanChange() {
        television.turnedOn();
        television.changeChannel(5);
        assertEquals(5, television.getChannel());
    }

    @Test
    public void testThatChannelCannotChangeWhenTelevisionIsOff() {
        television.changeChannel(5);
        assertEquals(1, television.getChannel());
    }

    @Test
    public void testThatTelevisionCanBeMuted() {
        television.turnedOn();
        television.mute();
        assertTrue(television.isMuted());
    }

    @Test
    public void testThatTelevisionCanBeUnmuted() {
        television.turnedOn();
        television.mute();
        television.unmute();
        assertFalse(television.isMuted());
    }

    @Test
    public void testThatTelevisionCannotBeMutedWhenOff() {
        television.mute();
        assertFalse(television.isMuted());
    }
}
