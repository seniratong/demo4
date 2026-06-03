package com.example.demo.service;

public class ImportResult {
    private int successCount = 0;
    private int failCount = 0;

    public void incrementSuccess() { successCount++; }
    public void incrementFail() { failCount++; }
    public int getSuccessCount() { return successCount; }
    public int getFailCount() { return failCount; }
    public void setSuccessCount(int successCount) { this.successCount = successCount; }
    public void setFailCount(int failCount) { this.failCount = failCount; }
}