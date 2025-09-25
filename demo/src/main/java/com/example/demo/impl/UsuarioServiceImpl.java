package com.example.demo.impl;

import com.example.demo.entidades.Usuario;
import com.example.demo.repositories.UsuarioRepository;
import com.example.demo.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    public UsuarioRepository usuarioRepository;

    @Autowired
    UsuarioServiceImpl(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Usuario> findAll() {
        return this.usuarioRepository.findAll();
    }

    @Override
    public Usuario save(Usuario usuario) {
        return this.usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return this.usuarioRepository.findById(id);
    }

    @Override
    public Usuario remove(Usuario usuario) {
       this.usuarioRepository.delete(usuario);
       return usuario;
    }

    public List<Usuario> findByName(String name){
        return this.usuarioRepository.findByNombre(name);
    }

    public List<Usuario> saveAll(List<Usuario> usuarios) {
        return this.usuarioRepository.saveAll(usuarios);
    }

    public List<Usuario> getByEdadExacta(int edad) {
        return this.usuarioRepository.buscarPorEdadExacta(edad);
    }
}
