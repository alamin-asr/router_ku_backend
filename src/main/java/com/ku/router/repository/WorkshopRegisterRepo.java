package com.ku.router.repository;

import com.ku.router.dto.RequestDto.WorkshopRegistrationReq;
import com.ku.router.entity.User;
import com.ku.router.entity.Workshop;
import com.ku.router.entity.WorkshopRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopRegisterRepo extends JpaRepository<WorkshopRegistration,Long> {
    WorkshopRegistration findByWorkshopId(long id);
    WorkshopRegistration findByEmail(String email);
    boolean existsByUserAndWorkshop(User user, Workshop workshop);

}
