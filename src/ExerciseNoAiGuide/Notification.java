package ExerciseNoAiGuide;

abstract class Notification {
    private String message;
    private String recipient;
    private String date;
    private boolean sent;

    protected Notification (String message, String recipient, String date){
        this.message = message;
        this.recipient = recipient;
        this.date = date;
        sent = false;
    }

    public String getMessage() {
        return message;
    }
    public String getRecipient(){
        return recipient;
    }
    public String getDate(){
        return date;
    }
    public boolean isSent(){
        return sent;
    }

    protected void markSent(){
        sent = true;
    }

    public abstract void send();
}