package com.example.demo.service;

public class StatisticsDetail {
    private String period;
    private long total;
    private long normal;
    private long late;
    private double rate;

    public StatisticsDetail(String period, long total, long normal, long late, double rate) {
        this.period = period;
        this.total = total;
        this.normal = normal;
        this.late = late;
        this.rate = rate;
    }

    // Getters and Setters
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
    public long getNormal() { return normal; }
    public void setNormal(long normal) { this.normal = normal; }
    public long getLate() { return late; }
    public void setLate(long late) { this.late = late; }
    public double getRate() { return rate; }
    public void setRate(double rate) { this.rate = rate; }
}