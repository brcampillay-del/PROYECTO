package cl.duocuc.veranum_corereserva.controller;


import cl.duocuc.veranum_corereserva.dto.ReservaRequest;
import cl.duocuc.veranum_corereserva.model.Reserva;
import cl.duocuc.veranum_corereserva.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;



@RestController
@RequestMapping("/api/v1/reservas")
@RequiredArgsConstructor

public class ReservaController {

    private final ReservaService reservaService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> crearReserva(@Valid @RequestBody ReservaRequest request) {
        Reserva nuevaReserva = reservaService.crearReserva(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Reserva creada exitosamente", "data", nuevaReserva));
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> obtenerTodas() {
        return ResponseEntity.ok(Map.of("mensaje", "Lista de reservas", "data", reservaService.obtenerTodas()));
    }


    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(Map.of("mensaje", "Detalle de reserva", "data", reservaService.obtenerPorId(id)));
    }


    @GetMapping("/usuario/{rut}")
    public ResponseEntity<Map<String, Object>> obtenerPorRut(@PathVariable String rut) {
        List<Reserva> historial = reservaService.obtenerPorRut(rut);
        return ResponseEntity.ok(Map.of("mensaje", "Historial del usuario", "data", historial));
    }


    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Map<String, Object>> cancelarReserva(@PathVariable Long id) {
        Reserva reservaCancelada = reservaService.cancelarReserva(id);
        return ResponseEntity.ok(Map.of("mensaje", "Reserva cancelada", "data", reservaCancelada));
    }

}