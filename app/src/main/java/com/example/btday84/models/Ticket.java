package com.example.btday84.models;

public class Ticket {
    private String id;
    private String userId;
    private String showtimeId;
    private String seatNumber;
    private long purchaseTime;

    public Ticket() {}

    public Ticket(String id, String userId, String showtimeId, String seatNumber, long purchaseTime) {
        this.id = id;
        this.userId = userId;
        this.showtimeId = showtimeId;
        this.seatNumber = seatNumber;
        this.purchaseTime = purchaseTime;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getShowtimeId() { return showtimeId; }
    public void setShowtimeId(String showtimeId) { this.showtimeId = showtimeId; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public long getPurchaseTime() { return purchaseTime; }
    public void setPurchaseTime(long purchaseTime) { this.purchaseTime = purchaseTime; }
}