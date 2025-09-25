package com.example.demo.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Entity(name = "Usuario")
@Table(name = "USUARIO")
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Size(min = 3, max = 20, message = "el nombre debe tener mas de 3 letras y menos de 20.")
    @Column(name = "name")
    private String nombre;
    private String apellidos;
    @Min(value = 18, message = "el usuario debe tener 18+")
    private Integer edad;

    public Usuario(){
        this.id = 0L;
        this.nombre = "";
        this.apellidos = "";
        this.edad = 0;
    }


}
