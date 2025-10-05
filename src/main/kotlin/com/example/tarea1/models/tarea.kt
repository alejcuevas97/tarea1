package com.example.tarea1.models

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.LocalDateTime
import java.util.*

@Document("tarea")
data class Tarea(@Id val id: String?,
                val titulo :String,
                val descripcion: String,
                val estado: String,
                val fechaDeCreacion:LocalDateTime,
                val fechaDeVencimiento:LocalDateTime,
                val userID: String
                )
{
    constructor(): this(null,"","","", LocalDateTime.now(), LocalDateTime.now(),"")
}
