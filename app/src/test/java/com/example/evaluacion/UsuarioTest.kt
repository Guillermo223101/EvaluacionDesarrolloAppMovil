package com.example.evaluacion

import com.example.evaluacion.utils.Validaciones
import org.junit.Assert.*
import org.junit.Test

class UsuarioTest {

    @Test
    fun nombreValido() {
        assertTrue(Validaciones.nombre("Guillermo"))
    }

    @Test
    fun nombreVacio() {
        assertFalse(Validaciones.nombre(""))
    }

    @Test
    fun correoInvalido() {
        assertFalse(Validaciones.correo("guillermo"))
    }

    @Test
    fun claveCorta() {
        assertFalse(Validaciones.clave("123"))
    }

    @Test
    fun direccionVacia() {
        assertFalse(Validaciones.direccion(""))
    }

    @Test
    fun terminosNoAceptados() {
        assertFalse(Validaciones.terminos(false))
    }
}