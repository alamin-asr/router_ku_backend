package com.ku.router.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ku.router.entity.enums.WorkshopLevel;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Workshop extends Auditable<String>{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String instructor;
    private int seats;
    private int registered;
    private String duration;
    @Enumerated(EnumType.STRING)
    private WorkshopLevel level;
    private LocalDate date;
    private boolean isActive;


}