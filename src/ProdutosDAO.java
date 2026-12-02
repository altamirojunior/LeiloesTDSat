/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    // Retorna true se o produto foi gravado no banco e false se deu erro
    public boolean cadastrarProduto (ProdutosDTO produto){

        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            conn.close();
            return true;
        } catch (SQLException erro) {
            System.out.println("Erro ao cadastrar produto: " + erro.getMessage());
            return false;
        }
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){

        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return listagem;
        }
        String sql = "SELECT id, nome, valor, status FROM produtos";

        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
            conn.close();
        } catch (SQLException erro) {
            System.out.println("Erro ao listar produtos: " + erro.getMessage());
        }
        return listagem;
    }

    // Muda o status do produto para "Vendido".
    // Retorna true se vendeu e false se o ID nao existe, se o produto ja estava vendido ou se deu erro
    public boolean venderProduto(int id){

        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status <> 'Vendido'";

        try {
            prep = conn.prepareStatement(sql);
            prep.setInt(1, id);
            int linhasAlteradas = prep.executeUpdate();
            conn.close();
            return linhasAlteradas > 0;
        } catch (SQLException erro) {
            System.out.println("Erro ao vender produto: " + erro.getMessage());
            return false;
        }
    }

    // Igual ao listarProdutos, mas traz so os produtos com status "Vendido"
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){

        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return listagem;
        }
        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido'";

        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
            conn.close();
        } catch (SQLException erro) {
            System.out.println("Erro ao listar produtos vendidos: " + erro.getMessage());
        }
        return listagem;
    }


}

