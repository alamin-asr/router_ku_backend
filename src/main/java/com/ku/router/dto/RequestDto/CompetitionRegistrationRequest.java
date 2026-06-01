package com.ku.router.dto.RequestDto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CompetitionRegistrationRequest {
    private long id;
    private String teamName;
    private String leaderName;
    private String teamSize;
    private String phone;


}
