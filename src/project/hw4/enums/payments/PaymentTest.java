package project.hw4.enums.payments;



public class PaymentTest {
    public static void main(String[] args) {
        Payment Ahmad = new Payment(1459.4, PaymentMethod.CREDIT_CARD);
        Payment Jlaa = new Payment(345.6, PaymentMethod.CASH);
        Payment Shlomo = new Payment(36.5, PaymentMethod.BANK_TRANSFER);

       Ahmad.printPaymentDetails();
       Jlaa.printPaymentDetails();
       Shlomo.printPaymentDetails();

    }
}
