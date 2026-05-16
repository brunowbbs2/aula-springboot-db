package com.locadora.wbbs.models;


import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

//MODEL -> RESPONSAVEL POR REPRESENTAR UM OBJETO REAL NO SISTEMA

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name="tb_veiculos")
public class Veiculo {

    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID Id;

    // @Column(name="md", nullable = false)
    private String modelo;
    private String marca;
    private String cor;
    private Boolean alugado;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
