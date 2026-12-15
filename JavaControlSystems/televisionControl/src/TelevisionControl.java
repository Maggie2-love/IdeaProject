public class TelevisionControl {
    private boolean on;
    private int volume;
    private int channel = 1;
    private boolean muted;

    public void turnedOn() { on = true; }
    public void turnedOff() { on = false; }
    public boolean isOn() { return on; }
    public int getVolume() { return volume; }
    public int getChannel() { return channel; }
    public boolean isMuted() { return muted; }

    public void increaseVolume() {
        if (on && volume < 100) volume++;
    }
    public void decreaseVolume() {
        if (on && volume > 0) volume--;
    }
    public void changeChannel(int newChannel) {
        if (on && newChannel >= 1) channel = newChannel;
    }
    public void mute() {
        if (on) muted = true;
    }
    public void unmute() {
        if (on) muted = false;
    }
}
