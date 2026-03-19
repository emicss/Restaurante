package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "CATEGORIAS")
@Data
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
}