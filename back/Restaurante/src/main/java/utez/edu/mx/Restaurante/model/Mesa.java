package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "MESAS")
@Data
public class Mesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer numero;
    private String estado;
}
