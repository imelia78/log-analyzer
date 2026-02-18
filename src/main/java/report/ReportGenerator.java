package report;

import analyzer.LogAnalyzer;

public class ReportGenerator {

    public void print(LogAnalyzer logAnalyzer) {

        System.out.println("Статистика по IP:  ");

        logAnalyzer.getStatsByIp().forEach((ip, stats) ->
                System.out.printf(
                        "%s: %d запросов, %d байт%n",
                        ip,
                        stats.getRequestQuantity(),
                        stats.getTotalBytes()
                ));
        System.out.println();
        System.out.println("Самый частый метод: " + logAnalyzer.ComputeTheMostPopularMethod());
        System.out.println("Количество ошибок 404: " + logAnalyzer.getErrorsCounter());
    }
}
