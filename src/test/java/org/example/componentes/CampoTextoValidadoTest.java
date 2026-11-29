package org.example.componentes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CampoTextoValidadoTest {

    @Test
    void textoConContenidoEsValido() {
        assertTrue(CampoTextoValidado.textoValido("Concierto"));
    }

    @Test
    void textoVacioOConEspaciosNoEsValido() {
        assertFalse(CampoTextoValidado.textoValido(""));
        assertFalse(CampoTextoValidado.textoValido("   "));
        assertFalse(CampoTextoValidado.textoValido(null));
    }
}