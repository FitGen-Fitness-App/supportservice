package com.fitgen.supportservice.model.dto;

import com.fitgen.supportservice.model.enumeration.ComplaintStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;
@Getter
@Setter
public class TicketResponseDto {



    private String subject;

    // ⭐ User message (only one)

    private String userMessage;

    // ⭐ Admin response (only one)

    private String adminResponse;


    private ComplaintStatus status = ComplaintStatus.OPEN;


    private LocalDateTime createdAt;


}
