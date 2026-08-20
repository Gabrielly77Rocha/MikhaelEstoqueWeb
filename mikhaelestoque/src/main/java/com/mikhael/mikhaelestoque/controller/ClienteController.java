package com.mikhael.mikhaelestoque.controller;

import com.mikhael.mikhaelestoque.model.Cliente;
import com.mikhael.mikhaelestoque.service.ClienteService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @RequestBody Cliente cliente) {

        try {

            return ResponseEntity.ok(
                    clienteService.cadastrar(cliente));

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}