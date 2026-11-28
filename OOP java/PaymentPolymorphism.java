class Payment{
    void pay(double amount){
        System.out.println("Generic payment: " + amount);
    }
}

class CardPayment extends Payment{
    @Override 
    void pay(double amount){
        System.out.println("Paid by card: " +amount);
    }
}

class UPiPayment extends Payment{
    @Override 
    void pay(double amount){
        System.out.println("Paid by UPI: " +amount);
    }
}

public class PaymentPolymorphism {
    public static void main(String[] args) {
        Payment payment = new CardPayment();
        payment.pay(1500);

        payment = new UPiPayment();
        payment.pay(750);
        }

}
