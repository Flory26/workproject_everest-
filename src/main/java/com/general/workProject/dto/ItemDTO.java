package com.general.workProject.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ItemDTO {

    private Long id;

    @NotBlank(message = "Il nome è obbligatorio")
    @Size(min = 2, max = 100, message = "Il nome deve essere tra 2 e 100 caratteri")
    private String nome;

    @Size(max = 255, message = "La descrizione non può superare 255 caratteri")
    private String descrizione;

    @Positive(message = "Il prezzo deve essere positivo")
    private Double prezzo;

    @Min(value = 0, message = "La quantità non può essere negativa")
    private Integer quantita;

    private LocalDateTime dataCreazione;
    private Long categoriaId;
    private String categoriaNome;
}