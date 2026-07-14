package com.ps.productores.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="productor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Productor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false,length = 100)
    private String nombre;

    @Column(nullable = false,unique = true,length = 20)
    private String rut;

    @Column(nullable = false,length = 100)
    private String email;

    @Column(length = 20)
    private String telefono;

    @Column(nullable = false,length = 50)
    private String clasificacion;

}
