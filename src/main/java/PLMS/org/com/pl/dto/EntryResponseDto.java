package PLMS.org.com.pl.dto;

import java.time.Instant;
public record EntryResponseDto(Long ticketId, Long slotId, Instant
entryTime) {}