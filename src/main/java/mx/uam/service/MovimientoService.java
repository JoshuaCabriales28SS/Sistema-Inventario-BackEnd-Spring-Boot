package mx.uam.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.uam.model.dto.MovimientoDTO;
import mx.uam.model.entity.Movimiento;
import mx.uam.model.entity.Producto;
import mx.uam.repository.MovimientoRepository;
import mx.uam.repository.ProductoRepository;

@Service
public class MovimientoService {
    @Autowired
    private MovimientoRepository movimientoRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public List<MovimientoDTO> findAll() {
        return movimientoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public MovimientoDTO findById(Integer id) {
        if (id == null) {
            return null;
        }
        Optional<Movimiento> movimiento = movimientoRepository.findById(id);
        return movimiento.map(this::toDTO).orElse(null);
    }

    public MovimientoDTO create(MovimientoDTO dto) {
        if (dto == null || dto.getProducto_id() == null) {
            return null;
        }
        Optional<Producto> productoOpt = productoRepository.findById(dto.getProducto_id());
        if (!productoOpt.isPresent()) {
            return null;
        }
        Movimiento movimiento = new Movimiento();
        movimiento.setFecha(dto.getFecha());
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setTipo(dto.getTipo());
        movimiento.setActivo(dto.getActivo());
        movimiento.setProducto(productoOpt.get());
        Movimiento saved = movimientoRepository.save(movimiento);
        return toDTO(saved);
    }

    public MovimientoDTO update(Integer id, MovimientoDTO dto) {
        if (id == null || dto == null || dto.getProducto_id() == null) {
            return null;
        }
        Optional<Movimiento> movimientoOpt = movimientoRepository.findById(id);
        Optional<Producto> productoOpt = productoRepository.findById(dto.getProducto_id());
        if (!movimientoOpt.isPresent() || !productoOpt.isPresent()) {
            return null;
        }
        Movimiento movimiento = movimientoOpt.get();
        movimiento.setFecha(dto.getFecha());
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setTipo(dto.getTipo());
        movimiento.setActivo(dto.getActivo());
        movimiento.setProducto(productoOpt.get());
        Movimiento updated = movimientoRepository.save(movimiento);
        return toDTO(updated);
    }

    public boolean delete(Integer id) {
        if (id == null || !movimientoRepository.existsById(id)) {
            return false;
        }

        Movimiento movimiento = movimientoRepository.findById(id).orElse(null);
        if(movimiento == null) {
            return false;
        }
        movimiento.setActivo(false);
        movimientoRepository.save(movimiento);
        return true;
    }

    private MovimientoDTO toDTO(Movimiento movimiento) {
        MovimientoDTO dto = new MovimientoDTO();
        dto.setId(movimiento.getId());
        dto.setFecha(movimiento.getFecha());
        dto.setCantidad(movimiento.getCantidad());
        dto.setTipo(movimiento.getTipo());
        dto.setActivo(movimiento.getActivo());
        dto.setProducto_id(movimiento.getProducto() != null ? movimiento.getProducto().getId() : null);
        return dto;
    }
}
