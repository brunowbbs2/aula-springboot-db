package com.locadora.wbbs.controllers;

import com.locadora.wbbs.dto.VeiculoDTO;
import com.locadora.wbbs.services.VeiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {


    private final VeiculoService veiculoService;
    


    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }


    @PostMapping
    public ResponseEntity<Object> cadastrarVeiculo(@RequestBody VeiculoDTO dto){

      UUID id = this.veiculoService.cadastrarVeiculo(dto);

       return ResponseEntity.status(201).body(id);

    }

    // @GetMapping()
    // public ResponseEntity<List<VeiculoDTO>> buscarTodos(){
    //     return ResponseEntity.ok(this.veiculoService.buscarTodos());
    // }

    // @GetMapping("/{id}")
    // public ResponseEntity<VeiculoDTO> buscarPorId(@PathVariable Long id){
    //     return ResponseEntity.ok(this.veiculoService.buscarPorId(id));
    // }

    // @DeleteMapping("/{id}")
    // public ResponseEntity<Void> apagar(@PathVariable Long id){
    //     this.veiculoService.removerPorId(id);
    //     return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    // }

    // @PutMapping("/{id}")
    // public ResponseEntity<VeiculoDTO> editar(@PathVariable Long id, @RequestBody VeiculoDTO dto){
    //     return ResponseEntity.ok(this.veiculoService.editar(id, dto));
    // }
}
