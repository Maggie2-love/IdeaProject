
    public class AirConditioner {

        private boolean on;
        private int temperature = 16;

        public void turnOn() {
            on = true;
        }

        public void turnOff() {
            on = false;
        }

        public boolean isOn() {
            return on;
        }

        public int getTemperature() {
            return temperature;
        }

        public void increaseTemperature() {
            if (on && temperature < 30) {
                temperature++;
            }
        }

        public void decreaseTemperature() {
            if (on && temperature > 16) {
                temperature--;
            }
        }
    }