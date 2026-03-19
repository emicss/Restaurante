package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "ORDENES")
@Data
public class Orden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Usuario cliente;

    @ManyToOne
    @JoinColumn(name = "id_mesero")
    private Empleado mesero;

    @ManyToOne
    @JoinColumn(name = "id_cocinero")
    private Empleado cocinero;

    @ManyToOne
    @JoinColumn(name = "id_mesa")
    private Mesa mesa;

    private String estado_preparacion;
    private LocalDateTime fecha_creacion;
    private LocalDateTime fecha_toma_mesero;
    private LocalDateTime fecha_toma_cocinero;
    private LocalDateTime fecha_finalizacion;
}