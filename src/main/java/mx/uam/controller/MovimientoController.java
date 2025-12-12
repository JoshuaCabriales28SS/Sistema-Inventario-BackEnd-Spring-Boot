package mx.uam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import java.util.List;

import mx.uam.model.dto.MovimientoDTO;
import mx.uam.service.MovimientoService;

@RestController
@RequestMapping("/movimientos")
@Tag(name = "Movimiento", description = "Operaciones CRUD para movimientos")
public class MovimientoController {
    @Autowired
    private MovimientoService movimientoService;

    @GetMapping
    @Operation(summary = "Obtener todos los movimientos", description = "Retorna una lista de todos los movimientos")
    public List<MovimientoDTO> getAll() {
        return movimientoService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener movimiento por ID", description = "Retorna un movimiento por su ID")
    public ResponseEntity<MovimientoDTO> getById(@Parameter(description = "ID del movimiento") @PathVariable Integer id) {
        MovimientoDTO dto = movimientoService.findById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    @Operation(summary = "Crear movimiento", description = "Crea un nuevo movimiento")
    public ResponseEntity<MovimientoDTO> create(@RequestBody MovimientoDTO dto) {
        MovimientoDTO created = movimientoService.create(dto);
        if (created == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar movimiento", description = "Actualiza un movimiento existente")
    public ResponseEntity<MovimientoDTO> update(@Parameter(description = "ID del movimiento") @PathVariable Integer id, @RequestBody MovimientoDTO dto) {
        MovimientoDTO updated = movimientoService.update(id, dto);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar movimiento", description = "Elimina un movimiento por su ID")
    public ResponseEntity<Void> delete(@Parameter(description = "ID del movimiento") @PathVariable Integer id) {
        boolean deleted = movimientoService.delete(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
