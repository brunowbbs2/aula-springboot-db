package com.locadora.wbbs.services;

import com.locadora.wbbs.dto.VeiculoDTO;
import com.locadora.wbbs.models.Veiculo;
import com.locadora.wbbs.respositories.VeiculoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    public VeiculoService(VeiculoRepository respository){
        this.veiculoRepository = respository;
    }

   
    // private List<Veiculo> veiculos = new ArrayList<>();
    // private Long id = 1L;

    public UUID cadastrarVeiculo(VeiculoDTO dto){

        Veiculo veiculo = new Veiculo();
        veiculo.setModelo(dto.getModelo());
        veiculo.setMarca(dto.getMarca());
        veiculo.setCor(dto.getCor());
        veiculo.setAlugado(dto.getAlugado());

        this.veiculoRepository.save(veiculo);

        return veiculo.getId();

    }


    // public Long cadastrarVeiculo(VeiculoDTO dto){
    //     Veiculo veiculo = new Veiculo(id, dto.getModelo(), dto.getMarca(), dto.getCor(), dto.getAlugado());
    //     veiculos.add(veiculo);
    //    return id++;
    // }

    // BUSCAR UM VEICULO POR ID
    // public VeiculoDTO buscarPorId(Long id){

    //     Veiculo veiculo = veiculos.stream()
    //             .filter(item->item.getId().equals(id))
    //             .findFirst().orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso nao encontrado"));

    //     return new VeiculoDTO(veiculo.getId(), veiculo.getModelo(), veiculo.getMarca(), veiculo.getCor(), veiculo.getAlugado());

    // }


    //BUSCAR TODOS OS VEICULOS
    // public List<VeiculoDTO> buscarTodos(){
    //     return veiculos.stream()
    //             .map((veiculo)-> new VeiculoDTO(veiculo.getId(), veiculo.getModelo(), veiculo.getMarca(), veiculo.getCor(), veiculo.getAlugado())).collect(Collectors.toList());
    // }


    //REMOVER POR ID
    // public void removerPorId(Long id){
    //     boolean removido =  veiculos.removeIf(item->item.getId().equals(id));

    //     if(!removido){
    //         throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso nao encontrado");
    //     }
    // }


    // ATUALIZACAO
    // public VeiculoDTO editar(Long id, VeiculoDTO dto){

    //     Veiculo veiculo = veiculos.stream()
    //             .filter(item->item.getId().equals(id))
    //             .findFirst().orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso nao encontrado"));

    //     veiculo.setModelo(dto.getModelo());
    //     veiculo.setMarca(dto.getMarca());
    //     veiculo.setCor(dto.getCor());
    //     veiculo.setAlugado(dto.getAlugado());

    //     return new VeiculoDTO(veiculo.getId(), veiculo.getModelo(),veiculo.getMarca(), veiculo.getCor(), veiculo.getAlugado());

    // }

}
