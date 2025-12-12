package mx.uam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.uam.model.entity.Movimiento;

public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {

}
