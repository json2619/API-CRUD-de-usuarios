package com.example.demo.services;

import com.example.demo.entidades.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> findAll();
    Usuario save(Usuario usuario);
    Optional<Usuario> findById(Long id);

    Usuario remove(Usuario usuario);

}
