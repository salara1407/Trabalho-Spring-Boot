package API_REST_Ariel_Joao_Lara.model;

import jakarta.persistence.*;
/*traz para dentro da sua classe Java todas as anotações da JPA 
 * (Jakarta Persistence API) — que é a biblioteca do Spring Data JPA responsável 
 * por transformar uma classe Java comum em uma tabela no banco de dados.*/

@Entity
@Table(name = "tb_produtos")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) /*Equivale ao auto increment, o banco vai gerar automaticamente*/
	private Integer id;
	
	@Column(nullable = false) /*Equivale ao Not Null, a coluna não pode ficar vazia*/
	private String nome;
	
	@Column(nullable = false) 
	private double preco;
	
	@Column(nullable = false, unique = true)
	private Integer codigo;
	
	@Column(nullable = false)
	private String validade;
	
	@Column(nullable = false)
	private  Integer tamanho;
	
	@Enumerated(EnumType.STRING)
	private StatusProdutoEnum status;
	
	public Produto() {
    }
	
	public Produto(String nome,double preco,Integer codigo, String validade, Integer tamanho, StatusProdutoEnum status ) {
	
		this.nome = nome;
		this.preco = preco;
		this.codigo = codigo;
		this.validade = validade;
		this.tamanho = tamanho;
		this.status = status;
	}

	/*GET E SET*/

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	
	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getValidade() {
		return validade;
	}

	public void setValidade(String validade) {
		this.validade = validade;
	}

	public Integer getTamanho() {
		return tamanho;
	}

	public void setTamanho(Integer tamanho) {
		this.tamanho = tamanho;
	}

	public StatusProdutoEnum getStatus() {
		return status;
	}

	public void setStatus(StatusProdutoEnum status) {
		this.status = status;
	}

	
}
