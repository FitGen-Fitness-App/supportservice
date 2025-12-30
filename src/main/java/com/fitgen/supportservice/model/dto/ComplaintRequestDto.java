package com.fitgen.supportservice.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComplaintRequestDto {

    @NotBlank(message = "email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "subject cannot be blank")
    private String subject;

    // ⭐ User message (only one)
    @NotBlank(message = "usermessage cannot be blank")
    private String userMessage;
}
