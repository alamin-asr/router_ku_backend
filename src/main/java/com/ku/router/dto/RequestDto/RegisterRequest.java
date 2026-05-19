package com.ku.router.dto.RequestDto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    @NotBlank
    private String name;
    @Email
    // restrict to six-digit local part followed by @ku.ac.bd
    @Pattern(regexp = "^\\d{6}@ku\\.ac\\.bd$", message = "Email must be like 220924@ku.ac.bd")
    private String email;

}