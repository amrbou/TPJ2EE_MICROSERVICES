package com.clientui.beans;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CongeBean {
    private Long id;
    private Long employeId;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String motif;
    private String statut;
}