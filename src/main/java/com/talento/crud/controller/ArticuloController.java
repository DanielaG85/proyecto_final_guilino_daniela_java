package com.talento.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.talento.crud.model.Articulos;
import com.talento.crud.service.ArticuloServicio;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    private final ArticuloServicio articuloServicio;

    @Autowired
    public ArticuloController(ArticuloServicio articuloServicio) {
        this.articuloServicio = articuloServicio;
    }

    @GetMapping
    public List<Articulos> listar() {
        return articuloServicio.listarArticulos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Articulos> obtenerPorId(@PathVariable Long id) {
        return articuloServicio.obtenerArticuloPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Articulos crear(@RequestBody Articulos articulo) {
        return articuloServicio.guardarArticulo(articulo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Articulos> actualizar(@PathVariable Long id, @RequestBody Articulos articulo) {
        if (articuloServicio.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(articuloServicio.actualizarArticulo(id, articulo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (articuloServicio.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        articuloServicio.eliminarArticulo(id);
        return ResponseEntity.noContent().build();
    }

}
