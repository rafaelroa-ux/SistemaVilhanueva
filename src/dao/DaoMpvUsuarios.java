package dao;

import bean.MpvUsuarios;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import teste.JdbcCrud;

public class DaoMpvUsuarios extends DaoAbstract {

    // DADOS DA CONEXÃO
    private final String URL = "jdbc:mysql://10.7.0.51:33062/db_marcos_vilhanueva";
    private final String USER = "marcos_vilhanueva";
    private final String PASSWORD = "marcos_vilhanueva";

    @Override
    public void insert(Object object) {

        MpvUsuarios mpvUsuarios = (MpvUsuarios) object;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection cnt = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO mpv_usuarios "
                    + "(mpv_idusuarios, mpv_nome, mpv_apelido, "
                    + "mpv_cpf, mpv_datanascimento, mpv_nivel, "
                    + "mpv_senha, mpv_ativo) "
                    + "VALUES (?,?,?,?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, mpvUsuarios.getMpvIdUsuarios());
            pst.setString(2, mpvUsuarios.getMpvNome());
            pst.setString(3, mpvUsuarios.getMpvApelido());
            pst.setString(4, mpvUsuarios.getMpvCpf());

            pst.setDate(5, null);

            pst.setInt(6, mpvUsuarios.getMpvNivel());
            pst.setString(7, mpvUsuarios.getMpvSenha());
            pst.setString(8, mpvUsuarios.getMpvAtivo());

            pst.executeUpdate();

            System.out.println("Usuário cadastrado com sucesso!");

            pst.close();
            cnt.close();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    @Override
    public void update(Object object) {

        MpvUsuarios mpvUsuarios = (MpvUsuarios) object;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection cnt = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "UPDATE mpv_usuarios SET "
                    + "mpv_nome = ?, "
                    + "mpv_apelido = ?, "
                    + "mpv_cpf = ?, "
                    + "mpv_nivel = ?, "
                    + "mpv_senha = ?, "
                    + "mpv_ativo = ? "
                    + "WHERE mpv_idusuarios = ?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setString(1, mpvUsuarios.getMpvNome());
            pst.setString(2, mpvUsuarios.getMpvApelido());
            pst.setString(3, mpvUsuarios.getMpvCpf());
            pst.setInt(4, mpvUsuarios.getMpvNivel());
            pst.setString(5, mpvUsuarios.getMpvSenha());
            pst.setString(6, mpvUsuarios.getMpvAtivo());
            pst.setInt(7, mpvUsuarios.getMpvIdUsuarios());

            pst.executeUpdate();

            System.out.println("Usuário atualizado com sucesso!");

            pst.close();
            cnt.close();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    @Override
    public void delete(Object object) {

        MpvUsuarios mpvUsuarios = (MpvUsuarios) object;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection cnt = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "DELETE FROM mpv_usuarios "
                    + "WHERE mpv_idusuarios = ?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, mpvUsuarios.getMpvIdUsuarios());

            pst.executeUpdate();

            System.out.println("Usuário removido com sucesso!");

            pst.close();
            cnt.close();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    @Override
    public Object list(int id) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection cnt = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "SELECT * FROM mpv_usuarios "
                    + "WHERE mpv_idusuarios = ?";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("mpv_idusuarios"));
                System.out.println("Nome: " + rs.getString("mpv_nome"));
                System.out.println("Apelido: " + rs.getString("mpv_apelido"));
                System.out.println("CPF: " + rs.getString("mpv_cpf"));
                System.out.println("Nível: " + rs.getInt("mpv_nivel"));
                System.out.println("Senha: " + rs.getString("mpv_senha"));
                System.out.println("Ativo: " + rs.getString("mpv_ativo"));

            }

            rs.close();
            pst.close();
            cnt.close();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }

        return null;
    }

    @Override
    public Object listAll() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection cnt = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "SELECT * FROM mpv_usuarios";

            PreparedStatement pst = cnt.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("-------------------------");
                System.out.println("ID: " + rs.getInt("mpv_idusuarios"));
                System.out.println("Nome: " + rs.getString("mpv_nome"));
                System.out.println("Apelido: " + rs.getString("mpv_apelido"));
                System.out.println("CPF: " + rs.getString("mpv_cpf"));
                System.out.println("Nível: " + rs.getInt("mpv_nivel"));
                System.out.println("Senha: " + rs.getString("mpv_senha"));
                System.out.println("Ativo: " + rs.getString("mpv_ativo"));

            }

            rs.close();
            pst.close();
            cnt.close();

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JdbcCrud.class.getName()).log(Level.SEVERE, null, ex);

        }

        return null;
    }
}