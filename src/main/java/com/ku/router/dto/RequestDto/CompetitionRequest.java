package com.ku.router.dto.RequestDto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class CompetitionRequest {
    private String title;
    private LocalDate startDate;
    private String teamSize;
    private String prize;
    private LocalDate endDate;
    private List<String> category;

}
