package com.example.tarea1.models

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("users")
data class User(@Id val id: String?,
                val nombre:String,
                val email: String,
                val passwordHash: String,
                val rol: String)
{
    constructor(): this(null,"","","","")
}