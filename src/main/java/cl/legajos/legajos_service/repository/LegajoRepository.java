package cl.legajos.legajos_service.repository;

import cl.legajos.legajos_service.entity.Legajo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LegajoRepository extends JpaRepository<Legajo, Long> {
    // Aquí podemos agregar consultas personalizadas más adelante
}