package com.fitgen.supportservice.controller;

import com.fitgen.supportservice.model.dto.ComplainResponsebyadmin;
import com.fitgen.supportservice.model.dto.ComplaintReponse;
import com.fitgen.supportservice.model.dto.ComplaintRequestDto;
import com.fitgen.supportservice.model.dto.TicketResponseDto;
import com.fitgen.supportservice.model.entity.Complaint;
import com.fitgen.supportservice.service.Supportservice;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/message")
public class SupportController {
    @Autowired
   private Supportservice supportservice;
    @PostMapping("/send")
    public Complaint sendMessage(@Valid @RequestBody ComplaintRequestDto message) throws MessagingException {

            return supportservice.sendComplaint(message);



    }
    @PutMapping("/sendresponse/{complainid}")
    public TicketResponseDto sendresponseMessage(@PathVariable UUID complainid, @RequestBody ComplainResponsebyadmin message) {
        return supportservice.sendticket(complainid,message);
    }
    @GetMapping("/getAllticket/{userid}")
    public List<TicketResponseDto> getAllticket(@PathVariable("userid") Long userid) {
        return supportservice.getComplaints(userid);
    }
}
