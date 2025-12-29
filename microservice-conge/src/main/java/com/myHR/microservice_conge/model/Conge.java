package com.myHR.microservice_conge.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "demandes_conges")
public class Conge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="employe_id")
    private Long employeId;

    @Column(name="date_debut")
    private LocalDate dateDebut; // Date de début du congé

    @Column(name="date_fin")
    private LocalDate dateFin;   // Date de fin du congé

    @Column(name="motif")
    private String motif;       // Motif du congé (Vacances, Maladie, etc.)

    @Column(name="statut")
    // EN_ATTENTE, APPROUVE, REJETE
    private String statut;
}