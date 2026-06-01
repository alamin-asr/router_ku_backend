package com.ku.router.service.impl;

import com.ku.router.dto.RequestDto.CompetitionRegistrationRequest;
import com.ku.router.dto.RequestDto.CompetitionRequest;
import com.ku.router.entity.Competition;
import com.ku.router.entity.CompetitionCategory;
import com.ku.router.entity.CompetitionRegistration;
import com.ku.router.entity.User;
import com.ku.router.repository.CompetitionRegisteredRepo;
import com.ku.router.repository.CompetitionRepo;
import com.ku.router.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompetitionServiceImpl {

    private final CompetitionRepo competitionRepo;
    private final CompetitionRegisteredRepo competitionRegisteredRepo;
    private final UserRepository userRepository;

    public String competitionRegister(Long id, CompetitionRegistrationRequest request){
        User user=getUser();
        Competition competition=competitionRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Competition not found"));
        if(competitionRegisteredRepo.existsByUserAndCompetition(user,competition)){
            throw new RuntimeException("Already registered for this competition");
        }

        CompetitionRegistration registration=new CompetitionRegistration();
        registration.setTeamName(request.getTeamName());
        registration.setLeaderName(request.getLeaderName());
        registration.setPhone(request.getPhone());
        registration.setUser(user);
        registration.setCompetition(competition);
        registration.setRegisteredAt(LocalDate.now());
        competitionRegisteredRepo.save(registration);

        return "competition registered successfully";
    }

    public User getUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Competition> getAllCompetitions() {

        return competitionRepo.findAll();
    }

    public String createCompetition(CompetitionRequest req) {

        Competition competition=new Competition();
        competition.setTitle(req.getTitle());
        competition.setStartDate(req.getStartDate());
        competition.setEndDate(req.getEndDate());
        competition.setTeamSize(req.getTeamSize());
        competition.setPrize(req.getPrize());
        List<CompetitionCategory> categories = req.getCategory().stream()
                .map(cat -> {
                    CompetitionCategory c = new CompetitionCategory();
                    c.setCategory(cat);
                    c.setCompetition(competition);
                    return c;
                })
                .toList();

        competition.setCategories(categories);

        competitionRepo.save(competition);
        return " competition created successfully";

    }

    public Competition updateCompetition(Long id,CompetitionRequest req) {

        Competition competition=competitionRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Competition not found"));
        if(req.getTitle()!=null)
            competition.setTitle(req.getTitle());
        if(req.getStartDate()!=null)
            competition.setStartDate(req.getStartDate());
        if(req.getEndDate()!=null)
            competition.setEndDate(req.getEndDate());
        if(req.getTeamSize()!=null)
            competition.setTeamSize(req.getTeamSize());
        if(req.getPrize()!=null)
            competition.setPrize(req.getPrize());

        if (req.getCategory() != null) {

                // remove old categories
                competition.getCategories().clear();

                // add new categories
                List<CompetitionCategory> newCategories =
                        req.getCategory().stream()
                                .map(cat -> {
                                    CompetitionCategory category =
                                            new CompetitionCategory();

                                    category.setCategory(cat);
                                    category.setCompetition(competition);

                                    return category;
                                })
                                .toList();

                competition.getCategories().addAll(newCategories);
            }
        return competitionRepo.save(competition);
    }

    public void deleteCompetition(Long id) {
        competitionRepo.deleteById(id);

    }

    public List<CompetitionRegistration> getAllCompetitionRegistration() {
       return competitionRegisteredRepo.findAll();
    }

    public void deleteCompetitionRegistration(Long id) {
        competitionRegisteredRepo.deleteById(id);
    }
}
