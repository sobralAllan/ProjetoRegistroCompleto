package registro;
import java.time.LocalDate;


public class Pessoa {
	
	private int codigo;
	private String nome;
	private LocalDate dtNascimento;
	
	public Pessoa() {
		this.codigo = 0;
		this.nome   = "";
		this.dtNascimento = LocalDate.now();//Instância de datahora
	}//fim da classe Pessoa
	
	public Pessoa(int codigo, String nome, LocalDate dtNascimento) {
		setCodigo(codigo);
		setNome(nome);
		setData(dtNascimento);
	}//fim do construtor
	
	public int getCodigo() {
		return this.codigo;
	}//fim do getCodigo
	
	public String getNome() {
		return this.nome;
	}//fim do nome
	
	public LocalDate getDtNascimento() {
		return this.dtNascimento;
	}//fim do dtNascimento
	
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}//fim do setCodigo
	
	public void setNome(String nome) {
		this.nome = nome;
	}//fim do setNome
	
	public void setData(LocalDate dtNascimento) {
		this.dtNascimento = dtNascimento;
	}//fim do método
	
	public String imprimir() {
		return "\nCódigo: " + getCodigo() +"\nNome: " + getNome() + "\nData de Nascimento: " + getDtNascimento(); 
	}//fim do método
	
	
	
	
}//fim da classe
