package com.example.applicationgestioninventario.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RegisterViewModel : ViewModel (){
    //campos
    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _repitPassword = MutableStateFlow("")
    val repitPassword: StateFlow<String> = _repitPassword

    private val _name = MutableStateFlow("")
    val name : StateFlow<String> = _name

    private val _surname = MutableStateFlow("")
    val surname : StateFlow<String> = _surname

    private val _email = MutableStateFlow("")
    val email : StateFlow<String> = _email

    private val _bio = MutableStateFlow("")
    val bio : StateFlow<String> = _bio

    //funciones

    fun setUsername(username: String){
        _username.value = username
    }

    fun  setPassword(password: String){
        _password.value = password
    }

    fun setRepitPassword(repitPassword: String){
        _repitPassword.value = repitPassword
    }

    fun setName(name: String){
        _name.value = name
    }

    fun setSurname(surname: String){
        _surname.value = surname
    }

    fun setEmail(email: String){
        _email.value = email
    }

    fun setBio(bio: String){
        _bio.value = bio
    }


}