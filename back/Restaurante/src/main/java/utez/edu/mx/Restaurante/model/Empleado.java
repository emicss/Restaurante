package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "EMPLEADOS")
@Data
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre_completo;
    private String correo;
    private String contrasena;
    private String telefono;
    private String turno;
    private String area;
    private String estado;
    private LocalDate fecha_registro;
}