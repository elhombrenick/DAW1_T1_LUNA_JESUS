package com.cibertec.daw1_t1.controller;

import com.cibertec.daw1_t1.model.Docente;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import com.cibertec.daw1_t1.service.DocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequiredArgsConstructor

@RequestMapping("/docente")
public class DocenteController {

    private final DocenteService docenteService;

    @GetMapping("/listar")
    public Object listarDocente() {
        return docenteService.findAll();
    }

    @GetMapping("/filtrar")
    public Object filtrarDocentes(@RequestParam String letras){
        List<Docente> lista = docenteService.findByApellidosStartingWith(letras);

        if (lista.isEmpty()) {
            return ResponseEntity.status(404).body("No se encontraron docentes");
        }

        return ResponseEntity.ok(lista);
    }

    @PostMapping("/crear")
    public Object crearDocente(@RequestBody @Valid Docente docente) {
        return docenteService.save(docente);
    }
}