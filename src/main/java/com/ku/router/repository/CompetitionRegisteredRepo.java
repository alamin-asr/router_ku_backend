package com.ku.router.repository;

import com.ku.router.entity.Competition;
import com.ku.router.entity.CompetitionRegistration;
import com.ku.router.entity.User;
import com.ku.router.entity.Workshop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompetitionRegisteredRepo extends JpaRepository<CompetitionRegistration,Long> {
    boolean existsByUserAndCompetition(User user, Competition competition);
}
