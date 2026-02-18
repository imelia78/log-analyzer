package analyzer;

import model.HttpMethod;
import model.IpStats;
import model.LogEntity;

import java.util.Map;

public class LogAnalyzer {

    private final Map<String, IpStats> statsByIp;
    private final Map<HttpMethod, Integer> statsByMethods;
    private int errorsCounter;

    public LogAnalyzer(Map<String, IpStats> statsByIp, Map<HttpMethod, Integer> statsByMethods) {
        this.statsByIp = statsByIp;
        this.statsByMethods = statsByMethods;
        errorsCounter = 0;
    }

    public int getErrorsCounter() {
        return errorsCounter;
    }

    public Map<String, IpStats> getStatsByIp() {
        return statsByIp;
    }

    public void acceptLog(LogEntity logEntity) {
        statsByIp.
                computeIfAbsent(logEntity.ip(), ip -> new IpStats())
                .addRequest(logEntity.size());

        statsByMethods.merge(logEntity.methodType(), 1, Integer::sum);
        if (logEntity.status() == 404) {
            errorsCounter++;
        }

    }

    public String ComputeTheMostPopularMethod() {
        return statsByMethods.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .map(HttpMethod::toString).orElse("Undefined");
    }

}
