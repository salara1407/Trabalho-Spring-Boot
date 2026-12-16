package API_REST_Ariel_Joao_Lara.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import API_REST_Ariel_Joao_Lara.model.Cliente;
import API_REST_Ariel_Joao_Lara.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

/*As anotações @Get, @post etc.. são os endpoints*/
	    @Autowired
	    private ClienteService clienteService;

	    @PostMapping
	    public ResponseEntity<?> criar(@RequestBody Cliente cliente) {
	        try {
	            Cliente novoCliente = clienteService.salvar(cliente);
	            return ResponseEntity.status(HttpStatus.CREATED).body(novoCliente);
	        } catch (IllegalArgumentException e) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	        }
	    }

	    @GetMapping
	    public ResponseEntity<List<Cliente>> listarTodos() {
	        return ResponseEntity.ok(clienteService.listarTodos());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
	        try {
	            return ResponseEntity.ok(clienteService.buscarPorId(id));
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }

	    @GetMapping("/telefone/{telefone}")
	    public ResponseEntity<?> buscarPorTelefone(@PathVariable String telefone) {
	        try {
	            return ResponseEntity.ok(clienteService.buscarPorTelefone(telefone));
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<?> atualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {
	        try {
	            Cliente clienteAtualizado = clienteService.atualizar(id, cliente);
	            return ResponseEntity.ok(clienteAtualizado);
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> deletar(@PathVariable Integer id) {
	        try {
	            clienteService.deletar(id);
	            return ResponseEntity.noContent().build();
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }

}
