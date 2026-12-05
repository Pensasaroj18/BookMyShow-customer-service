package com.alpha.customerservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CancellationDetailsDto {

    private int ticketId;
    private String movieName;
    private String status;
    private LocalDateTime showDateTime;
    private BigDecimal totalAmount;
    private boolean eligible;
    private String reason;
    private int refundPercent;
    private BigDecimal refundAmount;
    private LocalDateTime cancellationDeadline;

    public CancellationDetailsDto() { super(); }

    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getShowDateTime() { return showDateTime; }
    public void setShowDateTime(LocalDateTime showDateTime) { this.showDateTime = showDateTime; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public boolean isEligible() { return eligible; }
    public void setEligible(boolean eligible) { this.eligible = eligible; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public int getRefundPercent() { return refundPercent; }
    public void setRefundPercent(int refundPercent) { this.refundPercent = refundPercent; }

    public BigDecimal getRefundAmount() { return refundAmount; }
    public void setRefundAmount(BigDecimal refundAmount) { this.refundAmount = refundAmount; }

    public LocalDateTime getCancellationDeadline() { return cancellationDeadline; }
    public void setCancellationDeadline(LocalDateTime cancellationDeadline) { this.cancellationDeadline = cancellationDeadline; }
}