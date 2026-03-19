package utez.edu.mx.Restaurante.repository;

import utez.edu.mx.Restaurante.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Integer> {
}