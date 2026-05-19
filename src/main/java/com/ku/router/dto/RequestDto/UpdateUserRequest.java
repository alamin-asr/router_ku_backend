package com.ku.router.dto.RequestDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {

    private String name;
    private String batch;
    private String department;
    private String phone;
    private String bio;


}