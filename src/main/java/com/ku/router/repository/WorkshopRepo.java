package com.ku.router.repository;


import com.ku.router.entity.Workshop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopRepo extends JpaRepository<Workshop,Long>{
    Workshop findByTitle(String title);

}
