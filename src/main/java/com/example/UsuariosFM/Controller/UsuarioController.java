package com.example.UsuariosFM.Controller;

import com.example.UsuariosFM.Model.Usuario;
import com.example.UsuariosFM.Repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:5174")
public class UsuarioController {
    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuariorepository) {
        this.usuarioRepository = usuariorepository;
    }

    // Endpoint PÚBLICO para consultar todos los usuarios
    @GetMapping
    public List<Usuario> listarProductos() {
        return usuarioRepository.findAll();
    }

    // Endpoint PÚBLICO para consultar un usuario por ID
    @GetMapping("/usuarios/{idUsuario}")
    public ResponseEntity<Usuario> obtenerProductoPorId(@PathVariable Long idUsuario) {
        return usuarioRepository.findById(idUsuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint PROTEGIDO para crear un usuario (requiere token JWT)
    @PostMapping
    public ResponseEntity<Usuario> crearProducto(@RequestBody Usuario usuario) {
        Usuario nuevoUsuario = usuarioRepository.save(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }

    @PutMapping("/actualizarUsuario/{idUsuario}")
    public void actualizarProducto(@PathVariable Long idUsuario, @RequestBody Usuario usuario) {
        usuario.setIdUsuario(idUsuario);
        usuarioRepository.save(usuario);
    }

    @DeleteMapping("/usuarioEliminar/{idUsuario}")
    void deleteEmployee(@PathVariable Long idUsuario) {

        usuarioRepository.deleteById(idUsuario);
    }
}
