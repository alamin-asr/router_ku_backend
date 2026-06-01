package com.ku.router.controller;

import com.ku.router.dto.RequestDto.CompetitionRegistrationRequest;
import com.ku.router.dto.RequestDto.CompetitionRequest;
import com.ku.router.entity.Competition;
import com.ku.router.entity.CompetitionRegistration;
import com.ku.router.service.impl.CompetitionServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competitions")
@RequiredArgsConstructor
@Tag(name = "Competition API", description = "API for managing competitions")
public class CompetitionController {

    private final CompetitionServiceImpl competitionService;


    @Operation(summary = "Get all competitions")
    @GetMapping("/getAllCompetitions")
    public ResponseEntity<List<Competition>> getAllCompetitions(){

        return ResponseEntity.ok(competitionService.getAllCompetitions());
    }

    @Operation(summary = "Create a competition")
    @PostMapping("/createCompetition")
    public ResponseEntity<?> createCompetition(@RequestBody CompetitionRequest req){

        return ResponseEntity.ok(competitionService.createCompetition(req));
    }

    @PutMapping("/updateCompetition/{id}")
    @Operation(summary = "Update a competition")
    public ResponseEntity<Competition> updateCompetition(@PathVariable Long id,@RequestBody CompetitionRequest req){
        return ResponseEntity.ok(competitionService.updateCompetition(id,req));
    }
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete a competition")
    public ResponseEntity<String> deleteCompetition(@PathVariable Long id) {
        competitionService.deleteCompetition(id);
        return ResponseEntity.ok("Competition deleted successfully");
    }

    @PostMapping("/competition-reg/{id}")
    @Operation(summary = "Register for a competition")
    public ResponseEntity<?> competitionRegister(@PathVariable Long id, @RequestBody CompetitionRegistrationRequest request){


        return ResponseEntity.ok(competitionService.competitionRegister(id,request));
    }

    @GetMapping("/getAllcompetition-reg")
    @Operation(summary = "Get all competition registrations")
    public ResponseEntity<List<CompetitionRegistration>> getAllCompetitionRegistration(){
        return ResponseEntity.ok(competitionService.getAllCompetitionRegistration());
    }

    @DeleteMapping("/delete-reg/{id}")
    @Operation(summary = "Delete a competition registration")
    public ResponseEntity<String> deleteCompetitionRegistration(@PathVariable Long id) {
        competitionService.deleteCompetitionRegistration(id);
        return ResponseEntity.ok("Competition registration deleted successfully");
    }
}
