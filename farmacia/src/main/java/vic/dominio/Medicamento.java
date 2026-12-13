package vic.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Medicamento{
    // Atributos
    private String codigo;
    private String nombre;
    private String laboratorio;
    private int stock;
    private BigDecimal precioUnitario;
    private LocalDate fechaVencimiento;

    // Constructor
    public Medicamento (
            String codigo,
            String nombre,
            String laboratorio,
            int stock,
            BigDecimal precioUnitario,
            LocalDate fechaVencimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.fechaVencimiento = fechaVencimiento;
    }

    public Medicamento (
            String codigo,
            String nombre,
            String laboratorio,
            String stock,
            String precioUnitario,
            String fechaVencimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        try{
          this.stock = Integer.parseInt(stock);
          this.precioUnitario = new BigDecimal(precioUnitario);
          this.fechaVencimiento = LocalDate.parse(fechaVencimiento);
        }
        catch(Exception e){
          String mensaje = "Error al convertir datos " + e.getMessage();
          throw new RuntimeException(mensaje,e);
        }

    }

    // Métodos getters
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public String getLaboratorio(){return laboratorio;}
    public int getStock(){return stock;}
    public BigDecimal getPrecioUnitario(){return precioUnitario;}
    public LocalDate getFechaVencimiento(){return fechaVencimiento;}

}
