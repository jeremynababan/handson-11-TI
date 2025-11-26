package latihan5_dip.bad;

public class PaymentService {

    private final CardValidator cardValidator;
    private final FraudDetector fraudDetector;
    private final PaymentGateway paymentGateway;
    private final TransactionLogger transactionLogger;
    private final NotificationSender notificationSender;

    public PaymentService() {
        this.cardValidator = new CardValidator();
        this.fraudDetector = new FraudDetector();
        this.paymentGateway = new PaymentGateway();
        this.transactionLogger = new TransactionLogger();
        this.notificationSender = new NotificationSender();
    }

    public void processPayment(String cardNumber, double amount, String email) {

        if (!cardValidator.validate(cardNumber)) {
            System.out.println("Payment failed: invalid card");
            return;
        }

        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("Payment failed: fraud detected");
            return;
        }

        String transactionId = paymentGateway.charge(cardNumber, amount);
        transactionLogger.log(transactionId, amount, "SUCCESS");

        notificationSender.sendNotification(email, "Payment Successful");
    }
}
