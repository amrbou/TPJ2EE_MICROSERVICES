package com.myHR.microservice_conge.controller;

import com.myHR.microservice_conge.configurations.ApplicationPropertiesConfiguration;
import com.myHR.microservice_conge.repository.CongeRepository;
import com.myHR.microservice_conge.model.Conge;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RefreshScope
@RestController
public class CongeController implements HealthIndicator {

    @Autowired
    private CongeRepository congeRepository;

    @Autowired
    private ApplicationPropertiesConfiguration appProperties;

    // 🔹 Liste de tous les congés
    @GetMapping("/conges")
    public List<Conge> listConges() {
        System.out.println("********* CongeController listConges() ");
        List<Conge> conges = congeRepository.findAll();

        // Attention : Assure-toi d'avoir ajouté getLimitDeConge() dans ta config
        int limit = appProperties.getLimitDeConge();
        List<Conge> limitedList = conges.subList(0, Math.min(limit, conges.size()));
        return limitedList;
    }

    @GetMapping("/conges/{id}")
    public Optional<Conge> getCongeById(@PathVariable Long id) {
        System.out.println("********* CongeController getCongeById(" + id + ") ");
        Optional<Conge> conge = congeRepository.findById(id);

        return conge;
    }

    @Override
    public Health health() {
        System.out.println("****** Actuator : CongeController health() ");
        List<Conge> conges = congeRepository.findAll();
        if (conges.isEmpty()) {
            return Health.down().withDetail("error", "Aucun congé disponible").build();
        }
        return Health.up().withDetail("count", conges.size()).build();
    }
}