package model;

public record LogEntity(
        String ip,
        HttpMethod methodType,
        int status,
        long size

) {
}
