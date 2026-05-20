package com.ku.router.dto.RequestDto;

import lombok.Data;

@Data
public class WorkshopRegistrationReq {

    private  long workshopId;
    private  String name;
    private  String email;
    private  String discipline;

}
