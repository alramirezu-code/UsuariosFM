package com.example.UsuariosFM.Controller;

import com.example.UsuariosFM.Model.Rol;
import com.example.UsuariosFM.Model.Usuario;
import com.example.UsuariosFM.Repository.RolRepository;
import com.example.UsuariosFM.Repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/roles")
@CrossOrigin(origins = "http://localhost:5174")
public class RolController {
    private final RolRepository rolRepository;

    public RolController(RolRepository rolrepository) {
        this.rolRepository = rolrepository;
    }

    // Endpoint PÚBLICO para consultar todos los roles
    @GetMapping
    public List<Rol> listarProductos() {
        return rolRepository.findAll();
    }

    // Endpoint PÚBLICO para consultar un rol por ID
    @GetMapping("/roles/{idUsuario}")
    public ResponseEntity<Rol> obtenerProductoPorId(@PathVariable Long idRol) {
        return rolRepository.findById(idRol)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint PROTEGIDO para crear un rol (requiere token JWT)
    @PostMapping
    public ResponseEntity<Rol> crearProducto(@RequestBody Rol rol) {
        Rol nuevoRol = rolRepository.save(rol);
        return ResponseEntity.ok(nuevoRol);
    }

    @PutMapping("/actualizarRoles/{idRol}")
    public void actualizarProducto(@PathVariable Long idRol, @RequestBody Rol rol) {
        rol.setIdRol(idRol);
        rolRepository.save(rol);
    }

    @DeleteMapping("/rolEliminar/{idRol}")
    void deleteEmployee(@PathVariable Long idRol) {

        rolRepository.deleteById(idRol);
    }
}
