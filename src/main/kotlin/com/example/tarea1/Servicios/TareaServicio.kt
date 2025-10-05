package com.example.tarea1.Servicios

import com.example.tarea1.Repository.TareaRepository
import com.example.tarea1.Repository.UserRepository
import com.example.tarea1.models.Tarea
import com.example.tarea1.models.User
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
@Transactional
@Service
class TareaServicio (val tareaRepository: TareaRepository){

        fun getAll() = tareaRepository.findAll()

        fun create(tarea: Tarea)= tareaRepository.save(tarea)

        fun delete(id: String)= tareaRepository.deleteById(id)
    }
