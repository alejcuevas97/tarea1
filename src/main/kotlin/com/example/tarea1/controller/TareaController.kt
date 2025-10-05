package com.example.tarea1.controller

import com.example.tarea1.Servicios.TareaServicio
import com.example.tarea1.models.Tarea
import com.example.tarea1.models.User
import org.springframework.data.annotation.Id
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tarea")
class TareaController (private val tareaServicio: TareaServicio ){

    @GetMapping("/{id}")
    fun tarea() = ResponseEntity.ok(tareaServicio.getAll())

    @PostMapping
    fun create(@RequestBody tarea: Tarea): ResponseEntity<String> {
        val result = tareaServicio.create(tarea)
        return ResponseEntity.ok("Adicionamos cliente con el Userid ${result.userID}")
    }

    @DeleteMapping("/{id}")
    fun delete(id: Id) = tareaServicio.delete(id = String())
}
