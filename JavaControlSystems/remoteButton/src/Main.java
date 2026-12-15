public class Main {
    public static void main(String[] args) {

        Button button = new Button();
        System.out.println("Press start: " + button.getCurrentState());

        for(int index = 1; index <= 5; index++){
                button.pressButton();

                System.out.println("Press " + index + ":" + button.getCurrentState());
            }
    }

}


