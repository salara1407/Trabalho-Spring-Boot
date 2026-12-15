package API_REST_Ariel_Joao_Lara.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import API_REST_Ariel_Joao_Lara.model.Produto;
import API_REST_Ariel_Joao_Lara.model.StatusProdutoEnum;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

	List<Produto> findByNomeContainingIgnoreCase (String Nome);
	///findByNomeContainingIgnoreCase busca derivada que Westn pediu
	/// busca um produto pelo nome
	/*retorna um produto se existir um produto com nome identico ao passado no parametro*/

	List<Produto> findByStatus (StatusProdutoEnum status);
	///busca por status do produto
	
	Optional<Produto> findByCodigo(Integer codigo);
}
