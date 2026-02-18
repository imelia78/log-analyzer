package parser;

import model.HttpMethod;
import model.LogEntity;

import java.util.Optional;

public class LogParser {
    public Optional<LogEntity> parseLine(String line) {
        try {
            line = line.trim();
            if (line.isEmpty()) return Optional.empty();

            // Логика: разделяем строку на три части: IP, запрос в кавычках, статус+size

            String[] parts = line.split("\""); // любое кол-во символов до "
            if (parts.length < 2) return Optional.empty();

            // IP + дата
            String ipPart = parts[0].trim();
            String ip = ipPart.split(" ")[0]; // IPv4

            // HTTP метод
            String requestPart = parts[1].trim();
            // Regex для поиска метода
            String methodRegex = "^(GET|POST|PUT|DELETE|PATCH|OPTIONS|HEAD|TRACE|CONNECT)$";
            String[] requestTokens = requestPart.split(" ");
            if (requestTokens.length < 1) return Optional.empty();
            String methodStr = requestTokens[0].toUpperCase();
            if (!methodStr.matches(methodRegex)) methodStr = "UNKNOWN";
            HttpMethod method = HttpMethod.from(methodStr);

            // Статус и размер (после второй кавычки)
            String[] statusSize = parts[2].trim().split(" ");
            if (statusSize.length < 2) return Optional.empty();
            int status = Integer.parseInt(statusSize[0]);
            long size = Long.parseLong(statusSize[1]);
            if (size < 0) return Optional.empty();

            return Optional.of(new LogEntity(ip, method, status, size));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
