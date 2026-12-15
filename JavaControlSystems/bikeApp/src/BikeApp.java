public class BikeApp {
    public boolean isOn = false;
    private int speed = 0;


    public void turnedOn() {

        isOn = true;
    }

    public boolean isOn() {

        return isOn;
    }

    public void turnedOff() {
        isOn = false;
    }

    public void accelerate() {
        if (isOn){
            if (speed<20) {
                speed++;
            }else if (speed<=30) {
                speed += 2;
            }else if(speed<=40) {
                speed += 3;
            }else{
                speed+=4;

            }
        }
    }

    public int getSpeed() {

        return speed;
    }


    public void decelerate() {
        if(isOn && speed> 1){
            speed--;
        }
    }
}
