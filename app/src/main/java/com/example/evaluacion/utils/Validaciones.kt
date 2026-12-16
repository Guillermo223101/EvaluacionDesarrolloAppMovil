package com.example.evaluacion.utils

object Validaciones {

    fun nombre(valor: String): Boolean {
        return valor.isNotBlank()
    }

    fun correo(valor: String): Boolean {
        return valor.contains("@")
    }

    fun clave(valor: String): Boolean {
        return valor.length >= 6
    }

    fun direccion(valor: String): Boolean {
        return valor.isNotBlank()
    }

    fun terminos(valor: Boolean): Boolean {
        return valor
    }

    fun titulo(valor: String): Boolean {
        return valor.isNotBlank()
    }

    fun descripcion(valor: String): Boolean {
        return valor.trim().length >= 10
    }

    fun categoria(valor: String): Boolean {
        return valor.isNotBlank()
    }
}