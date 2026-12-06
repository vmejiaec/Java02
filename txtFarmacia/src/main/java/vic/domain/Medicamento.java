package vic.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Medicamento(
        String codigo,
        String nombre,
        String laboratorio,
        int stock,
        BigDecimal precio_unitario,
        LocalDate fecha_vencimiento
    ){  }