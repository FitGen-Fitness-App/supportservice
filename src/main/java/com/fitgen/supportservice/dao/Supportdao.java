package com.fitgen.supportservice.dao;

import com.fitgen.supportservice.model.dto.ComplainResponsebyadmin;
import com.fitgen.supportservice.model.dto.ComplaintRequestDto;
import com.fitgen.supportservice.model.dto.TicketResponseDto;
import com.fitgen.supportservice.model.entity.Complaint;
import jakarta.mail.MessagingException;

import java.util.List;
import java.util.UUID;

public interface Supportdao {
    public Complaint sendComplaint(ComplaintRequestDto complaint) throws MessagingException;
    public TicketResponseDto sendticket(UUID complainid, ComplainResponsebyadmin complaint);

    public List<TicketResponseDto> getComplaints(Long userid);
}
