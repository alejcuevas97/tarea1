package com.example.tarea1.Servicios

import com.example.tarea1.Repository.UserRepository
import com.example.tarea1.models.User
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Transactional
@Service
class UserService(val userRepository:UserRepository) {

    fun getAll() = userRepository.findAll()

    fun save(user:User)= userRepository.save(user)

    fun delete(id: String)= userRepository.deleteById(id)
    }