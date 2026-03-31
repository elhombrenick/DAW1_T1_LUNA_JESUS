package com.cibertec.daw1_t1.service;

import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocenteService {

    private final DocenteRepository docenteRepository;

    public List<Docente> findAll() {
        return docenteRepository.findAll();
    }

    public Docente save(Docente docente) {
        return docenteRepository.save(docente);
    }

    public Docente getDocenteById(Long id) {
        return docenteRepository.getReferenceById(id);
    }

    public Docente updateDocenteById(Long id, Docente docente) {

        Optional<Docente> docenteEncontrado = docenteRepository.findById(id);

        if (docenteEncontrado.isPresent()) {
            docente.setId(id);
        } else {
            docente.setId(null);
        }

        return docenteRepository.save(docente);
    }

    public List<Docente> findByApellidosStartingWith(String apellidos) {
        return docenteRepository.findByApellidosStartingWith(apellidos);
    }
}
