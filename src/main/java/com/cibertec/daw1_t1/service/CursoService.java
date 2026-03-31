package com.cibertec.daw1_t1.service;

import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    public List<Curso> findAll() {
        return cursoRepository.findAll(Sort.by(Sort.Direction.DESC, "nombre"));
    }

    public Curso save(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Curso updateCursoById(Long id, Curso curso) {
        Optional<Curso> cursoEncontrado = cursoRepository.findById(id);

        if (cursoEncontrado.isEmpty()) {
            return null;
        }

        curso.setId(id);
        return cursoRepository.save(curso);
    }
}
