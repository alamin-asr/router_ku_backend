package com.ku.router.entity;

import com.ku.router.entity.enums.PriorityLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "announcement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Announcement extends Auditable<String> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String body;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PriorityLevel priorityLevel= PriorityLevel.MEDIUM;

    @Builder.Default
    private boolean isActive = true;


}
