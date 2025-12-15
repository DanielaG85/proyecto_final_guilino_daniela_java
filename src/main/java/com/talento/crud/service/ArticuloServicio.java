package com.talento.crud.service;

import java.util.List;
import java.util.Optional;
import com.talento.crud.model.Articulos;

public interface ArticuloServicio {    

    List<Articulos> listarArticulos();
    Optional<Articulos> obtenerArticuloPorId(Long id);
    Articulos guardarArticulo(Articulos articulo);
    Articulos actualizarArticulo(Long id, Articulos articulo);
    void eliminarArticulo(Long id);

}
