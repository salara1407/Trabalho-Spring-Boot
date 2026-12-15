package API_REST_Ariel_Joao_Lara.repository;
/*É ponte entre o código java e o banco de dados, a camada repository éresponsável
 * por executar isso no banco*/

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import API_REST_Ariel_Joao_Lara.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
/*Cliente repository utiliza a tabela cliente que tem chave primaria Integer Id*/
	
	Optional<Cliente> findByTelefone(String telefone);
	///findyTelefone Consulta  derivada que Westn pediu
	/// busca um cliente pelo telefone
	/*Optional<Cliente> retorna um cliente se existir cliente com aquele telefone*/
}
