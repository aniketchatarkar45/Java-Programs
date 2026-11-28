package a_com.simpleFactory;

//Interface — Return Type
interface Payment {
 void pay(double amount);
 boolean validate();
}

//Concrete Classes
class CreditCardPayment implements Payment {
 private String cardNumber;

 CreditCardPayment(String cardNumber) {
     this.cardNumber = cardNumber;
 }

 @Override
 public void pay(double amount) {
     System.out.println("Paid ₹" + amount + " via Credit Card: "
                        + cardNumber);
 }

 @Override
 public boolean validate() {
     return cardNumber != null && cardNumber.length() == 16;
 }
}

class UPIPayment implements Payment {
 private String upiId;

 UPIPayment(String upiId) {
     this.upiId = upiId;
 }

 @Override
 public void pay(double amount) {
     System.out.println("Paid ₹" + amount + " via UPI: " + upiId);
 }

 @Override
 public boolean validate() {
     return upiId != null && upiId.contains("@");
 }
}

class NetBankingPayment implements Payment {
 private String bankCode;

 NetBankingPayment(String bankCode) {
     this.bankCode = bankCode;
 }

 @Override
 public void pay(double amount) {
     System.out.println("Paid ₹" + amount
                        + " via NetBanking: " + bankCode);
 }

 @Override
 public boolean validate() {
     return bankCode != null && !bankCode.isEmpty();
 }
}

//Simple Factory
class PaymentFactory {

 // return type = Payment Interface ✅
 public static Payment createPayment(String type, String details) {
     switch (type.toUpperCase()) {
         case "CREDIT" : return new CreditCardPayment(details);
         case "UPI"    : return new UPIPayment(details);
         case "NET"    : return new NetBankingPayment(details);
         default: throw new IllegalArgumentException(
                       "Unknown payment: " + type);
     }
 }
}

//Client
public class PaymentApp {
 public static void main(String[] args) {

     Payment p1 = PaymentFactory.createPayment("UPI", "alice@paytm");
     if (p1.validate()) {
         p1.pay(1500.00);
     }

     Payment p2 = PaymentFactory.createPayment("CREDIT",
                                                "1234567890123456");
     if (p2.validate()) {
         p2.pay(5000.00);
     }

     Payment p3 = PaymentFactory.createPayment("NET", "HDFC001");
     if (p3.validate()) {
         p3.pay(2500.00);
     }
 }
}