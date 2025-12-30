package com.fitgen.supportservice.service;

import com.fitgen.supportservice.dao.Supportdao;
import com.fitgen.supportservice.mail.Mail;
import com.fitgen.supportservice.model.dto.ComplainResponsebyadmin;
import com.fitgen.supportservice.model.dto.ComplaintRequestDto;
import com.fitgen.supportservice.model.dto.TicketResponseDto;
import com.fitgen.supportservice.model.entity.Complaint;
import com.fitgen.supportservice.model.enumeration.ComplaintStatus;
import com.fitgen.supportservice.model.mapper.Supportmapper;
import com.fitgen.supportservice.repository.Supportrepo;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class Supportservice implements Supportdao {
   private Supportrepo supportrepo;
   @Autowired
   private Mail mail;
    @Autowired
   private Supportmapper supportmapper;

    public Supportservice(Supportrepo supportrepo) {
        this.supportrepo = supportrepo;
    }
    @Override
    public Complaint sendComplaint(ComplaintRequestDto complaint) throws MessagingException {
        if(complaint!=null){
            Complaint complaint1 =supportmapper.toEntity(complaint) ;
            complaint1.setUserId(21L);
            complaint1.setStatus(ComplaintStatus.IN_PROGRESS);
            supportrepo.save(complaint1);
            mail.send(complaint.getEmail(),complaint.getSubject(),complaint.getUserMessage());
            return complaint1;
        }
        return null;}


    public TicketResponseDto sendticket(UUID complaintid , ComplainResponsebyadmin complaint) {
        if(complaint!=null){
            Complaint complaint1=supportrepo.findByComplaintId(complaintid);
            complaint1.setAdminResponse(complaint.getAdminmessage());
            complaint1.setStatus(ComplaintStatus.OPEN);
            supportrepo.save(complaint1);
            return supportmapper.toDto(complaint1);
        }
        return null;
    }

    @Override
    public List<TicketResponseDto> getComplaints(Long userId) {
        List<Complaint>complains= supportrepo.findAllByUserId(userId);
        return complains.stream()
                .map(supportmapper::toDto)
                .toList();
    }
}
