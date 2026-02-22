package org.example;

public class EmailService implements NotificationService{
    String msg;

     public EmailService(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending email notification: " + message);
    }
}
