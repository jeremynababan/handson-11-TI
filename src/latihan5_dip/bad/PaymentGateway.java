package latihan5_dip.bad;

public class PaymentGateway {
    public String charge(String cardNumber, double amount) {
        System.out.println("[PaymentGateway] Charging " + amount + " to card: " + cardNumber);
        String transactionId = "TXN-12345";
        System.out.println("[PaymentGateway] Payment successful - Transaction ID: " + transactionId);
        return transactionId;
    }
}
