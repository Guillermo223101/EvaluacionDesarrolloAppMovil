package com.example.evaluacion

import com.example.evaluacion.utils.Validaciones
import org.junit.Assert.*
import org.junit.Test

class SolicitudTest {

    @Test
    fun tituloValido() {
        assertTrue(
            Validaciones.titulo("Error de computador")
        )
    }

    @Test
    fun tituloVacio() {
        assertFalse(Validaciones.titulo(""))
    }

    @Test
    fun descripcionValida() {
        assertTrue(
            Validaciones.descripcion("El equipo no enciende")
        )
    }

    @Test
    fun descripcionCorta() {
        assertFalse(
            Validaciones.descripcion("Error")
        )
    }

    @Test
    fun categoriaValida() {
        assertTrue(Validaciones.categoria("Hardware"))
    }

    @Test
    fun categoriaVacia() {
        assertFalse(Validaciones.categoria(""))
    }
}