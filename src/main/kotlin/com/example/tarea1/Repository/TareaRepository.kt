package com.example.tarea1.Repository

import com.example.tarea1.models.Tarea
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface TareaRepository:MongoRepository<Tarea, String>