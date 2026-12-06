package com.example.UsuariosFM.Controller;

import com.example.UsuariosFM.Model.Comuna;
import com.example.UsuariosFM.Repository.ComunaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/comunas")
@CrossOrigin(origins = "http://localhost:5174")
public class ComunaController {

    private final ComunaRepository comunaRepository;

    public ComunaController(ComunaRepository comunarepository) {
        this.comunaRepository = comunarepository;
    }

    // Endpoint PÚBLICO para consultar todos las comunas
    @GetMapping
    public List<Comuna> listarProductos() {
        return comunaRepository.findAll();
    }

    // Endpoint PÚBLICO para consultar una comuna por ID
    @GetMapping("/comunas/{idComuna}")
    public ResponseEntity<Comuna> obtenerProductoPorId(@PathVariable Long idComuna) {
        return comunaRepository.findById(idComuna)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint PROTEGIDO para crear una comuna (requiere token JWT)
    @PostMapping
    public ResponseEntity<Comuna> crearProducto(@RequestBody Comuna comuna) {
        Comuna nuevaComuna = comunaRepository.save(comuna);
        return ResponseEntity.ok(nuevaComuna);
    }

    @PutMapping("/actualizarComunas/{idComuna}")
    public void actualizarProducto(@PathVariable Long idComuna, @RequestBody Comuna comuna) {
        comuna.setIdComuna(idComuna);
        comunaRepository.save(comuna);
    }

    @DeleteMapping("/comunasEliminar/{idComuna}")
    void deleteEmployee(@PathVariable Long idComuna) {

        comunaRepository.deleteById(idComuna);
    }
}
