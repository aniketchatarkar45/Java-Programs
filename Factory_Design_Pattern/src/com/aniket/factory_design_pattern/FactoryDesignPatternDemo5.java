package com.aniket.factory_design_pattern;

public class FactoryDesignPatternDemo5 {

    public static void main(String[] args) {

        String type = IO.readln("Enter Type: ");
        String msg = IO.readln("Enter Message: ");

        Notification notification = NotificationFactory.getNotification(type);
        // Loose Coupling: main() depends only on Notification interface.

        if(notification != null) {

            notification.send(msg);
            // Runtime Polymorphism: appropriate send() method is called.

        } else {

            IO.println("Invalid notification type");
            System.exit(0);
        }
    }
}


class NotificationFactory
{
    public static Notification getNotification(String type)
    {
        if(type.equalsIgnoreCase("email"))
        {
            return new EmailNotification();
            // Factory creates EmailNotification object.
        }

        if(type.equalsIgnoreCase("sms"))
        {
            return new SMSNotification();
            // Factory creates SMSNotification object.
        }

        return null;
    }
}


interface Notification
{
    void send(String message);
}


class EmailNotification implements Notification
{
    @Override
    public void send(String message)
    {
        IO.println("Email Sent: " + message);
    }
}

class SMSNotification implements Notification
{
    @Override
    public void send(String message)
    {
        IO.println("SMS Sent: " + message);
    }
}