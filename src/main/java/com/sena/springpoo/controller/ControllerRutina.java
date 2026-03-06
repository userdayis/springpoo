package com.sena.springpoo.controller;

import com.sena.springpoo.models.Rutina;
import com.sena.springpoo.persistence.PersistenceRutina;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rutina")
public class ControllerRutina {

    PersistenceRutina persistence = new PersistenceRutina();

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Rutina rutina) {
        boolean resultado = persistence.save(rutina);
        if (resultado) {
            return " Rutina guardada exitosamente!";
        } else {
            return " Error al guardar la rutina.";
        }
    }
}