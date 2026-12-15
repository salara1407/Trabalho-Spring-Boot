package API_REST_Ariel_Joao_Lara.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import API_REST_Ariel_Joao_Lara.model.Cliente;
import API_REST_Ariel_Joao_Lara.repository.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
    private ClienteRepository cliente;

	public Cliente salvar(Cliente clienteAdd) {
        if (cliente.findByTelefone(clienteAdd.getTelefone()).isPresent()) {
            throw new IllegalArgumentException("Já existe um cliente com este telefone.");
        }
        return cliente.save(clienteAdd);
    }

    public List<Cliente> listarTodos() {
        return cliente.findAll();
    }

    public Cliente buscarPorId(Integer id) {
        return cliente.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Cliente buscarPorTelefone(String telefone) {
        return cliente.findByTelefone(telefone)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado" ));
    }

    public Cliente atualizar(Integer id, Cliente clienteAtualizado) {
        Cliente clienteExistente = buscarPorId(id);

        clienteExistente.setNome(clienteAtualizado.getNome());
        clienteExistente.setTelefone(clienteAtualizado.getTelefone());
        clienteExistente.setEmail(clienteAtualizado.getEmail());
        clienteExistente.setEndereco(clienteAtualizado.getEndereco());

        return cliente.save(clienteExistente);
    }

    public void deletar(Integer id) {
        Cliente clienteExistente = buscarPorId(id);
        cliente.delete(clienteExistente);
    }

}