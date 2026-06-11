package com.baozi.store.service;

import com.baozi.store.model.Cliente;
import com.baozi.store.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada de Serviço para Cliente.
 *
 * Contém a lógica de negócio relacionada ao gerenciamento de clientes.
 * Atua como intermediário entre o Controller e o Repository.
 */
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /** Cadastra um novo cliente. */
    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    /** Busca um cliente pelo ID. Retorna Optional (pode estar vazio). */
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    /** Retorna a lista completa de clientes cadastrados. */
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    /**
     * Remove um cliente pelo ID.
     * @return true se o cliente existia e foi removido, false caso contrário.
     */
    public boolean deletar(Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
