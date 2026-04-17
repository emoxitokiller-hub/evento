package com.example.evento.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.evento.model.Evento;
import com.example.evento.repository.EventoRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoRepository repository;

    // GET: listar todos
    @GetMapping
    public List<Evento> listar() {
        return repository.findAll();
    }

    // POST: guardar evento
    @PostMapping
    public Evento guardar(@RequestBody Evento evento) {
        return repository.save(evento);
    }
}