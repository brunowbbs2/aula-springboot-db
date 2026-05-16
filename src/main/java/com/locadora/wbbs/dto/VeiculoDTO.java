package com.locadora.wbbs.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VeiculoDTO {

    private UUID id;
    private String modelo;
    private String marca;
    private String cor;
    private Boolean alugado;

}
