package com.example.session09.model.dto;

import com.example.session09.validate.FileNotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CandidateApplyDTO {
    @NotBlank(message = "full name can not blank !")
    private String fullName ;

    @NotBlank(message = "email can not blank")
    @Email(message = "email invalid")
    private String email ;

    @FileNotNull
    private MultipartFile cvUrl ;
}
