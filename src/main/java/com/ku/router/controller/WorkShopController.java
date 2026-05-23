package com.ku.router.controller;

import com.ku.router.dto.RequestDto.WorkshopRegistrationReq;
import com.ku.router.dto.RequestDto.WorkshopRequest;
import com.ku.router.dto.ResponseDto.WorkshopRegisteredResponse;
import com.ku.router.entity.Workshop;
import com.ku.router.entity.WorkshopRegistration;
import com.ku.router.service.impl.WorkshopService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.converters.models.PageableAsQueryParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;


@RestController
@RequestMapping("/api/workshop")
@RequiredArgsConstructor
@Tag(name = "Workshop API", description = "API for managing workshops")
public class WorkShopController {

    private final WorkshopService workshopService;

    @PostMapping("/create-workshop")
    @Operation(summary = "Create a new workshop")

    public ResponseEntity<?> createWorkshop(@RequestBody WorkshopRequest req){

         workshopService.createWorkshop(req);
        return ResponseEntity.ok("Workshop created successfully");

    }


    @GetMapping("/getAll-workshop")
    @Operation(summary = "Get all workshops")
    public ResponseEntity<List<Workshop>> getWorkshop(){
        List<Workshop> workshops=workshopService.getAllWorkshop();
        return ResponseEntity.ok(workshops);
    }
    @GetMapping("/getAll-workshopRegistered")
    @Operation(summary = "Get all workshop registered")
    public ResponseEntity<List<WorkshopRegisteredResponse>> getWorkshopRegistered() {
        List<WorkshopRegisteredResponse> workshopRegistrations = workshopService.getAllWorkshopRegistered();
        return ResponseEntity.ok(workshopRegistrations);
    }

    @GetMapping("/get-workshop/{id}")
    @Operation(summary ="Get workshop by id")
    public ResponseEntity<Workshop> getWorkshopById(@PathVariable Long id){
        Workshop workshop=workshopService.getWorkshopbyId(id);
        return ResponseEntity.ok(workshop);
    }


    @PostMapping("/workshop-reg/{id}")
    @Operation(summary = "Registration for workshop")
    public ResponseEntity<?> workshopReg(@PathVariable Long id, @RequestBody WorkshopRegistrationReq req){
         workshopService.workshopRegister(id,req);
        return ResponseEntity.ok("Registration successfull");
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete a workshop")
    public ResponseEntity<String> deleteWorkshop(@PathVariable Long id){
        workshopService.deleteWorkshop(id);
        return ResponseEntity.ok("Workshop deleted successfully");
    }

}
