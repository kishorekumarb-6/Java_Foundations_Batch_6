
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class PaymentFileIngestion {

    // Custom Exception Hierarchy

    static class PaymentException extends Exception {
        public PaymentException(String message) {
            super(message);
        }

        public PaymentException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class ValidationException extends PaymentException {
        public ValidationException(String message) {
            super(message);
        }

        public ValidationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class ReconciliationException extends PaymentException {
        public ReconciliationException(String message) {
            super(message);
        }
    }

    static class InvalidAmountException extends ValidationException {
        public InvalidAmountException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // Payment Class

    static class Payment {
        int paymentId;
        String mode;
        double amount;

        Payment(int paymentId, String mode, double amount) {
            this.paymentId = paymentId;
            this.mode = mode;
            this.amount = amount;
        }
    }

    // Failure Class

    static class Failure {
        int paymentId;
        String errorType;

        Failure(int paymentId, String errorType) {
            this.paymentId = paymentId;
            this.errorType = errorType;
        }
    }

    // Custom BufferedReader to show closing order

    static class TrackingReader extends BufferedReader {

        TrackingReader(FileReader reader) {
            super(reader);
        }

        @Override
        public void close() throws IOException {
            System.out.println("BufferedReader closed");
            super.close();
        }
    }

    // AutoCloseable Audit Writer

    static class AuditWriter implements AutoCloseable {

        BufferedWriter writer;

        AuditWriter(String fileName) throws IOException {
            writer = new BufferedWriter(new FileWriter(fileName));
        }

        public void write(String message) throws IOException {
            writer.write(message);
            writer.newLine();
        }

        @Override
        public void close() throws IOException {
            System.out.println("AuditWriter closed");
            writer.close();
        }
    }

    // Generate a sample CSV containing 200 records

    public static void createSampleFile() throws IOException {

        BufferedWriter writer = new BufferedWriter(
                new FileWriter("payments.csv"));

        writer.write("paymentId,mode,amount");
        writer.newLine();

        for (int i = 1; i <= 200; i++) {

            String mode;

            if (i % 3 == 0) {
                mode = "UPI";
            } else if (i % 3 == 1) {
                mode = "CARD";
            } else {
                mode = "NETBANKING";
            }

            String amount = String.valueOf(i * 100);

            // Invalid number example
            if (i == 25) {
                amount = "ABC";
            }

            // Negative amount example
            if (i == 40) {
                amount = "-500";
            }

            writer.write(i + "," + mode + "," + amount);
            writer.newLine();
        }

        writer.close();

        System.out.println("Sample CSV created.");
    }

    // Validate and process payment

    public static Payment processPayment(
            String line,
            Set<Integer> paymentIds)
            throws PaymentException {

        String[] data = line.split(",");

        int id = Integer.parseInt(data[0]);
        String mode = data[1];
        double amount;

        try {
            amount = Double.parseDouble(data[2]);

        } catch (NumberFormatException e) {

            // Chaining the original exception
            throw new InvalidAmountException(
                    "Invalid amount for payment " + id, e);
        }

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be positive for payment " + id,
                    null);
        }

        if (paymentIds.contains(id)) {
            throw new ReconciliationException(
                    "Duplicate payment ID: " + id);
        }

        paymentIds.add(id);

        return new Payment(id, mode, amount);
    }

    // Main Method

    public static void main(String[] args) {

        List<Payment> payments = new ArrayList<>();
        List<Failure> failures = new ArrayList<>();

        Set<Integer> paymentIds = new HashSet<>();

        try {

            createSampleFile();

            // Try-with-resources

            try (
                    TrackingReader reader =
                            new TrackingReader(
                                    new FileReader("payments.csv"));

                    AuditWriter audit =
                            new AuditWriter("audit.txt")
            ) {

                String line;

                // Skip CSV header
                reader.readLine();

                while ((line = reader.readLine()) != null) {

                    try {

                        Payment payment =
                                processPayment(line, paymentIds);

                        payments.add(payment);

                        audit.write(
                                "Payment successful: "
                                        + payment.paymentId);

                    }

                    // Correct catch order

                    catch (InvalidAmountException e) {

                        System.out.println(
                                "Invalid amount: " + e.getMessage());

                        failures.add(
                                new Failure(0,
                                        "InvalidAmountException"));

                        audit.write(
                                "Invalid amount: " + e.getMessage());

                        if (e.getCause() != null) {
                            System.out.println(
                                    "Original cause: "
                                            + e.getCause().getClass().getSimpleName());
                        }
                    }

                    catch (ValidationException e) {

                        System.out.println(
                                "Validation error: " + e.getMessage());

                        failures.add(
                                new Failure(0,
                                        "ValidationException"));
                    }

                    catch (ReconciliationException e) {

                        System.out.println(
                                "Reconciliation error: " + e.getMessage());

                        failures.add(
                                new Failure(0,
                                        "ReconciliationException"));
                    }

                    catch (PaymentException e) {

                        System.out.println(
                                "Payment error: " + e.getMessage());

                        failures.add(
                                new Failure(0,
                                        "PaymentException"));
                    }
                }

            }

            // Both resources close automatically.
            // AuditWriter closes first.
            // TrackingReader closes second.

        } catch (IOException e) {

            System.out.println(
                    "File error: " + e.getMessage());
        }

        // Stream 1: Count failures per error type

        System.out.println("\nFailure Count Per Error Type");

        Map<String, Long> failureCount =
                failures.stream()
                        .collect(Collectors.groupingBy(
                                f -> f.errorType,
                                Collectors.counting()));

        failureCount.forEach((type, count) ->
                System.out.println(type + " : " + count));

        // Stream 2: Total amount per payment mode

        System.out.println("\nTotal Amount Per Payment Mode");

        Map<String, Double> totalAmount =
                payments.stream()
                        .collect(Collectors.groupingBy(
                                p -> p.mode,
                                Collectors.summingDouble(
                                        p -> p.amount)));

        totalAmount.forEach((mode, total) ->
                System.out.println(mode + " : " + total));

        System.out.println("\nTotal Valid Payments: "
                + payments.size());

        System.out.println("Total Failed Payments: "
                + failures.size());

    }
}
