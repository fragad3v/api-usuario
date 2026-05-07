package com.lucasdev.api_usuario.service;

import com.lucasdev.api_usuario.model.Usuario;
import com.lucasdev.api_usuario.repository.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServico {
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public List<Usuario> findAll(){
        return usuarioRepositorio.findAll();
    }

    public Usuario save(Usuario usuario){
        return usuarioRepositorio.save(usuario);
    }

    public Optional<Usuario> findById(Long id){
        return usuarioRepositorio.findById(id);
    }

    public void deleteById(Long id) {
        usuarioRepositorio.deleteById(id);
    }
}
