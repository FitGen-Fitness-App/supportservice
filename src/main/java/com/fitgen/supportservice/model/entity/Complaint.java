package com.fitgen.supportservice.model.entity;

import com.fitgen.supportservice.model.enumeration.ComplaintStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;
@Entity
@Table(name = "complaints")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID complaintId;


    private Long userId;

    @Column(nullable = true)
    private String subject;

    // ⭐ User message (only one)
    @Column(nullable = false, length = 2000)
    private String userMessage;

    // ⭐ Admin response (only one)
    @Column(length = 2000)
    private String adminResponse;

    @Enumerated(EnumType.STRING)
    private ComplaintStatus status = ComplaintStatus.OPEN;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime respondedAt;
}
