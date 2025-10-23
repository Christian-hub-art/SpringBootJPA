package com.solitario.tareas.control;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.solitario.tareas.modelo.Tarea;
import com.solitario.tareas.repository.TareasRepository;

@RestController
@RequestMapping("/tareas")
public class TareasController {
    
    private final TareasRepository tareasRepository;

    public TareasController(TareasRepository tareasRepository) {
        this.tareasRepository = tareasRepository;
    } 

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crearTarea(@RequestBody Tarea todo) {
        return tareasRepository.save(todo);
    }

    @GetMapping("/")
    public Iterable<Tarea> getTareas() {
        return tareasRepository.findAll();
    }
}