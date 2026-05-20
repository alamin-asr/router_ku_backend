package com.ku.router.dto.RequestDto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class MemberProfileRequest {
    private String name;
    private String email;
    private String StudentId;
    private String batch;
    private String discipline;
    private String phone;
    private String bio;
}
