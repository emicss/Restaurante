package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "DETALLES_ORDENES")
@Data
public class DetalleOrden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalles")
    private Integer idDetalles;

    @ManyToOne
    @JoinColumn(name = "id_orden")
    private Orden orden;

    @ManyToOne
    @JoinColumn(name = "platillo_id")
    private Platillo platillo;

    private Integer cantidad;
    private Float subtotal;
    private Float precio_unitario;
    private String nota_cliente;
}