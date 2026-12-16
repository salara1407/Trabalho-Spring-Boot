package API_REST_Ariel_Joao_Lara.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import API_REST_Ariel_Joao_Lara.model.Produto;
import API_REST_Ariel_Joao_Lara.model.StatusProdutoEnum;
import API_REST_Ariel_Joao_Lara.service.ProdutoService;

@RestController  /*Identifica a classe como um controlador REST que recebe instruções http e retorna json */
@RequestMapping("/produtos")  /*Define o endereço principal e todas as rotas vão começar com /produtos*/
public class ProdutoController {
	/*Nessa classe controller ficarão os métodos que irão fazer a API funcionar*/

	    @Autowired
	    private ProdutoService produtoP;
	    /*Permite que essa classe controller utilize o que existe na classe ProdutoService*/

	    @PostMapping /*A anotação PostMapping indica que o método após ele é do tipo POST*/
	    public ResponseEntity<?> criar(@RequestBody Produto produto) {
	        try {
	            Produto novoProduto = produtoP.adicionarProduto(produto);
	            return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
	        } catch (IllegalArgumentException e) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	        }
	    }
	    @GetMapping("/{id}")
	    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
	        try {
	            return ResponseEntity.ok(produtoP.buscarPorId(id));
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }
	    @GetMapping
	    public ResponseEntity<List<Produto>> listarTodos() {
	        return ResponseEntity.ok(produtoP.listarTodos());
	    }

	    @GetMapping("/status/{status}")
	    public ResponseEntity<List<Produto>> buscarPorStatus(@PathVariable StatusProdutoEnum status) {
	        return ResponseEntity.ok(produtoP.buscarPorStatus(status));
	    }

	    @GetMapping("/buscar")
	    public ResponseEntity<List<Produto>> buscarPorNome(@RequestParam String nome) {
	        return ResponseEntity.ok(produtoP.buscarPorNome(nome));
	    }

	    @GetMapping("/codigo/{codigo}")
	    public ResponseEntity<?> buscarPorCodigo(@PathVariable Integer codigo) {
	        Produto produto = produtoP.buscarPorCodigo(codigo);
	        if (produto == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body("Produto não encontrado com o código: " + codigo);
	        }
	        return ResponseEntity.ok(produto);
	    }
	    
	    @PutMapping("/{codigo}")
	    public ResponseEntity<?> atualizar(@PathVariable Integer codigo, @RequestBody Produto produto) {
	        try {
	            Produto produtoAtualizado = produtoP.editarProduto(codigo, produto);
	            return ResponseEntity.ok(produtoAtualizado);
	        } catch (IllegalArgumentException e) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> deletar(@PathVariable Integer id) {
	        try {
	            produtoP.removerProduto(id);
	            return ResponseEntity.noContent().build();
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        }
	    }
	
}
