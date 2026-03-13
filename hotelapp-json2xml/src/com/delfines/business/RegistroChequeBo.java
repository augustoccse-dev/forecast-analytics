package com.delfines.business;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import com.delfines.Constante;
import com.delfines.dao.ConnectionFactory;
import com.delfines.vo.Cheque;
import com.delfines.vo.Pago;
import com.delfines.vo.Proveedor;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;

public class RegistroChequeBo {
	
	public List<Value> listarBanco(){
		List<Value> lista = new ArrayList<Value>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT CT_CNUMCTA,CT_CDESCTA FROM DBO.TCP0002CUBA ORDER BY CT_CDESCTA ASC ");
            ps = conn.prepareStatement(query.toString());
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Value obj=new Value();
            	obj.setCodigo(rs.getString("CT_CNUMCTA"));
            	obj.setDenominacion(rs.getString("CT_CDESCTA"));
            	lista.add(obj);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return lista;
	}

	public String getDate60(){
		String fecha=""; 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT convert(varchar(20),getdate()-60,103) hoy ");
            ps = conn.prepareStatement(query.toString());
            
            rs = ps.executeQuery();
            
            if(rs.next()){
            	fecha=rs.getString("hoy");
            }

            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return fecha;
	}
	
	public String getDate(){
		String fecha=""; 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT convert(varchar(20),getdate(),103) hoy ");
            ps = conn.prepareStatement(query.toString());
            
            rs = ps.executeQuery();
            
            if(rs.next()){
            	fecha=rs.getString("hoy");
            }

            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return fecha;
	}
					  
	public List<Cheque> listCheque(String idBanco,Integer idEstado,String fechaRegistroIni,String fechaRegistroFin,Usuario pUser){
		List<Cheque> lista = new ArrayList<Cheque>(); 
		
		CallableStatement cs = null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
        	cs = conn.prepareCall("{CALL DBO.SELECT_TCP0002CHEQ(?,?,?,?,?)}");
        	cs.setString(1, idBanco);
        	cs.setInt(2, idEstado);
        	cs.setString(3, fechaRegistroIni);
        	cs.setString(4, fechaRegistroFin);
        	cs.setInt(5, pUser.getIdPerfil());
            cs.execute();
            
			rs = cs.getResultSet();
            
            while(rs.next()){
            	Cheque obj=new Cheque();
            	obj.setCNUMCTA(rs.getString("CH_CNUMCTA"));
            	obj.setCNUMCHE(rs.getString("CH_CNUMCHE"));
            	obj.setCFECCHE(rs.getString("CH_CFECCHE"));
            	obj.setCDESCTA(rs.getString("CT_CDESCTA"));
            	obj.setCCODMON(rs.getString("CT_CCODMON"));
            	obj.setCNOMCHE(rs.getString("CH_CNOMCHE"));
            	obj.setNIMPOCH(rs.getDouble("CH_NIMPOCH"));
            	obj.setCCODIGO(rs.getString("CH_CCODIGO"));
            	obj.setCCONCEP(rs.getString("CH_CCONCEP"));
            	obj.setNTIPCAM(rs.getDouble("CH_NTIPCAM"));
            	obj.setDFECCHE(rs.getString("CH_DFECCHE"));
            	obj.setCARTERA(rs.getInt("CH_CARTERA"));
            	obj.setCARTERADESC(rs.getString("CH_CARTERA_DESC"));
            	obj.setESTADOCARTERA(rs.getInt("CH_ESTADO_CARTERA"));
            	obj.setESTADOCARTERADESC(rs.getString("CH_ESTADO_CARTERA_DESC"));
            	obj.setCHDFECENT(rs.getString("CH_DFECENT"));
            	//CH_DFECENT
            	lista.add(obj);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (cs != null) {try {cs.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        return lista;
	}

	public void actualizarCheque(String CNUMCTA,String CNUMCHE,String CFECCHE,Integer entregado,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.TCP0002CHEQ SET CH_CARTERA = ?,aud_fecha_registro=getdate(),aud_id_usuario_registro=? ");
            query.append("WHERE LTRIM(RTRIM(CH_CNUMCTA))=? AND LTRIM(RTRIM(CH_CNUMCHE))=? AND LTRIM(RTRIM(CH_CFECCHE))=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, Constante.ESTADO_CHEQUE_ENTREGADO_2);
            ps.setInt(2, pUser.getIdUsuario());
            ps.setString(3, CNUMCTA.trim());
            ps.setString(4, CNUMCHE.trim());
            ps.setString(5, CFECCHE.trim());
            //--
            ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
	}
	
	public void actualizarChequeGirado(String CNUMCTA,String CNUMCHE,String CFECCHE,Integer encartera,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.TCP0002CHEQ SET CH_CARTERA = ?,CH_ESTADO_CARTERA=?,aud_fecha_registro=getdate(),aud_id_usuario_registro=? ");
            query.append("WHERE LTRIM(RTRIM(CH_CNUMCTA))=? AND LTRIM(RTRIM(CH_CNUMCHE))=? AND LTRIM(RTRIM(CH_CFECCHE))=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, Constante.ESTADO_CHEQUE_CARTERA_1);
            ps.setInt(2, Constante.ESTADO_CARTERA_PENDIENTE_1);
            ps.setInt(3, pUser.getIdUsuario());
            ps.setString(4, CNUMCTA.trim());
            ps.setString(5, CNUMCHE.trim());
            ps.setString(6, CFECCHE.trim());
            //--
            ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
	}
	
	
	public void actualizarEstadoCartera(String CNUMCTA,String CNUMCHE,String CFECCHE,Integer estado,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.TCP0002CHEQ SET CH_ESTADO_CARTERA = ?,aud_fecha_registro=getdate(),aud_id_usuario_registro=? ");
            query.append("WHERE LTRIM(RTRIM(CH_CNUMCTA))=? AND LTRIM(RTRIM(CH_CNUMCHE))=? AND LTRIM(RTRIM(CH_CFECCHE))=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, estado);
            ps.setInt(2, pUser.getIdUsuario());
            ps.setString(3, CNUMCTA.trim());
            ps.setString(4, CNUMCHE.trim());
            ps.setString(5, CFECCHE.trim());
            //--
            ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
	}
	
	
	
}