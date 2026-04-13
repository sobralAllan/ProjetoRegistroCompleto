package registro;

import java.sql.*;
import java.util.*;

public class DAO {

	    // CREATE
	    public String inserir(Pessoa p) {

	        String sql = "INSERT INTO pessoa(codigo, nome, dtNascimento) VALUES (?, ?, ?)";

	        try (Connection con = Conexao.conectar();
	            PreparedStatement stmt = con.prepareStatement(sql)) {
	            stmt.setInt(1, p.getCodigo());
	            stmt.setString(2, p.getNome());
	            stmt.setDate(3, java.sql.Date.valueOf(p.getDtNascimento()));
	            stmt.executeUpdate();
	            return "Inserido com sucesso!";
	        } catch (Exception e) {
	            return e + "\n\n Erro!!!";
	        }//fim do catch
	    }//fim do cadastrar

	    // READ
	    public /*List<Pessoa>*/ String listar() {

	        List<Pessoa> lista = new ArrayList<>();
	        String sql = "SELECT * FROM pessoa";
	        String msg = "";
	        try (Connection con = Conexao.conectar();
	             Statement stmt = con.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	                Pessoa p = new Pessoa();
	                p.setCodigo(rs.getInt("codigo"));
	                p.setNome(rs.getString("nome"));
	                p.setData(rs.getDate("dtNascimento").toLocalDate());
	                msg += "\nCódigo: " + p.getCodigo() + "\nNome: " + p.getNome() + "\nData de Nascimento: " + p.getDtNascimento(); 
	                lista.add(p);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return msg;
	    }//fim do consultar

	    // UPDATE
	    public String atualizar(Pessoa p) {

	        String sql = "UPDATE pessoa SET nome=?, dtNascimento=? WHERE codigo=?";

	        try (Connection con = Conexao.conectar();
	             PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, p.getCodigo());
	            stmt.setString(2, p.getNome());
	            stmt.setDate(3, java.sql.Date.valueOf(p.getDtNascimento()));
	    
	            stmt.executeUpdate();
	            return "Atualizado!";

	        } catch (Exception erro) {
	            return erro + "\n\n Erro!!!";
	        }
	    }//fim do atualizar

	    // DELETE
	    public String excluir(int codigo) {

	        String sql = "DELETE FROM pessoa WHERE codigo=?";

	        try (Connection con = Conexao.conectar();
	             PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, codigo);
	            stmt.executeUpdate();

	            return "Excluído!";

	        } catch (Exception erro) {
	            return erro + "\n\n Erro!!!";
	        }
	    }//fim do excluir
}//fim da Classe
