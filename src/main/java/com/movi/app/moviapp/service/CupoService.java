package com.movi.app.moviapp.service;

import com.movi.app.moviapp.dominio.Cupo;
import org.springframework.stereotype.Service;

@Service
public class CupoService {

    public Cupo findCupoByUser(String userId) {
        return new Cupo(300,150,60);
    }
}
