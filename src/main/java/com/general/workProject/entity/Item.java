package com.general.workProject.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 255)
    private String descrizione;

    @Column
    private Double prezzo;

    @Column
    private Integer quantita;

    @Column(name = "data_creazione")
    private LocalDateTime dataCreazione;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
}