public class SmsSender implements MessageSender  {
    @Override
    public String notifyUser(String id){
        return "ID: " + id ;
    }
}
