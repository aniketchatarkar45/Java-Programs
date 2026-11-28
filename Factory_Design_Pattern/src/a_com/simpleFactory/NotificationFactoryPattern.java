package a_com.simpleFactory;

//Step 1 — Interface (Return Type)
 interface Notification {
 void sendNotification(String message);
 String getType();
}

//Step 2 — Concrete Classes
class EmailNotification implements Notification {
 private String email;

 EmailNotification(String email) {
     this.email = email;
 }

 @Override
 public void sendNotification(String message) {
     System.out.println("Sending EMAIL to " + email);
     System.out.println("Message: " + message);
 }

 @Override
 public String getType() { return "EMAIL"; }
}

class SMSNotification implements Notification {
 private String phone;

 SMSNotification(String phone) {
     this.phone = phone;
 }

 @Override
 public void sendNotification(String message) {
     System.out.println("Sending SMS to " + phone);
     System.out.println("Message: " + message);
 }

 @Override
 public String getType() { return "SMS"; }
}

class PushNotification implements Notification {
 private String deviceId;

 PushNotification(String deviceId) {
     this.deviceId = deviceId;
 }

 @Override
 public void sendNotification(String message) {
     System.out.println("Sending PUSH to device: " + deviceId);
     System.out.println("Message: " + message);
 }

 @Override
 public String getType() { return "PUSH"; }
}

//Step 3 — Simple Factory
class NotificationFactory {

 // return type = Interface ✅
 public static Notification createNotification(String type,
                                               String target) {
     switch (type.toUpperCase()) {
         case "EMAIL" : return new EmailNotification(target);
         case "SMS"   : return new SMSNotification(target);
         case "PUSH"  : return new PushNotification(target);
         default: throw new IllegalArgumentException(
                       "Unknown notification: " + type);
     }
 }
}

//Step 4 — Client
public class NotificationFactoryPattern {
 public static void main(String[] args) {

     // return type = Notification (Interface) ✅
     Notification n1 = NotificationFactory
                         .createNotification("EMAIL", "alice@gmail.com");
     n1.sendNotification("Your order is confirmed!");

     Notification n2 = NotificationFactory
                         .createNotification("SMS", "+91-9876543210");
     n2.sendNotification("OTP is 4521");

     Notification n3 = NotificationFactory
                         .createNotification("PUSH", "device-xyz-123");
     n3.sendNotification("You have a new message!");
 }
}