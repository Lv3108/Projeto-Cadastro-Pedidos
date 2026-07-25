package exercicio.pedidos.service;


import exercicio.pedidos.HandlersExceptions.ConflictException;
import exercicio.pedidos.HandlersExceptions.ResourceNotFoundException;
import exercicio.pedidos.dto.ClientesRequest;
import exercicio.pedidos.dto.ClientesResponse;
import exercicio.pedidos.model.Clientes;
import exercicio.pedidos.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class ClientesService {

    @Autowired
    private ClientesRepository repository;

    public Clientes save(ClientesRequest clientes) {
        if(repository.existsByName(clientes.getName()) || repository.existsByEmail(clientes.getEmail())) {
            throw new ConflictException("Usuário já cadastrado com name ou email!");
        }
        Clientes clientes1 = new Clientes();

        clientes1.setName(clientes.getName());
        clientes1.setEmail(clientes.getEmail());
        clientes1.setTelefone(clientes.getTelefone());
        clientes1.setDataCadastrado(clientes.getDataCadastrado());

        return repository.save(clientes1);
    }
    public void deleteById(Long id) {
        if(!repository.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não eoncontrado!");
        }
            repository.deleteById(id);
    }
    public Clientes atualizar(ClientesRequest clientes, Long id) {
        Clientes clientes1 = repository.findById(id)
                .orElseThrow(()->
                    new ResourceNotFoundException("Cliente com esse ID não encontrado!"));

        clientes1.setName(clientes.getName());
        clientes1.setEmail(clientes.getEmail());
        clientes1.setTelefone(clientes.getTelefone());
        clientes1.setDataCadastrado(clientes.getDataCadastrado());

        return repository.save(clientes1);
    }
    public List<ClientesResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(clientes -> {
                            ClientesResponse dto = new ClientesResponse();
                            dto.setName(clientes.getName());
                            dto.setEmail(clientes.getEmail());
                            dto.setTelefone(clientes.getTelefone());
                            dto.setDataCadastrado(clientes.getDataCadastrado());

                            return dto;
                        })
                .toList();
    }
    public Optional<ClientesResponse> findById(Long id) {
        return repository.findById(id)
                .map(clientes -> {
                    ClientesResponse dto = new ClientesResponse();
                    dto.setName(clientes.getName());
                    dto.setEmail(clientes.getEmail());
                    dto.setTelefone(clientes.getTelefone());
                    dto.setDataCadastrado(clientes.getDataCadastrado());

                    return dto;
                });
    }
}
