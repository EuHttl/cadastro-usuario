package com.javaproject.cadastro_usuario.controller;

import com.javaproject.cadastro_usuario.business.UsuarioService;
import com.javaproject.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> saveUser(@RequestBody Usuario usuario) {
        usuarioService.saveUser(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> findByEmail(@RequestParam String email) {
        return ResponseEntity.ok(usuarioService.findByEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUser(@RequestParam String email) {
        usuarioService.deleteUserPerEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateUserPerId(@RequestParam Integer id, @RequestBody Usuario usuario) {
        usuarioService.updateUserPerId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
