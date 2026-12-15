public interface NotificationChannel {
        public void send(String message);

      default boolean isActive(){
          return true;
      }

}



