package com.myHR.microservice_conge.Service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.myHR.microservice_conge.model.Conge;
import com.myHR.microservice_conge.repository.CongeRepository;
import lombok.Data;

//@Service : tout comme l’annotation @Repository, c’est une spécialisation de @Component.
//Son rôle est le même, mais son nom a une valeur sémantique pour ceux qui lisent le code.
@Data
@Service
public class CongeService {

    @Autowired
    private CongeRepository congeRepository;

    public Optional<Conge> getConge(final Long id) {
        return congeRepository.findById(id);
    }

    public Iterable<Conge> getConges() {
        return congeRepository.findAll();
    }

    public void deleteConge(final Long id) {
        congeRepository.deleteById(id);
    }

    public Conge saveConge(Conge conge) {
        Conge savedConge = congeRepository.save(conge);
        return savedConge;
    }
}