package latihan5_dip;

import latihan5_dip.good.*;

public class DIPPractice {
    public static void main(String[] args) {

        System.out.println("======================================================");
        System.out.println("      LATIHAN 5 — DEPENDENCY INVERSION PRINCIPLE      ");
        System.out.println("======================================================");

        // ==========================================================
        // BAD PRACTICE: TIGHT COUPLING, LANGSUNG NEW CONCRETE CLASS
        // ==========================================================
        System.out.println("=== BAD PRACTICE: Melanggar DIP ===\n");

        latihan5_dip.bad.PaymentService badService = new latihan5_dip.bad.PaymentService();
        badService.processPayment("4532-1234-5678-9010", 150000.0, "jere@gmail.com");

        System.out.println("\n--- Analisis Bad Practice ---");
        System.out.println("• PaymentService membuat dependency sendiri (new)");
        System.out.println("• Tidak bisa diganti tanpa ubah code PaymentService");
        System.out.println("• Tidak bisa unittest pakai mock dependency");
        System.out.println("• High-level module bergantung pada low-level modules");
        System.out.println("• Hasilnya: Tight coupling, rigid design\n");

        System.out.println("=".repeat(70) + "\n");


        // ==========================================================
        // GOOD PRACTICE — MENGIKUTI DIP DENGAN ABSTRAKSI
        // ==========================================================
        System.out.println("=== GOOD PRACTICE: Mengikuti DIP ===\n");

        System.out.println("--- Setup 1: Stripe Payment Gateway ---");

        CardValidator validator = new LuhnCardValidator();
        FraudDetector fraudDetector = new RuleBasedFraudDetector();
        PaymentGateway stripeGateway = new StripePaymentGateway();
        TransactionLogger logger = new DatabaseTransactionLogger();
        NotificationSender sender = new EmailNotificationSender();

        PaymentService stripeService = new PaymentService(
                validator,
                fraudDetector,
                stripeGateway,
                logger,
                sender
        );

        stripeService.processPayment(
                "4532-9876-5432-1098",
                250000.0,
                "jere@gmail.com"
        );

        System.out.println("\n" + "=".repeat(70));


        // ==========================================================
        // SWAP IMPLEMENTATION TANPA MENGUBAH PAYMENT SERVICE
        // ==========================================================
        System.out.println("\n--- Setup 2: Swap Gateway > PayPal ---");

        PaymentGateway paypalGateway = new PayPalPaymentGateway();

        PaymentService paypalService = new PaymentService(
                validator,
                fraudDetector,
                paypalGateway,          // Swap here!
                logger,
                sender
        );

        paypalService.processPayment(
                "4532-4321-6789-0000",
                500000.0,
                "fufufafa@gmial.com"
        );

        System.out.println("\n" + "=".repeat(70));


        // ==========================================================
        // UNIT TESTING SCENARIO — INJECT MOCKS
        // ==========================================================
        System.out.println("\n--- Setup 3: Unit Testing with Mock Dependencies ---");

        CardValidator mockValidator = cardNumber -> {
            System.out.println("[MockValidator] Always valid");
            return true;
        };

        FraudDetector mockFraud = (card, amount) -> {
            System.out.println("[MockFraud] No fraud (test)");
            return false;
        };

        PaymentGateway mockGateway = (card, amount) -> {
            System.out.println("[MockGateway] Simulated transaction");
            return "MOCK-TXN";
        };

        TransactionLogger mockLogger = (id, amount, status) ->
                System.out.println("[MockLogger] Logging test data");

        NotificationSender mockSender = (email, msg) ->
                System.out.println("[MockSender] Sending TEST notification");

        PaymentService testService = new PaymentService(
                mockValidator,
                mockFraud,
                mockGateway,
                mockLogger,
                mockSender
        );

        testService.processPayment("1111-2222-3333-4444", 10000.0, "test@example.com");

        System.out.println("\n" + "=".repeat(70));


        // ==========================================================
        // RINGKASAN PEMBELAJARAN
        // ==========================================================
        System.out.println("\n=== Ringkasan Keuntungan DIP ===");
        System.out.println("- High-level module depend on abstractions, bukan concretes");
        System.out.println("- Fleksibel > Bebas swap gateway tanpa ubah business logic");
        System.out.println("- Testable > Bisa pakai mock objects untuk unit testing");
        System.out.println("- Extendable > Tambah jenis gateway, logger, validator");
        System.out.println("- Maintainable > Code lebih bersih & modular");
        System.out.println("======================================================");
        System.out.println("                    END OF PRACTICE                   ");
        System.out.println("======================================================");
    }
}
