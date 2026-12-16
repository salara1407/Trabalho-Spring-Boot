package API_REST_Ariel_Joao_Lara.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import API_REST_Ariel_Joao_Lara.model.Cliente;
import API_REST_Ariel_Joao_Lara.model.Produto;
import API_REST_Ariel_Joao_Lara.model.StatusProdutoEnum;
import API_REST_Ariel_Joao_Lara.repository.ProdutoRepository;

@Service
public class ProdutoService {

	@Autowired /*
				 * O spring pega um objeto produto automaticamente sem que nós precisemos
				 * instancia-lo
				 */
	private ProdutoRepository produto;

	/* MÉTODOS */
	/* FindBy é o método responsável por buscar/filtrar */

	/// LISTAR
	public List<Produto> listarTodos() {
		return produto.findAll();
	}

	/// ADICIONAR
	public Produto adicionarProduto(Produto novoProduto) {
		if (novoProduto.getPreco() <= 0) {
			throw new IllegalArgumentException("O preço do produto deve ser maior que zero.");
		}
		if (buscarPorCodigo(novoProduto.getCodigo()) != null) {
			throw new IllegalArgumentException("Já existe um produto cadastrado com este código.");
		}
		if (novoProduto.getStatus() == null) {
			novoProduto.setStatus(StatusProdutoEnum.DISPONIVEL);
		}
		return produto.save(novoProduto);
	}

	/// BUSCAR POR NOME
	public List<Produto> buscarPorNome(String nome) {
		return produto.findByNomeContainingIgnoreCase(nome);
	}

	/// BUSCAR POR STATUS
	public List<Produto> buscarPorStatus(StatusProdutoEnum status) {
		return produto.findByStatus(status);
	}

	/// buscar por codigo
	public Produto buscarPorCodigo(Integer codigo) {
		return produto.findByCodigo(codigo).orElse(null);
	}

	public Produto buscarPorId(Integer id) {
        return produto.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }
	/// REMOVER
		public void removerProduto(Integer codigo) {
			Produto produtoBuscado = buscarPorCodigo(codigo);
			if (produtoBuscado == null) {
				throw new RuntimeException("Produto não encontrado com o código: " + codigo);
			}
			produto.delete(produtoBuscado);
		}

	/// EDITAR
	public Produto editarProduto(Integer codigo, Produto produtoAtualizado) {
		Produto produtoEditado = buscarPorCodigo(codigo);

		if (produtoEditado == null) {
			throw new RuntimeException("Produto não encontrado com o código: " + codigo);
		}
		if (produtoAtualizado.getPreco() <= 0) {
			throw new IllegalArgumentException("Valor inválido");
		}

		produtoEditado.setNome(produtoAtualizado.getNome());
		produtoEditado.setPreco(produtoAtualizado.getPreco());
		produtoEditado.setValidade(produtoAtualizado.getValidade());
		produtoEditado.setTamanho(produtoAtualizado.getTamanho());
		produtoEditado.setStatus(produtoAtualizado.getStatus());

		return produto.save(produtoEditado);
	}
}