public class AppSender implements MessageSender  {
    @Override
    public String notifyUser(String message){
        return "AppSender: " + message;
    }
}
