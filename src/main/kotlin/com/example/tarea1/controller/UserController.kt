package com.example.tarea1.controller

import com.example.tarea1.Servicios.UserService
import com.example.tarea1.models.User
import org.springframework.data.annotation.Id
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/user")
class UserController (private val userService: UserService) {

    @GetMapping("/{id}")
    fun user() = ResponseEntity.ok(userService.getAll())

    @PostMapping
    fun create(@RequestBody user: User): ResponseEntity<String> {
        val result = userService.save(user)
        return ResponseEntity.ok("Adicionamos cliente con el nombre ${result.nombre}")
    }

    @DeleteMapping("/{id}")
    fun delete(id: Id) = userService.delete(id = String())
}


