package com.mikhael.mikhaelestoque.service;

import com.mikhael.mikhaelestoque.model.Cliente;
import com.mikhael.mikhaelestoque.repository.ClienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }

        if (cliente.getNome() == null
                || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome do cliente é obrigatório.");
        }

        if (cliente.getEmail() == null
                || cliente.getEmail().trim().isEmpty()
                || !cliente.getEmail().contains("@")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        if (cliente.getTelefone() == null
                || cliente.getTelefone().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Telefone é obrigatório.");
        }

        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }
}