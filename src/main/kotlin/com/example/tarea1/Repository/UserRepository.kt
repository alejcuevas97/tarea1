package com.example.tarea1.Repository

import com.example.tarea1.models.User
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository:MongoRepository<User, String>