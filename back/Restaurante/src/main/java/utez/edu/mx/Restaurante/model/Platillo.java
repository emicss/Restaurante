package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "PLATILLOS")
@Data
public class Platillo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "categoria") // Coincide con el FK de tu SQL
    private Categoria categoria;

    private Float precio;
    private String url_imagen;
    private String estado;
}