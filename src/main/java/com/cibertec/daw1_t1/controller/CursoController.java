package com.cibertec.daw1_t1.controller;


import com.cibertec.daw1_t1.model.Curso;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.cibertec.daw1_t1.service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

@RestController
@RequiredArgsConstructor
@RequestMapping("/curso")
public class CursoController {

    private final CursoService cursoService;

    @GetMapping("/listar")
    public Object listarCursos(){
        return cursoService.findAll();
    }

    @PutMapping("/actualizar/{id}")
    public Object filtrarDocentes(@PathVariable Long id, @RequestBody @Valid Curso curso){
        Curso cursoActualizado = cursoService.updateCursoById(id, curso);

        if (cursoActualizado == null) {
            return ResponseEntity.badRequest().body("Curso no encontrado");
        }

        return ResponseEntity.ok(cursoActualizado);
    }

    @PostMapping("/crear")
    public Object crearDocente(@RequestBody @Valid Curso curso){
        return cursoService.save(curso);
    }
}
