package project.hw4.enums.payments;
import java.util.Random;


public class Payment {
    double amount;
    PaymentMethod method;
    String referenceNumber;


    public Payment(double amount, PaymentMethod method) {
        this.amount = amount;
        this.method = method;
        Random random = new Random();
        this.referenceNumber = "REF" + (100000 + random.nextInt(999999));

    }

    public void printPaymentDetails() {


        System.out.println("--------------------");
        System.out.println("Payment Summary: ");
        System.out.println("--------------------");
        System.out.println("Total Amount: "+this.amount);
        System.out.println("Payment Method: "+this.method);
        System.out.println("Reference Number: "+this.referenceNumber);
        System.out.println(" ");
        System.out.println("Thanks, see you later!");
}
}
