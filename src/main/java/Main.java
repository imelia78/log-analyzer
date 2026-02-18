import analyzer.LogAnalyzer;
import parser.LogParser;
import report.ReportGenerator;
import runner.ApplicationRunner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        ApplicationRunner applicationRunner = new ApplicationRunner(
                new LogParser(),
                new LogAnalyzer(
                        new HashMap<>(), new HashMap<>()
                ),
                new ReportGenerator(),
                new Scanner(System.in)
        );
        applicationRunner.runningApplication(args);

    }


}
