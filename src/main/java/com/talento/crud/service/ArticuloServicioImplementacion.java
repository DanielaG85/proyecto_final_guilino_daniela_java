package com.talento.crud.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.talento.crud.model.Articulos;
import com.talento.crud.repository.ArticulosRepositorio;

@Service
public class ArticuloServicioImplementacion implements ArticuloServicio {
    private final ArticulosRepositorio articuloRepositorio;

    @Autowired
    public ArticuloServicioImplementacion(ArticulosRepositorio articuloRepositorio) {
        this.articuloRepositorio = articuloRepositorio;
    }

    public List<Articulos> listarArticulos() {
        return articuloRepositorio.findAll();
    }

    public Optional<Articulos> obtenerArticuloPorId(Long id) {
        return articuloRepositorio.findById(id);
    }

    public Articulos guardarArticulo(Articulos articulos) {
        return articuloRepositorio.save(articulos);
    }

    public Articulos actualizarArticulo(Long id, Articulos articulo) {
        articulo.setId(id);
        return articuloRepositorio.save(articulo);
    }

    public void eliminarArticulo(Long id) {
        articuloRepositorio.deleteById(id);
    }

}
