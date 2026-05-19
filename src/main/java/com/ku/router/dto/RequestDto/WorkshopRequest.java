package com.ku.router.dto.RequestDto;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class WorkshopRequest {
    private String title;
    private String description;
    private String instructor;
    private int seats;
    private int registered;
    private LocalDate date;
    private String duration;
    private String level;

}
