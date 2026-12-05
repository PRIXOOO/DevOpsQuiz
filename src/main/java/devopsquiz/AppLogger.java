package devopsquiz;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AppLogger {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final Path LOG_FILE = Paths.get("logs", "devopsquiz.log");

    private AppLogger() {
    }

    public static void info(String message) {
        log("INFO", message, false);
    }

    public static void warn(String message) {
        log("WARN", message, false);
    }

    public static void error(String message) {
        log("ERROR", message, true);
    }

    private static synchronized void log(String level, String message, boolean isError) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String formatted = "[" + timestamp + "] [" + level + "] " + message;

        if (isError) {
            System.err.println(formatted);
        } else {
            System.out.println(formatted);
        }

        try {
            if (LOG_FILE.getParent() != null) {
                Files.createDirectories(LOG_FILE.getParent());
            }
            Files.writeString(
                    LOG_FILE,
                    formatted + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("[" + timestamp + "] [ERROR] Impossible d'écrire dans " + LOG_FILE + " : " + e.getMessage());
        }
    }
}
