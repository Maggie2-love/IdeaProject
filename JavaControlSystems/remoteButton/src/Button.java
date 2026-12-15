public class Button {

        private final String[] states = {"Off", "Auto Off", "On", "Auto On"};
        private int currentIndex = 0;

        public void pressButton() {
            currentIndex = (currentIndex + 1) % states.length;
        }

        public String getCurrentState() {
            return states[currentIndex];
        }
    }



