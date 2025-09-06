package com.javaproject.cadastro_usuario.business;

import com.javaproject.cadastro_usuario.infrastructure.entitys.Usuario;
import com.javaproject.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void saveUser(Usuario usuario) {
        repository.saveAndFlush(usuario);
    }

    public Usuario findByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("email not found")
        );
    }

    public void deleteUserPerEmail(String email) {
        repository.deleteByEmail(email);
    }

    public void updateUserPerId(Integer id, Usuario usuario) {
        Usuario usuarioEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        Usuario UsuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();

        repository.saveAndFlush(UsuarioAtualizado);
    }
}


