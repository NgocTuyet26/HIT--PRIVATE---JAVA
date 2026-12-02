public class EmailSender implements MessageSender  {
    @Override
    public String notifyUser( String message ){
        return "Message: " + message;
    }
}
