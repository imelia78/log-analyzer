package runner;

import analyzer.LogAnalyzer;
import parser.LogParser;
import report.ReportGenerator;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Stream;

public class ApplicationRunner {

    private static final Charset CHARSET = StandardCharsets.UTF_8;

    private final LogParser logParser;
    private final LogAnalyzer logAnalyzer;
    private final ReportGenerator reportGenerator;
    private final Scanner scanner;


    public ApplicationRunner(LogParser logParser, LogAnalyzer logAnalyzer, ReportGenerator reportGenerator, Scanner scanner) {
        this.logParser = logParser;
        this.logAnalyzer = logAnalyzer;
        this.reportGenerator = reportGenerator;
        this.scanner = scanner;
    }


    private void processFile(Path path) throws IOException {

        try (Stream<String> lines = Files.lines(path, CHARSET)) {

            lines.map(logParser::parseLine)
                    .flatMap(Optional::stream)
                    .forEach(logAnalyzer::acceptLog);
        }
    }

    private Path resolvePath(String[] args) throws IOException {
        String input;

        // Если есть путь в аргументах командной строки — используем его
        if (args != null && args.length > 0) {
            return Paths.get(args[0]);
        }

        System.out.print("Введите путь к файлу: ");
        try {
            input = scanner.nextLine();
        } catch (NoSuchElementException e) {
            throw new IOException("Нет ввода (консоль недоступна)", e);
        }

        input = input.trim();
        if (input.isEmpty()) {
            throw new IOException("Введен пустой путь");
        }

        return Paths.get(input);
    }


    public void runningApplication(String[] args) {
        while (true) {
            try {
                Path path = resolvePath(args);
                processFile(path);
                reportGenerator.print(logAnalyzer);
                return;

            } catch (InvalidPathException e) {
                System.err.println("Неверный формат пути");

            } catch (NoSuchFileException e) {
                System.err.println("Файл не найден: " + e.getMessage());

            } catch (MalformedInputException e) {
                System.err.println("Неподходящая кодировка. Ожидается UTF-8");

            } catch (IOException e) {
                System.err.println("Ошибка ввода/вывода " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Непредвиденная ошибка: " + e.getMessage() + e.getCause());
            }

            System.out.println("Пожалуйста, попробуйте снова.\n");
            args = new String[0];
        }
    }
}



