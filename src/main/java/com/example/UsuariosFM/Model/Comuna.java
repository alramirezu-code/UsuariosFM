package com.example.UsuariosFM.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "comunas")
public class Comuna {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idComuna;
    private String nombreComuna;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    Region region;

    public Comuna(Long idComuna, String nombreComuna, Region region) {
        this.idComuna = idComuna;
        this.nombreComuna = nombreComuna;
        this.region = region;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public String getNombreComuna() {
        return nombreComuna;
    }

    public void setNombreComuna(String nombreComuna) {
        this.nombreComuna = nombreComuna;
    }

    public Long getIdComuna() {
        return idComuna;
    }

    public void setIdComuna(Long idComuna) {
        this.idComuna = idComuna;
    }
}
