package com.movi.app.moviapp;

import com.movi.app.moviapp.dominio.Cupo;
import com.movi.app.moviapp.dominio.UsuarioNoEncontradoException;
import com.movi.app.moviapp.service.CupoService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class CuposContollerTest {

    public static final String ID_USUARIO_VALIDO = "03294";
    private CupoService cupoService;

    @Test
    public void debeHaberCupoCuandoUsuarioValido() {
        cupoService = Mockito.mock(CupoService.class);
        CuposController cuposController = new CuposController(cupoService);

        Cupo respuesta = cuposController.getCupo(ID_USUARIO_VALIDO);

        Assertions.assertNotNull(respuesta);
    }
/*
    @Test
    public void cupoConMegasDisponiblesCuandoUsuarioValido() {

        cupoService = Mockito.mock(CupoService.class);

        CuposController cuposController = new CuposController(cupoService);
        Cupo cupoEsperado = new Cupo(300);
        Mockito.when(cupoService.findCupoByUser(Mockito.any())).thenReturn(cupoEsperado);
        Cupo respuesta = cuposController.getCupo(ID_USUARIO_VALIDO);

        Assertions.assertAll(
                () -> Assertions.assertNotNull(respuesta),
                () -> Assertions.assertEquals(300, respuesta.megas())
        );
    }
*/

    @Test
    public void lanzaExcepcionCuandoUsuarioNoHayUsuario() {
        CupoService cupoServiceMock = Mockito.mock(CupoService.class);
        CuposController cuposController = new CuposController(cupoServiceMock);
        String usuarioInexistente = null;

        Assertions.assertThrows(UsuarioNoEncontradoException.class, () -> {
            cuposController.getCupo(usuarioInexistente);
        });
    }

    @Test
    public void cupoConCuposDisponiblesCuandoUsuarioValido() {

        cupoService = Mockito.mock(CupoService.class);
        CuposController cuposController = new CuposController(cupoService);

        Cupo cupoEsperado = new Cupo(300, 200, 50);
        Mockito.when(cupoService.findCupoByUser(Mockito.any())).thenReturn(cupoEsperado);
        Cupo respuesta = cuposController.getCupo("ID_USUARIO_VALIDO");

        Assertions.assertAll(
                () -> Assertions.assertNotNull(respuesta),
                () -> Assertions.assertEquals(300, respuesta.megas()),
                () -> Assertions.assertEquals(200, respuesta.minutos()),
                () -> Assertions.assertEquals(50, respuesta.sms())
        );
    }



}
