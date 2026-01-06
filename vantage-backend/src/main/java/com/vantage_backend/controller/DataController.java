package com.vantage_backend.controller;

import com.vantage_backend.model.FooterContent;
import com.vantage_backend.repository.FooterRepository;
import com.vantage_backend.model.ContactMessage;
import com.vantage_backend.repository.ContactRepository;
import com.vantage_backend.model.*;
import com.vantage_backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class DataController {

    @Autowired private HeroRepository heroRepository;
    @Autowired private NavbarRepository navbarRepository;
    @Autowired private StatsRepository statsRepository;
    @Autowired private WhyButterRepository whyButterRepository;
    @Autowired private ApproachRepository approachRepository;
    @Autowired private MandateRepository mandateRepository;
    @Autowired private FounderRepository founderRepository;
    @Autowired private ContactRepository contactRepository;
    @Autowired private FooterRepository footerRepository;


    @GetMapping("/navbar")
    public List<NavbarLink> getNavbarLinks() {
        return navbarRepository.findAllByOrderByItemOrderAsc();
    }

    @GetMapping("/hero")
    public Map<String, Object> getHeroData() {
        HeroContent hero = heroRepository.findFirstByOrderByIdAsc();
        if (hero == null) return new HashMap<>();
        Map<String, Object> response = new HashMap<>();
        response.put("badge", hero.getBadge());
        response.put("description", hero.getDescription());
        Map<String, String> headline = new HashMap<>();
        headline.put("line1", hero.getHeadlineLine1());
        headline.put("highlight", hero.getHeadlineHighlight());
        headline.put("line2", hero.getHeadlineLine2());
        response.put("headline", headline);
        Map<String, String> buttons = new HashMap<>();
        buttons.put("primary", hero.getButtonPrimary());
        buttons.put("secondary", hero.getButtonSecondary());
        response.put("buttons", buttons);
        return response;
    }

    @GetMapping("/stats")
    public List<Stat> getStats() {
        return statsRepository.findAll();
    }

    @GetMapping("/why-butter")
    public List<WhyButterItem> getWhyButter() {
        return whyButterRepository.findAll();
    }

    @GetMapping("/approach")
    public List<ApproachStep> getApproach() {
        return approachRepository.findAllByOrderByStepOrderAsc();
    }

    @GetMapping("/mandates")
    public List<Mandate> getMandates() {
        return mandateRepository.findAll();
    }

    @GetMapping("/founders")
    public List<Founder> getFounders() {
        return founderRepository.findAll();
    }
    @PostMapping("/contact")
    public Map<String, String> submitContactForm(@RequestBody ContactMessage message) {
        contactRepository.save(message);

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Thank you! We will get back to you shortly.");
        return response;
    }
    @GetMapping("/footer")
    public FooterContent getFooter() {
        return footerRepository.findFirstByOrderByIdAsc();
    }
}