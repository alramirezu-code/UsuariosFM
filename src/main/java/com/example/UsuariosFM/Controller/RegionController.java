package com.example.UsuariosFM.Controller;

import com.example.UsuariosFM.Model.Region;
import com.example.UsuariosFM.Repository.RegionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/regiones")
@CrossOrigin(origins = "http://localhost:5174")
public class RegionController {
    private final RegionRepository regionRepository;

    public RegionController(RegionRepository regionrepository) {
        this.regionRepository = regionrepository;
    }

    // Endpoint PÚBLICO para consultar todos los roles
    @GetMapping
    public List<Region> listarProductos() {
        return regionRepository.findAll();
    }

    // Endpoint PÚBLICO para consultar un rol por ID
    @GetMapping("/roles/{idRegion}")
    public ResponseEntity<Region> obtenerProductoPorId(@PathVariable Long idRegion) {
        return regionRepository.findById(idRegion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint PROTEGIDO para crear un rol (requiere token JWT)
    @PostMapping
    public ResponseEntity<Region> crearProducto(@RequestBody Region region) {
        Region nuevoRegion = regionRepository.save(region);
        return ResponseEntity.ok(nuevoRegion);
    }

    @PutMapping("/actualizarRegiones/{idRegion}")
    public void actualizarProducto(@PathVariable Long idRegion, @RequestBody Region region) {
        region.setIdRegion(idRegion);
        regionRepository.save(region);
    }

    @DeleteMapping("/rolEliminar/{idRegion}")
    void deleteEmployee(@PathVariable Long idRegion) {

        regionRepository.deleteById(idRegion);
    }
}
