// model/HashResult.java
package model;

public class HashResult {
    private String filePath;
    private long fileSize;
    private String algorithm;
    private String hashValue;
    private long calculationTime;

    public HashResult(String filePath, long fileSize, String algorithm,
                      String hashValue, long calculationTime) {
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.algorithm = algorithm;
        this.hashValue = hashValue;
        this.calculationTime = calculationTime;
    }

    // Getter方法
    public String getFilePath() { return filePath; }
    public long getFileSize() { return fileSize; }
    public String getAlgorithm() { return algorithm; }
    public String getHashValue() { return hashValue; }
    public long getCalculationTime() { return calculationTime; }

    // Setter方法
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public void setFileSize(long fileSize) { this.fileSize = fileSize; }
    public void setAlgorithm(String algorithm) { this.algorithm = algorithm; }
    public void setHashValue(String hashValue) { this.hashValue = hashValue; }
    public void setCalculationTime(long calculationTime) { this.calculationTime = calculationTime; }
}