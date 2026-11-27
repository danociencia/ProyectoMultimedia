package com.example.spookbites.datos

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.auth

object AuthRepository {
    private val auth = Firebase.auth

    fun haySesion(): Boolean = auth.currentUser != null

    fun registrar(email: String, password: String, onResultado: (String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                onResultado(if (task.isSuccessful) null else traducirError(task.exception))
            }
    }

    fun iniciarSesion(email: String, password: String, onResultado: (String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                onResultado(if (task.isSuccessful) null else traducirError(task.exception))
            }
    }

    fun recuperarPassword(email: String, onResultado: (String?) -> Unit) {
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                onResultado(if (task.isSuccessful) null else traducirError(task.exception))
            }
    }

    fun cerrarSesion() {
        auth.signOut()
    }

    private fun traducirError(e: Exception?): String = when (e) {
        is FirebaseAuthWeakPasswordException -> "La contraseña debe tener al menos 6 caracteres"
        is FirebaseAuthUserCollisionException -> "Ya existe una cuenta con ese correo"
        is FirebaseAuthInvalidUserException -> "No existe ninguna cuenta con ese correo"
        is FirebaseAuthInvalidCredentialsException -> "Correo o contraseña incorrectos"
        is FirebaseNetworkException -> "Sin conexión a Internet"
        else -> "Ha ocurrido un error, inténtalo de nuevo"
    }
}