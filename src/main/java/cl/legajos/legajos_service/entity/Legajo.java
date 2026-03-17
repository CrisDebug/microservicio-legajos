package cl.legajos.legajos_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name = "LEGAJOS")
public class Legajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_legajo;

    private String titulo_legajo;
    private String creador_legajo;
    private int año_creacion;
    private String seccion;

    // Getters y setters
    public Long getId_legajo() { return id_legajo; }
    public void setId_legajo(Long id_legajo) { this.id_legajo = id_legajo; }

    public String getTitulo_legajo() { return titulo_legajo; }
    public void setTitulo_legajo(String titulo_legajo) { this.titulo_legajo = titulo_legajo; }

    public String getCreador_legajo() { return creador_legajo; }
    public void setCreador_legajo(String creador_legajo) { this.creador_legajo = creador_legajo; }

    public int getAño_creacion() { return año_creacion; }
    public void setAño_creacion(int año_creacion) { this.año_creacion = año_creacion; }

    public String getSeccion() { return seccion; }
    public void setSeccion(String seccion) { this.seccion = seccion; }
}