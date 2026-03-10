package com.alura.forohub.controller;

import com.alura.forohub.dto.DatosRegistroTopico;
import com.alura.forohub.model.Topico;
import com.alura.forohub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    // LISTAR TODOS LOS TOPICOS
    @GetMapping
    public List<Topico> listarTopicos(){
        return repository.findAll();
    }

    // BUSCAR TOPICO POR ID
    @GetMapping("/{id}")
    public Topico buscarTopico(@PathVariable Long id){
        return repository.findById(id).orElse(null);
    }

    // CREAR TOPICO
    @PostMapping
    public Topico crearTopico(@RequestBody @Valid DatosRegistroTopico datos){

        Topico topico = new Topico();

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());
        topico.setEstado("ABIERTO");

        return repository.save(topico);
    }

    // ACTUALIZAR TOPICO
    @PutMapping("/{id}")
    public Topico actualizarTopico(@PathVariable Long id, @RequestBody Topico datos){

        Topico topico = repository.findById(id).orElse(null);

        if(topico != null){
            topico.setTitulo(datos.getTitulo());
            topico.setMensaje(datos.getMensaje());
            topico.setAutor(datos.getAutor());
            topico.setCurso(datos.getCurso());
        }

        return repository.save(topico);
    }

    // ELIMINAR TOPICO
    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id){
        repository.deleteById(id);
    }

}