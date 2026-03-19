package utez.edu.mx.Restaurante.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "USUARIOS")
@Data
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre_completo;
    private String correo_electronico;
    private String contrasena;
    private Integer puntos;
}