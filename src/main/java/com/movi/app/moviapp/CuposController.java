package com.movi.app.moviapp;

import com.movi.app.moviapp.dominio.Cupo;
import com.movi.app.moviapp.dominio.UsuarioNoEncontradoException;
import com.movi.app.moviapp.service.CupoService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController(value = "/cupos")
public class CuposController {

    private CupoService cupoService;
    public Cupo getCupo(String userId) {
        if (userId == null) {
            throw new UsuarioNoEncontradoException();
        }
        return cupoService.findCupoByUser(userId);
    }

}
