package ru.sfedu.palindrome;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Properties;

public final class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) throws Exception {
        try (var in = Main.class.getResourceAsStream("/app.properties")) {
            var props = new Properties();
            props.load(Objects.requireNonNull(in,
                    "app.properties не найден — проверьте фильтрацию ресурсов"));
            System.out.printf("Сканер палиндромов, версия %s%n%n", props.getProperty("version"));
        }

        if (args.length < 1) {
            System.err.println("Использование: palindrome <файл>");
            return;
        }

        Path path = Path.of(args[0]);
        log.info("Читаем файл {}", path);
        List<String> found = Palindromes.scan(Files.readString(path));
        log.info("Найдено палиндромов: {}", found.size());
        found.forEach(System.out::println);
    }
}
