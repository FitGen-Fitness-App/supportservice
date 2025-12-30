package com.fitgen.supportservice.model.dto;

import com.fitgen.supportservice.model.entity.Complaint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ComplaintReponse {
    private String status;
    private Complaint complaint;


}
