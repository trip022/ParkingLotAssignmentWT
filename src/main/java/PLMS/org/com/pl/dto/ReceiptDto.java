package PLMS.org.com.pl.dto;

import java.time.Instant;

public record ReceiptDto(Long ticketId, double amount, Instant paidAt) { }