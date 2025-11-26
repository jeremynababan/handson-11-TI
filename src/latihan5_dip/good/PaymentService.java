package latihan5_dip.good;

public class PaymentService {

    private final CardValidator validator;
    private final FraudDetector fraudDetector;
    private final PaymentGateway gateway;
    private final TransactionLogger logger;
    private final NotificationSender notifier;

    public PaymentService(
            CardValidator validator,
            FraudDetector fraudDetector,
            PaymentGateway gateway,
            TransactionLogger logger,
            NotificationSender notifier
    ) {
        this.validator = validator;
        this.fraudDetector = fraudDetector;
        this.gateway = gateway;
        this.logger = logger;
        this.notifier = notifier;
    }

    public void processPayment(String cardNumber, double amount, String email) {

        if (!validator.validate(cardNumber)) {
            System.out.println("Payment failed: invalid card");
            return;
        }

        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("Payment failed: fraud detected");
            return;
        }

        String transactionId = gateway.charge(cardNumber, amount);
        logger.log(transactionId, amount, "SUCCESS");

        notifier.sendNotification(email, String.valueOf(amount));
    }
}
