
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ServerLogAnalytics {

    record LogEntry(
            String timestamp,
            String level,
            String service,
            double responseTime,
            String message) {
    }

    // Create a sample log file with 100000 records

    public static void createSampleLog() throws IOException {

        BufferedWriter writer = Files.newBufferedWriter(Paths.get("server.log"));

        for (int i = 1; i <= 100000; i++) {
            String level;
            if (i % 5 == 0) {
                level = "ERROR";
            } else if (i % 3 == 0) {
                level = "WARN";
            } else {
                level = "INFO";
            }

            String service;
            if (i % 3 == 0) {
                service = "PaymentService";
            } else if (i % 3 == 1) {
                service = "UserService";
            } else {
                service = "OrderService";
            }

            String message;
            if (level.equals("ERROR")) {
                if (i % 2 == 0) {
                    message = "Database timeout,Connection failed";
                } else {
                    message = "Invalid request,Authentication failed";
                }

            } else {
                message = "Request processed successfully";
            }

            String timestamp = String.format("2026-12-%02dT%02d:00:00", (i % 30) + 1, i % 24);
            double responseTime = (i % 1000) + 10;

            // Add malformed records
            if (i % 10000 == 0) {
                writer.write("INVALID LOG RECORD");
            }
            else {
                writer.write(timestamp + "|" + level + "|" + service + "|" + responseTime + "|" + message);
            }
            writer.newLine();
        }

        writer.close();

        System.out.println("Sample log created.");
    }

    // Parse a single log line
    public static Optional<LogEntry> parseLogLine(String line) {
        try {

            String[] data = line.split("\\|", 5);
            if (data.length != 5) {
                return Optional.empty();
            }
            double responseTime = Double.parseDouble(data[3]);

            if (responseTime < 0) {
                return Optional.empty();
            }
            LogEntry entry = new LogEntry(data[0], data[1], data[2], responseTime, data[4]);
            return Optional.of(entry);
        }
        catch (NumberFormatException e)
        {
            return Optional.empty();
        }
    }

    // Read logs using Files.lines()
    public static List<LogEntry> readLogs(String fileName) throws IOException {

        List<LogEntry> logs = new ArrayList<>();
        try (Stream<String> lines = Files.lines(Paths.get(fileName))) {
            logs = lines
                    .map(line -> parseLogLine(line))
                    .filter(optional -> optional.isPresent())
                    .map(optional -> optional.get())
                    .collect(Collectors.toList());
        }
        return logs;
    }

    public static void main(String[] args) {
        try {
            createSampleLog();
            List<LogEntry> logs = readLogs("server.log");

            System.out.println("\nTotal Valid Log Records: " + logs.size());
            System.out.println("\nFirst 10 Distinct Error Messages");

            List<String> errorMessages = logs.stream()
                            .filter(log -> log.level().equals("ERROR"))
                            .map(log -> log.message())
                            .flatMap(message -> Arrays.stream(message.split(",")))
                            .map(message -> message.trim())
                            .distinct()
                            .sorted()
                            .limit(10)
                            .collect(Collectors.toList());

            for (int i = 0; i < errorMessages.size(); i++) {
                System.out.println(errorMessages.get(i));
            }

            System.out.println("\nErrors Per Hour");
            Map<String, Long> errorsPerHour = logs.stream().filter(log -> log.level().equals("ERROR"))
                            .collect(Collectors.groupingBy(log -> log.timestamp().substring(0, 13),
                                    Collectors.counting()
                            ));

            errorsPerHour.forEach((hour, count) -> System.out.println(hour + " : " + count));

            System.out.println("\nAverage Response Time Per Service");

            Map<String, Double> averageResponse = logs.stream()
                            .collect(Collectors.groupingBy(log -> log.service(),
                                    Collectors.averagingDouble(log -> log.responseTime())
                            ));

            averageResponse.forEach((service, average) -> System.out.println(service + " : " + average));

            double maximumResponse = logs.stream()
                            .map(log -> log.responseTime())
                            .reduce(0.0, (max, current) -> {
                                        if (current > max) {
                                            return current;
                                        }
                                        return max;
                                    });

            System.out.println("\nMaximum Response Time Using reduce(): " + maximumResponse);

            // Find maximum response time using max()
            Optional<LogEntry> maximumLog = logs.stream().max((a, b) ->
                                    Double.compare(
                                            a.responseTime(),
                                            b.responseTime()));

            if (maximumLog.isPresent()) {

                System.out.println("Maximum Response Time Using max(): " + maximumLog.get().responseTime());
            }

            // Join service names

            System.out.println("\nService List");

            String serviceList = logs.stream()
                            .map(log -> log.service())
                            .distinct()
                            .sorted()
                            .collect(Collectors.joining(", "));

            System.out.println(serviceList);

            // TASK 5
            // Compare loop and stream performance

            System.out.println("\nLoop vs Stream Comparison");

            // Loop version

            long loopStart = System.nanoTime();
            double loopMaximum = 0;
            for (int i = 0; i < logs.size(); i++) {

                double response = logs.get(i).responseTime();
                if (response > loopMaximum) {
                    loopMaximum = response;
                }
            }

            long loopEnd = System.nanoTime();

            // Stream version

            long streamStart = System.nanoTime();
            double streamMaximum = logs.stream()
                            .map(log -> log.responseTime())
                            .reduce(0.0,
                                    (max, current) -> {

                                        if (current > max) {
                                            return current;
                                        }

                                        return max;
                                    });

            long streamEnd = System.nanoTime();
            System.out.println("Loop Maximum: " + loopMaximum);
            System.out.println("Stream Maximum: " + streamMaximum);
            System.out.println("Loop Time: " + (loopEnd - loopStart) / 1000000.0 + " ms");
            System.out.println("Stream Time: " + (streamEnd - streamStart) / 1000000.0 + " ms");

            // Parallel Stream

            long parallelStart = System.nanoTime();
            double parallelMaximum = logs.parallelStream()
                            .map(log -> log.responseTime())
                            .reduce(0.0,
                                    (max, current) -> {
                                        if (current > max) {
                                            return current;
                                        }
                                        return max;
                                    });

            long parallelEnd = System.nanoTime();
            System.out.println("\nParallel Stream Maximum: " + parallelMaximum);
            System.out.println("Parallel Stream Time: " + (parallelEnd - parallelStart) / 1000000.0 + " ms");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
