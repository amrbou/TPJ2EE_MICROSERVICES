package com.myHR.microservice_conge.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myHR.microservice_conge.model.Conge;

import java.util.List;

@Repository
public interface CongeRepository extends JpaRepository<Conge, Long> {

    // Méthode de recherche spécifique au métier des congés
    // Permet de récupérer toutes les demandes de congés pour un employé donné (MS1)
    List<Conge> findByEmployeId(Long employeId);

    // Permet de récupérer toutes les demandes en attente de validation
    List<Conge> findByStatut(String statut);
}