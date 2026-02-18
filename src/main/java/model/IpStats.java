package model;

public class IpStats {
    private int requestQuantity;
    private long totalBytes;


    public void addRequest(long size){
        requestQuantity++;
        totalBytes += size;
    }

    public int getRequestQuantity() {
        return requestQuantity;
    }

    public long getTotalBytes() {
        return totalBytes;
    }
}
