public enum GeoPoliticalZone {
    NORTH_CENTRAL("Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau"),
    NORTH_EAST("Adamawa", "Bauchi", "Borno","Gombe", "Taraba", "Yobe"),
    NORTH_WEST("Kaduna", "Kastina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara"),
    SOUTH_EAST("Abia", "Anambra", "Ebonyi", "Enugu", "Imo"),
    SOUTH_SOUTH("Akwa ibom", "Bayelsa","Cross River", "Delta", "Edo", "Rivers" ),
    SOUTH_WEST("Ekiti", "Lagos", "Osun", "Odun", "Ogun", "Oyo");

    private final String[] states;

    GeoPoliticalZone(String... states){
        this.states = states;
    }


}
