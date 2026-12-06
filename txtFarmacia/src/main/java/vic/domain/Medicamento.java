import java.math.BigDecimal;
import java.time.LocalDate;

public class Medicamento {

    private String codigo;
    private String nombre;
    private String laboratorio;
    private int stock;
    private BigDecimal precio_unitario;
    private LocalDate fecha_vencimiento;

    public Medicamento(
        String codigo,
        String nombre,
        String laboratorio,
        int stock,
        BigDecimal precio_unitario,
        LocalDate fecha_vencimiento
    ){
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.stock = stock;
        this.precio_unitario = precio_unitario;
        this.fecha_vencimiento = fecha_vencimiento;
    }
}