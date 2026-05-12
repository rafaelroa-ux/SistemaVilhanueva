/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teste;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
/**
 *
 * @author u07785254141
 */
public class Jdbcrud {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url,user,password;
            url="jdbc:mysql://10.7.0.51:33062/db_marcos_vilhanueva";
            user="marcos_vilhanueva";
            password="marcos_vilhanueva";
            //url="jdbc://mysql/localhost/db_marcos_vilhanueva";
            //user="marcos_vilhanueva";
            //password="marcos_vilhanueva";
            Connection cnt;
            cnt=DriverManager.getConnection(url,user,password);
            //117
            Statement stm = cnt.createStatement();
stm.executeUpdate("INSERT INTO mpv_usuarios (mpv_idusuarios, mpv_nome, mpv_apelido, mpv_cpf) VALUES (119, 'sk8', 'shit', '98754912216')");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Jdbcrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Jdbcrud.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        System.out.println("rodou");
    }
}
