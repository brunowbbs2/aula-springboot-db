package com.locadora.wbbs.respositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.locadora.wbbs.models.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, UUID>{ 
}
