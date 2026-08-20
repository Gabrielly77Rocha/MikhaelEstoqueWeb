package com.mikhael.mikhaelestoque.controller;

import com.mikhael.mikhaelestoque.model.EstoqueResumo;
import com.mikhael.mikhaelestoque.service.EstoqueService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estoque")
public class EstoqueController {

    private final EstoqueService estoqueService;

    public EstoqueController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @GetMapping
    public List<EstoqueResumo> listar() {
        return estoqueService.listar();
    }
}