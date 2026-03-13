package com.delfines.business;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.delfines.Constante;
import com.delfines.dao.ConnectionFactory;
import com.delfines.vo.Usuario;

public class UsuarioBo {
	public Usuario loginUsuario(Integer idUsuario){
		Usuario usuario = null;
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
            
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT u.id_usuario,u.apellidos_nombres,u.username,u.id_perfil ");
            query.append("FROM dbo.usuario u ");
            query.append("WHERE u.id_usuario=? ");
                        
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, idUsuario);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	usuario=new Usuario();
            	usuario.setIdUsuario(rs.getInt("id_usuario"));
            	usuario.setApellidosNombres(rs.getString("apellidos_nombres"));
            	usuario.setUsername(rs.getString("username"));
            	usuario.setIdPerfil(rs.getInt("id_perfil"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        return usuario;
	}
	
	public Integer validaUsuario(String username,String password){
		Integer idUsuario=0; 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
            
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT u.id_usuario,u.apellidos_nombres,u.username FROM usuario u WHERE u.username=? and u.passwd=? ");
            ps = conn.prepareStatement(query.toString());
            ps.setString(1, username);
            ps.setString(2, password);
            
            rs = ps.executeQuery();
            
            if(rs.next()){
            	idUsuario=rs.getInt("id_usuario");
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return idUsuario;
	}
	
	public Integer changePwd(String username,String password){
		CallableStatement cs = null;
		Integer pk=Constante.ID_INICIAL;
        try {
            
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
        	StringBuilder query = new StringBuilder();
            query.append("{ call dbo.ActualizarUsuario('72647025',?,?,?) }");
            cs = conn.prepareCall(query.toString());
            cs.setString(1, username);
            cs.setString(2, password);
            cs.registerOutParameter(3, java.sql.Types.INTEGER);
            
            cs.execute();
            
            pk=cs.getInt(3);
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (cs != null) {try {cs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        return pk;
	}
	
}
