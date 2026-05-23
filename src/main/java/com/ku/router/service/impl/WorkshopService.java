package com.ku.router.service.impl;

import com.ku.router.dto.RequestDto.WorkshopRegistrationReq;
import com.ku.router.dto.RequestDto.WorkshopRequest;
import com.ku.router.dto.ResponseDto.WorkshopRegisteredResponse;
import com.ku.router.entity.User;
import com.ku.router.entity.Workshop;
import com.ku.router.entity.WorkshopRegistration;
import com.ku.router.entity.enums.WorkshopLevel;
import com.ku.router.repository.UserRepository;
import com.ku.router.repository.WorkshopRegisterRepo;
import com.ku.router.repository.WorkshopRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkshopService {

     private final WorkshopRepo workshopRepo;
     private final WorkshopRegisterRepo workshopRegistrationRepo;
     private final UserRepository userRepository;

    public void createWorkshop(WorkshopRequest req) {
        Workshop workshop= new Workshop();
        workshop.setTitle(req.getTitle());
        workshop.setDescription(req.getDescription());
        workshop.setInstructor(req.getInstructor());
        workshop.setDuration(req.getDuration());
        workshop.setDate(req.getDate());
        if(req.getSeats()>=req.getRegistered()) {
            workshop.setRegistered(req.getRegistered());
            workshop.setSeats(req.getSeats());
        }
        else {
            throw new RuntimeException("Workshop seat not available!");

        }


        workshop.setLevel(WorkshopLevel.valueOf(req.getLevel()));

        workshopRepo.save(workshop);
    }

    public List<Workshop> getAllWorkshop() {
        return workshopRepo.findAll();
    }



    public void workshopRegister(Long id, WorkshopRegistrationReq req) {
        User user=getUser();
        Workshop workshop=workshopRepo.findById(id).orElseThrow(()-> new RuntimeException("Workshop not found"));

        if(workshopRegistrationRepo.existsByUserAndWorkshop(user,workshop)){
            throw new RuntimeException("You have already registered for this workshop");
        }

        WorkshopRegistration registration=new WorkshopRegistration();
        registration.setName(req.getName());
        registration.setEmail(req.getEmail());
        registration.setDiscipline(req.getDiscipline());
        registration.setUser(user);
        registration.setWorkshop(workshop);
        registration.setRegisteredAt(LocalDate.now());

         workshopRegistrationRepo.save(registration);
         if(workshop.getSeats()>workshop.getRegistered()) {
             workshop.setRegistered(workshop.getRegistered() + 1);
         }
         else{
             throw new RuntimeException("Workshop seat fully booked!");
         }
         workshopRepo.save(workshop);


    }
    public User getUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        return userRepository.findByEmail(username)
                .orElseThrow(()-> new RuntimeException("User not found"));
    }

    public Workshop getWorkshopbyId(Long id) {
        return workshopRepo.findById(id).orElseThrow(()-> new RuntimeException("Workshop not found"));
    }

    public List<WorkshopRegisteredResponse> getAllWorkshopRegistered() {

        List<WorkshopRegistration> registrations =
                workshopRegistrationRepo.findAll();

        return registrations.stream().map(reg -> {
            WorkshopRegisteredResponse response = new WorkshopRegisteredResponse();
            response.setName(reg.getName());
            response.setEmail(reg.getEmail());
            response.setDiscipline(reg.getDiscipline());
            response.setTitle(reg.getWorkshop().getTitle());
            return response;
        }).toList();
    }

    public void deleteWorkshop(Long id) {
        if(workshopRepo.existsById(id))
          workshopRepo.deleteById(id);
        else
            throw new RuntimeException("Workshop id not found");
    }
}
