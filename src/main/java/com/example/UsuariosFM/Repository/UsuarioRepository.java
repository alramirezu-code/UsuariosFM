package com.example.UsuariosFM.Repository;

import com.example.UsuariosFM.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findBynombreUsuario(String nombreUsuario);
}
