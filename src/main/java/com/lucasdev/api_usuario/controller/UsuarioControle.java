package com.lucasdev.api_usuario.controller;


import com.lucasdev.api_usuario.dto.UsuarioRequestDTO;
import com.lucasdev.api_usuario.dto.UsuarioResponseDTO;
import com.lucasdev.api_usuario.model.Usuario;
import com.lucasdev.api_usuario.repository.UsuarioRepositorio;
import com.lucasdev.api_usuario.service.UsuarioServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioControle {

    @Autowired
    private UsuarioServico usuarioServico;

    @GetMapping
    public List<UsuarioResponseDTO> listar(){
        return usuarioServico.findAll()
                .stream()
                .map(u -> new UsuarioResponseDTO(
                        u.getId(),
                        u.getNome(),
                        u.getEmail()
                ))
                .toList();
    }

    @PostMapping
    public UsuarioResponseDTO criar(@RequestBody UsuarioRequestDTO dto) {

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());

        Usuario salvo = usuarioServico.save(usuario);

        return new UsuarioResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail()
        );
    }

    @PutMapping("/{id}")
    public UsuarioResponseDTO atualizar(@PathVariable Long id, @RequestBody UsuarioRequestDTO dto) {
        Usuario usuario = usuarioServico.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        Usuario atualizado = usuarioServico.save(usuario);

        return new UsuarioResponseDTO(
                atualizado.getId(),
                atualizado.getNome(),
                atualizado.getEmail()
        );
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        usuarioServico.deleteById(id);
    }

}
