
public class MusicPlayer {

    private boolean on;
    private boolean bluetoothOn;
    private boolean playing;
    private boolean paused;
    private int volume;

    public void turnOn() {
        on = true;
    }

    public void turnOff() {
        on = false;
        bluetoothOn = false;
        playing = false;
        paused = false;
        volume = 0;
    }

    public boolean isOn() {
        return on;
    }

    public void increaseVolume() {
        if (on) {
            volume++;
        }
    }

    public void decreaseVolume() {
        if (on && volume > 0) {
            volume--;
        }
    }

    public int getVolume() {
        return volume;
    }

    public void turnOnBluetooth() {
        if (on) {
            bluetoothOn = true;
        }
    }

    public void turnOffBluetooth() {
        bluetoothOn = false;
    }

    public boolean isBluetoothOn() {
        return bluetoothOn;
    }

    public void play() {
        if (on) {
            playing = true;
            paused = false;
        }
    }

    public void pause() {
        if (on && playing) {
            playing = false;
            paused = true;
        }
    }

    public void stop() {
        if (on) {
            playing = false;
            paused = false;
        }
    }

    public boolean isPlaying() {
        return playing;
    }

    public boolean isPaused() {
        return paused;
    }
}
