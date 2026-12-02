
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JOptionPane;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        String usuario = "root";
        String senha = "";

        // Usuario e senha do MySQL ficam no arquivo db.properties, que nao vai para o GitHub.
        // Sem esse arquivo, conecta como root sem senha.
        try {
            Properties config = new Properties();
            FileInputStream arquivo = new FileInputStream("db.properties");
            config.load(arquivo);
            arquivo.close();
            usuario = config.getProperty("usuario", usuario);
            senha = config.getProperty("senha", senha);
        } catch (IOException erro) {
            // arquivo nao existe: continua com root sem senha
        }

        try {

            conn = DriverManager.getConnection("jdbc:mysql://localhost/uc11?useSSL=false", usuario, senha);

        } catch (SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO" + erro.getMessage());
        }
        return conn;
    }
    
}
