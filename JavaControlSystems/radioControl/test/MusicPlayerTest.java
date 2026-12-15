import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MusicPlayerTest {

    @Test
    public void testThatMusicPlayerCanBeTurnedOn() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        assertTrue(music.isOn());
    }

    @Test
    public void testThatMusicPlayerCanBeTurnedOff() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.turnOff();
        assertFalse(music.isOn());
    }

    @Test
    public void testThatMusicPlayerCanIncreaseVolume() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.increaseVolume();
        music.increaseVolume();
        assertEquals(2, music.getVolume());
    }

    @Test
    public void testThatMusicPlayerCanDecreaseVolume() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.increaseVolume();
        music.increaseVolume();
        music.decreaseVolume();
        assertEquals(1, music.getVolume());
    }

    @Test
    public void testThatVolumeCannotIncreaseWhenOff() {
        MusicPlayer music = new MusicPlayer();
        music.increaseVolume();
        assertFalse(music.isOn());
        assertEquals(0, music.getVolume());
    }

    @Test
    public void testThatVolumeCannotDecreaseWhenOff() {
        MusicPlayer music = new MusicPlayer();
        music.decreaseVolume();
        assertFalse(music.isOn());
        assertEquals(0, music.getVolume());
    }

    @Test
    public void testThatBluetoothCanBeTurnedOn() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.turnOnBluetooth();
        assertTrue(music.isBluetoothOn());
    }

    @Test
    public void testThatBluetoothCanBeTurnedOff() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.turnOnBluetooth();
        music.turnOffBluetooth();
        assertFalse(music.isBluetoothOn());
    }

    @Test
    public void testThatMusicPlayerCanPlayMusic() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.play();
        assertTrue(music.isPlaying());
    }

    @Test
    public void testThatMusicPlayerCanPauseMusic() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.play();
        music.pause();
        assertTrue(music.isPaused());
    }

    @Test
    public void testThatMusicPlayerCanStopMusic() {
        MusicPlayer music = new MusicPlayer();
        music.turnOn();
        music.play();
        music.stop();
        assertFalse(music.isPlaying());
        assertFalse(music.isPaused());
    }

    @Test
    public void testThatMusicCannotPlayWhenOff() {
        MusicPlayer music = new MusicPlayer();
        music.play();
        assertFalse(music.isPlaying());
        assertFalse(music.isOn());
    }
}
