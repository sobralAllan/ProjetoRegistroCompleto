package registro;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;


public class ControlPessoa {
	Scanner entrada;
	Pessoa person;
	DAO dao;
	
	public ControlPessoa() {
		this.entrada = new Scanner(System.in);
		this.person  = new Pessoa();
		this.dao = new DAO();
	}//fim do método construtor
	
	public void entradaDeDados() {
		System.out.println("Informe o código: ");
		int codigo = this.entrada.nextInt();
		
		System.out.println("Informe o nome: ");
		String nome = this.entrada.next();
				
		System.out.println("Informe a Data de nascimento: ");
		String data = this.entrada.next();
		
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");//Conversão para data
		LocalDate dtNascimento = LocalDate.parse(data, formato);
		
		this.person = new Pessoa(codigo, nome, dtNascimento);
	}//fim do entrada de dados
	
	public void entradaDeDadosTela() {
		String codigo = JOptionPane.showInputDialog(null, "Informe o código do usuário: ", "Código", JOptionPane.QUESTION_MESSAGE);
		String nome = JOptionPane.showInputDialog(null, "Informe o nome: ", "Nome", JOptionPane.QUESTION_MESSAGE);
		String dtNascimento = JOptionPane.showInputDialog(null, "Informe a data de nascimento: ", "Data de Nascimento",JOptionPane.QUESTION_MESSAGE);
		//Tentar 
		try {
			String mensagem = ""+ JOptionPane.showConfirmDialog(null,"Confirma o cadastro","Não", JOptionPane.NO_OPTION);
			
			//Validação de mensagem
			if(mensagem.equals("0")) {
				JOptionPane.showMessageDialog(null, "Código: " + codigo + "\nNome: " + nome /*+ "\nData de Nascimento: " + dtNascimento*/, "Resultado", JOptionPane.WARNING_MESSAGE);//VALOR DE NULL
			}else {
				JOptionPane.showMessageDialog(null, "Erro!", "Resultado", JOptionPane.WARNING_MESSAGE);//VALOR DE NULL
			}
		}catch(Exception erro) {
			JOptionPane.showMessageDialog(null, erro, "Resultado", JOptionPane.ERROR_MESSAGE);
		}//fim do catch
	}//fim do entrada de dados TELA
	
	public void imprimir() {
		System.out.println(this.person.imprimir());
	}//fim do método imprimir
	
	public void CadastrarBanco(int codigo, String nome, LocalDate dtNascimento) {
		this.person = new Pessoa(codigo, nome, dtNascimento);
		JOptionPane.showMessageDialog(null, this.dao.inserir(this.person), "Cadastro", JOptionPane.INFORMATION_MESSAGE);
	}//fim do cadastrarBanco
	
	public void ConsultarBanco() {
		JOptionPane.showMessageDialog(null, this.dao.listar(), "Cadastro", JOptionPane.INFORMATION_MESSAGE);
	}//fim do consultar
	
	public void AtualizarBanco(int codigo, String nome, LocalDate dtNascimento) {
		this.person = new Pessoa(codigo, nome, dtNascimento);
		JOptionPane.showMessageDialog(null, this.dao.atualizar(this.person), "Atualizar", JOptionPane.INFORMATION_MESSAGE);
	}//fim do atualizar
	
	public void ExcluirBanco(int codigo) {
		JOptionPane.showMessageDialog(null, this.dao.excluir(codigo), "Excluir", JOptionPane.INFORMATION_MESSAGE);
	}//fim do excluir
	
	public void cadastrar() {
		int codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Informe o código do usuário: ", "Código", JOptionPane.QUESTION_MESSAGE));
		String nome = JOptionPane.showInputDialog(null, "Informe o nome: ", "Nome", JOptionPane.QUESTION_MESSAGE);
		String data = JOptionPane.showInputDialog(null, "Informe a data de nascimento: ", "Data de Nascimento",JOptionPane.QUESTION_MESSAGE);
		try {
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");//Conversão para data
			LocalDate dtNascimento = LocalDate.parse(data, formato);
			
			CadastrarBanco(codigo, nome, dtNascimento);
		}catch(Exception erro) {
			JOptionPane.showMessageDialog(null, erro, "Resultado", JOptionPane.ERROR_MESSAGE);
		}//fim do catch
	}//fim do método
	
	public void atualizar() {
		JOptionPane.showMessageDialog(null, "Atualizar Dados", "Atualizar", JOptionPane.INFORMATION_MESSAGE);
		int codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Informe o código do usuário: ", "Código", JOptionPane.QUESTION_MESSAGE));
		String nome = JOptionPane.showInputDialog(null, "Informe o nome: ", "Nome", JOptionPane.QUESTION_MESSAGE);
		String data = JOptionPane.showInputDialog(null, "Informe a data de nascimento: ", "Data de Nascimento",JOptionPane.QUESTION_MESSAGE);
		try {
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");//Conversão para data
			LocalDate dtNascimento = LocalDate.parse(data, formato);
			
			AtualizarBanco(codigo, nome, dtNascimento);
		}catch(Exception erro) {
			JOptionPane.showMessageDialog(null, erro, "Resultado", JOptionPane.ERROR_MESSAGE);
		}//fim do catch	
	}//fim do atualizar
	
	public void excluir() {
		JOptionPane.showMessageDialog(null, "Excluir Dados", "Excluir", JOptionPane.INFORMATION_MESSAGE);
		int codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Informe o código do usuário: ", "Código", JOptionPane.QUESTION_MESSAGE));
		
		try {			
			ExcluirBanco(codigo);
		}catch(Exception erro) {
			JOptionPane.showMessageDialog(null, erro, "Resultado", JOptionPane.ERROR_MESSAGE);
		}//fim do catch	
	}//fim do atualizar
}//fim da classe ControlPessoa
