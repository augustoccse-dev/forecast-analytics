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
import com.delfines.vo.Pago;
import com.delfines.vo.Proveedor;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;

public class RegistroPagoBo {
	
	public List<Value> listarProveedor(){
		List<Value> lista = new ArrayList<Value>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT id_proveedor id,denominacion  FROM dbo.proveedor WHERE estado=1 ORDER BY denominacion ASC ");
            
            ps = conn.prepareStatement(query.toString());
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Value obj=new Value();
            	obj.setId(rs.getInt("id"));
            	obj.setDenominacion(rs.getString("denominacion"));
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
	
	public List<Value> listarBanco(){
		List<Value> lista = new ArrayList<Value>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT id_banco id,denominacion  FROM dbo.banco WHERE estado=1 ORDER BY denominacion ASC ");
            
            ps = conn.prepareStatement(query.toString());
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Value obj=new Value();
            	obj.setId(rs.getInt("id"));
            	obj.setDenominacion(rs.getString("denominacion"));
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
	
	public List<Pago> listPagos(String fechaRegistro,Usuario pUser){
		List<Pago> lista = new ArrayList<Pago>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT p.id_pago ");
            query.append(",p.id_proveedor ");
            query.append(",v.denominacion proveedor ");
            query.append(",p.id_banco ");
            query.append(",b.denominacion banco ");
            query.append(",p.id_usuario ");
            query.append(",r.apellidos_nombres registra ");
            query.append(",dbo.getDateDDMMYYYY(p.fecha_pago) fecha_pago ");
            query.append(",p.seq_pago ");
            query.append(",p.nro_cheque ");
            query.append(",p.detalle ");
            query.append(",p.importe ");
            query.append(",p.acumulado ");
            query.append(",p.id_aprueba1 ");
            query.append(",a1.apellidos_nombres aprueba1 ");
            query.append(",p.id_aprueba2 ");
            query.append(",a2.apellidos_nombres aprueba2 ");
            query.append(",p.estado ");
            query.append(",p.id_estado_aprobado ");
            query.append(",dbo.getEstadoAprobado(p.id_estado_aprobado) estado_aprobado ");
            query.append("FROM dbo.pago p ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) ");
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco) ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) ");
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1) ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2) ");
            query.append("WHERE p.estado=1 ");
            
            if(fechaRegistro!=null&&fechaRegistro.trim().length()>0){
        	    	query.append("and convert(varchar(10),p.fecha_pago,112) = convert(varchar(10),?,112)  ");
        	}
			query.append("ORDER BY p.id_pago DESC ");
			
			Integer index=1;
			
            ps = conn.prepareStatement(query.toString());
            
            if(fechaRegistro!=null&&fechaRegistro.trim().length()>0){
        	    ps.setDate(index++, Util.stringToDate(fechaRegistro));
        	}
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Pago obj=new Pago();
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdAprueba1(rs.getInt("id_aprueba1"));
            	obj.setAprueba1(rs.getString("aprueba1"));
            	obj.setIdAprueba2(rs.getInt("id_aprueba2"));
            	obj.setAprueba2(rs.getString("aprueba2"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            	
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
	
	
	public List<Pago> listPagos(Integer idProveedor,Integer idBanco,Integer idEstado,String fechaPagoIni,String fechaPagoFin,Usuario pUser){
		List<Pago> lista = new ArrayList<Pago>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT p.id_pago ");
            query.append(",p.id_proveedor ");
            query.append(",v.denominacion proveedor ");
            query.append(",p.id_banco ");
            query.append(",b.denominacion banco ");
            query.append(",p.id_usuario ");
            query.append(",r.apellidos_nombres registra ");
            query.append(",dbo.getDateDDMMYYYY(p.fecha_pago) fecha_pago ");
            query.append(",p.seq_pago ");
            query.append(",p.nro_cheque ");
            query.append(",p.detalle ");
            query.append(",p.importe ");
            query.append(",p.acumulado ");
            query.append(",p.id_aprueba1 ");
            query.append(",a1.apellidos_nombres aprueba1 ");
            query.append(",p.id_aprueba2 ");
            query.append(",a2.apellidos_nombres aprueba2 ");
            query.append(",p.estado ");
            query.append(",p.id_estado_aprobado ");
            query.append(",dbo.getEstadoAprobado(p.id_estado_aprobado) estado_aprobado ");
            query.append("FROM dbo.pago p ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) ");
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco) ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) ");
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1) ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2) ");
            query.append("WHERE p.estado=1 ");
            
            if(idProveedor!=null && idProveedor>0){
     	    	query.append("and p.id_proveedor =? ");
     	    }
            if(idBanco!=null && idBanco>0){
            	query.append("and p.id_banco =? ");
            }
            if(idEstado!=null && idEstado<9){
            	query.append("and p.id_estado_aprobado=? ");
            }
            if(fechaPagoIni!=null&&fechaPagoIni.trim().length()>0&&
            		fechaPagoFin!=null&&fechaPagoFin.trim().length()>0){
        	    	query.append("and p.fecha_pago between ? and ? ");
        	}
			query.append("ORDER BY p.id_pago DESC ");
			
			Integer index=1;
			
            ps = conn.prepareStatement(query.toString());
            
            if(idProveedor!=null && idProveedor>0){
     	    	ps.setInt(index++, idProveedor);
     	    }
            
            if(idBanco!=null && idBanco>0){
            	ps.setInt(index++, idBanco);
     	    }
            
            if(idEstado!=null && idEstado<9){
            	ps.setInt(index++, idEstado);
     	    }
            
            if(fechaPagoIni!=null&&fechaPagoIni.trim().length()>0&&
            		fechaPagoFin!=null&&fechaPagoFin.trim().length()>0){
        	    	ps.setDate(index++, Util.stringToDate(fechaPagoIni));
        	    	ps.setDate(index++, Util.stringToDate(fechaPagoFin));
        	}
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Pago obj=new Pago();
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdAprueba1(rs.getInt("id_aprueba1"));
            	obj.setAprueba1(rs.getString("aprueba1"));
            	obj.setIdAprueba2(rs.getInt("id_aprueba2"));
            	obj.setAprueba2(rs.getString("aprueba2"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            	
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
	
	
	public List<Pago> listPagos(Integer idPago){
		List<Pago> lista = new ArrayList<Pago>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT p.id_pago ");
            query.append(",p.id_proveedor ");
            query.append(",v.denominacion proveedor ");
            query.append(",p.id_banco ");
            query.append(",b.denominacion banco ");
            query.append(",p.id_usuario ");
            query.append(",r.apellidos_nombres registra ");
            query.append(",dbo.getDateDDMMYYYY(p.fecha_pago) fecha_pago ");
            query.append(",p.seq_pago ");
            query.append(",p.nro_cheque ");
            query.append(",p.detalle ");
            query.append(",p.importe ");
            query.append(",p.acumulado ");
            query.append(",p.id_aprueba1 ");
            query.append(",a1.apellidos_nombres aprueba1 ");
            query.append(",p.id_aprueba2 ");
            query.append(",a2.apellidos_nombres aprueba2 ");
            query.append(",p.estado ");
            query.append(",p.id_estado_aprobado ");
            query.append(",dbo.getEstadoAprobado(p.id_estado_aprobado) estado_aprobado ");
            query.append("FROM dbo.pago p ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) ");
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco) ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) ");
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1) ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2) ");
            query.append("WHERE p.estado=1 and p.id_pago=? ");
			
			Integer index=1;
			
            ps = conn.prepareStatement(query.toString());
            
   	    	ps.setInt(index++, idPago);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Pago obj=new Pago();
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdAprueba1(rs.getInt("id_aprueba1"));
            	obj.setAprueba1(rs.getString("aprueba1"));
            	obj.setIdAprueba2(rs.getInt("id_aprueba2"));
            	obj.setAprueba2(rs.getString("aprueba2"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            	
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
	
	
	public Integer guardarPago(Integer idProveedor,String fechaRegistro,String nroCheque,Integer idBanco,String detalle,Double importe,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer pk=Constante.ID_INICIAL;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("INSERT INTO dbo.pago(id_proveedor,id_banco,id_usuario,fecha_pago,nro_cheque,detalle,importe,estado,audit_usuarioid,audit_fechahora,audit_estado,id_estado_aprobado) ");
            query.append("VALUES(?,?,?,?,?,?,?,1,?,getdate(),'1',?); ");
            String ids[] = new String[] { "id_pago" };
            
            ps = conn.prepareStatement(query.toString(),ids);
            ps.setInt(1, idProveedor);
            ps.setInt(2, idBanco);
            ps.setInt(3, pUser.getIdUsuario());
            ps.setDate(4, Util.stringToDate(fechaRegistro));
            ps.setString(5, nroCheque);
            ps.setString(6, detalle);
            ps.setDouble(7, importe);
            ps.setInt(8, pUser.getIdUsuario());
            ps.setInt(9, Constante.ESTADO_PAGO_PENDIENTE_0);
            //--
            if(ps.executeUpdate()>0){
            	rs = ps.getGeneratedKeys();
                if ( rs.next() ) {
                    pk = rs.getInt(1);
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
		return pk;
	}
	
	
	public Integer actualizarPago(Integer idProveedor,String fechaRegistro,String nroCheque,Integer idBanco,String detalle,Double importe,Integer idPago,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer pk=Constante.ID_INICIAL;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.pago ");
            query.append("SET id_proveedor = ? ");
            query.append(",id_banco = ? ");
            query.append(",id_usuario = ? ");
            query.append(",fecha_pago = ? ");
            query.append(",nro_cheque = ? ");
            query.append(",detalle = ? ");
            query.append(",importe = ? ");
            query.append(",audit_usuarioid = ? ");
            query.append(",audit_fechahora = getdate() ");
            query.append("WHERE estado=1 and id_pago=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1,idProveedor );
            ps.setInt(2, idBanco);
            ps.setInt(3, pUser.getIdUsuario());
            ps.setDate(4, Util.stringToDate(fechaRegistro));
            ps.setString(5, nroCheque);
            ps.setString(6, detalle);
            ps.setDouble(7, importe);
            ps.setInt(8, pUser.getIdUsuario());
            ps.setInt(9, idPago);
            //--
            if(ps.executeUpdate()>0){
            	pk=idPago;
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
		return pk;
	}
	
	
	public Integer eliminarPago(Integer idPago,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer pk=Constante.ID_INICIAL;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.pago ");
            query.append("SET estado = ? ");
            query.append(",audit_usuarioid = ? ");
            query.append(",audit_fechahora = getdate() ");
            query.append("WHERE estado=1 and id_pago=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, Constante.ESTADO_ELIMINADO);
            ps.setInt(2, pUser.getIdUsuario());
            ps.setInt(3, idPago);
            //--
            if(ps.executeUpdate()>0){
            	pk=idPago;
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
		return pk;
	}
	
	public Pago getPago(Integer idPago){
		Pago obj = new Pago(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT p.id_pago ");
            query.append(",p.id_proveedor ");
            query.append(",v.denominacion proveedor ");
            query.append(",p.id_banco ");
            query.append(",b.denominacion banco ");
            query.append(",p.id_usuario ");
            query.append(",r.apellidos_nombres registra ");
            query.append(",dbo.getDateDDMMYYYY(p.fecha_pago) fecha_pago ");
            query.append(",p.seq_pago ");
            query.append(",p.nro_cheque ");
            query.append(",p.detalle ");
            query.append(",p.importe ");
            query.append(",p.acumulado ");
            query.append(",p.id_aprueba1 ");
            query.append(",a1.apellidos_nombres aprueba1 ");
            query.append(",p.id_aprueba2 ");
            query.append(",a2.apellidos_nombres aprueba2 ");
            query.append(",p.estado ");
            query.append(",p.id_estado_aprobado ");
            query.append(",dbo.getEstadoAprobado(p.id_estado_aprobado) estado_aprobado ");
            query.append("FROM dbo.pago p ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) ");
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco) ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) ");
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1) ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2) ");
            query.append("WHERE p.estado=1 and p.id_pago=? ");
			
			Integer index=1;
			
            ps = conn.prepareStatement(query.toString());
            
   	    	ps.setInt(index++, idPago);
            
            rs = ps.executeQuery();
            
            if(rs.next()){
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdAprueba1(rs.getInt("id_aprueba1"));
            	obj.setAprueba1(rs.getString("aprueba1"));
            	obj.setIdAprueba2(rs.getInt("id_aprueba2"));
            	obj.setAprueba2(rs.getString("aprueba2"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return obj;
	}
	
	/**
	 * Aprobaciones
	 * @param idPago
	 * @return
	 */
	
	public List<Pago> listAprobacionPendiente(Integer idEstadoAprobado){
		List<Pago> lista = new ArrayList<Pago>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT max(p.id_pago)  id_pago ");
            query.append(",p.id_proveedor  ");
            query.append(",max(v.denominacion) proveedor "); 
            query.append(",p.id_banco  ");
            query.append(",max(b.denominacion) banco "); 
            query.append(",max(p.id_usuario)  id_usuario ");
            query.append(",max(r.apellidos_nombres) registra "); 
            query.append(",max(dbo.getDateDDMMYYYY(p.fecha_pago)) fecha_pago "); 
            query.append(",max(p.seq_pago)  seq_pago ");
            query.append(",max(p.nro_cheque) nro_cheque ");
            query.append(",max(p.detalle)  detalle ");
            query.append(",sum(p.importe) importe  ");
            query.append(",max(p.acumulado) acumulado ");
            query.append(",max(p.id_estado_aprobado) id_estado_aprobado ");
            query.append(",max(dbo.getEstadoAprobado(p.id_estado_aprobado)) estado_aprobado "); 
            query.append("FROM dbo.pago p  ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) "); 
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco)  ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) "); 
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1)  ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2)  ");
            query.append("WHERE p.estado=1 and p.id_estado_aprobado=? ");
            query.append("GROUP BY p.id_proveedor,p.id_banco ");
            query.append("ORDER BY proveedor,banco ");
			
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, idEstadoAprobado);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Pago obj=new Pago();
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            	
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
	
	
	
	public List<Pago> listFichaProveedor(Integer idProveedor,Integer idBanco,Integer idPerfil){
		List<Pago> lista = new ArrayList<Pago>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT p.id_pago ");
            query.append(",p.id_proveedor ");
            query.append(",v.denominacion proveedor ");
            query.append(",p.id_banco ");
            query.append(",b.denominacion banco ");
            query.append(",p.id_usuario ");
            query.append(",r.apellidos_nombres registra ");
            query.append(",dbo.getDateDDMMYYYY(p.fecha_pago) fecha_pago ");
            query.append(",p.seq_pago ");
            query.append(",p.nro_cheque ");
            query.append(",p.detalle ");
            query.append(",p.importe ");
            query.append(",p.acumulado ");
            query.append(",p.id_aprueba1 ");
            query.append(",a1.apellidos_nombres aprueba1 ");
            query.append(",p.id_aprueba2 ");
            query.append(",a2.apellidos_nombres aprueba2 ");
            query.append(",p.estado ");
            query.append(",p.id_estado_aprobado ");
            query.append(",dbo.getEstadoAprobado(p.id_estado_aprobado) estado_aprobado ");
            query.append("FROM dbo.pago p ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) ");
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco) ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) ");
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1) ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2) ");
            query.append("WHERE p.estado=1 and p.id_proveedor=? and p.id_banco=? ");
            if(idPerfil==Constante.PERFIL_VALIDA){
            	query.append("AND p.id_estado_aprobado IN (0,1,2) ");
            }
            if(idPerfil==Constante.PERFIL_APRUEBA){
            	query.append("AND p.id_estado_aprobado IN (1,2) ");
            }
            query.append("ORDER BY p.id_pago DESC ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, idProveedor);
            ps.setInt(2, idBanco);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Pago obj=new Pago();
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdAprueba1(rs.getInt("id_aprueba1"));
            	obj.setAprueba1(rs.getString("aprueba1"));
            	obj.setIdAprueba2(rs.getInt("id_aprueba2"));
            	obj.setAprueba2(rs.getString("aprueba2"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            	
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
	
	public Integer guardarAprobacionMasivo(String apruebaIdPagos,Integer idEstadoAprobado,String observacion,Usuario pUser){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer pk=Constante.ID_INICIAL;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("INSERT INTO dbo.pago_aprobacion(id_usuario,fecha_aprobacion,id_pago,id_estado_aprobado,detalle,estado,audit_usuarioid,audit_fechahora,audit_estado) ");
            query.append("VALUES(?,getdate(),?,?,?,1,?,getdate(),'1') ");
            
            List<Integer> l=getList(apruebaIdPagos);
            
            for (Iterator<Integer> it = l.iterator(); it.hasNext(); ) {
    		    if (it.hasNext()) {
    		    	String ids[] = new String[] { "id_pago_aprobacion" };
    		    	
    		    	ps = conn.prepareStatement(query.toString(),ids);
    	            ps.setInt(1, pUser.getIdUsuario());
    	            ps.setInt(2, it.next());
    	            ps.setInt(3, idEstadoAprobado);
    	            ps.setString(4, observacion==null?"":observacion);
    	            ps.setInt(5, pUser.getIdUsuario());
    	            
    	            if(ps.executeUpdate()>0){
    	            	rs = ps.getGeneratedKeys();
    	                if ( rs.next() ) {
    	                    pk = rs.getInt(1);
    	                    actualizaEstadoPago(pk);
    	                }
    	            }
    		    }
    		}
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
		return pk;
	}
	
	public Integer actualizaEstadoPago(Integer idPagoAprobacion){
		CallableStatement cs = null;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("{ call dbo.actualiza_pago_aprobado(?) }");
            
            cs = conn.prepareCall(query.toString());
            cs.setInt(1, idPagoAprobacion);
            
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (cs != null) {try {cs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return 1;
	}
	
	
	public Integer actualizaPago(Integer idPago){
		CallableStatement cs = null;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("{ call dbo.actualiza_pago(?) }");
            
            cs = conn.prepareCall(query.toString());
            cs.setInt(1, idPago);
            
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (cs != null) {try {cs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return 1;
	}
	
	public List<Integer> getList(String idLeads){
		List<Integer> iList=new LinkedList<>();
		if(idLeads!=null&&idLeads.length()>0){
			idLeads=idLeads.substring(1, idLeads.length());
			String[] myData = idLeads.split(",");
			for (String s: myData) {
			    iList.add(Integer.valueOf(s));
			}	
		}
		return iList;
	}
	
	
	/**
	 * Mantenimiento de empresas
	 */
	public List<Proveedor> listaProveedor(){
		List<Proveedor> lista = new ArrayList<Proveedor>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT id_proveedor,denominacion,ruc,saldo_inicial FROM dbo.proveedor WHERE estado=?");
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, Constante.ESTADO_ACTIVO);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Proveedor obj=new Proveedor();
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setDenominacion(rs.getString("denominacion"));
            	obj.setRuc(rs.getString("ruc"));
            	obj.setSaldoInicial(rs.getDouble("saldo_inicial"));
            	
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
	
	
	public Integer registraProveedor(String denominacion,String ruc,Double saldoInicial,Usuario pUsuario){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer pk=0;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("INSERT INTO dbo.proveedor(denominacion,ruc,estado,audit_usuarioid,audit_fechahora,audit_terminal,audit_estado,saldo_inicial) ");
            query.append("VALUES(?,?,?,?,getdate(),null,1,?) ");
            
            String ids[] = new String[] { "id_proveedor" };
            
            ps = conn.prepareStatement(query.toString(),ids);
            ps.setString(1, denominacion);
            ps.setString(2, ruc);
            ps.setInt(3, Constante.ESTADO_ACTIVO);
            ps.setInt(4, pUsuario.getIdUsuario());
            ps.setDouble(5, saldoInicial);
            //--
            if(ps.executeUpdate()>0){
            	rs = ps.getGeneratedKeys();
                if ( rs.next() ) {
                    pk = rs.getInt(1);
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return pk;
	}
	
	
	public Integer actualizaProveedor(Integer idProveedor,String denominacion,String ruc,Double saldoInicial,Usuario pUsuario){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer res=0;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.proveedor ");
            query.append("SET denominacion = ? ");
            query.append(",ruc = ? ");
            query.append(",estado = ? ");
            query.append(",audit_usuarioid = ? ");
            query.append(",audit_fechahora = getdate() ");
            query.append(",audit_terminal = null ");
            query.append(",audit_estado = '1' ");
            query.append(",saldo_inicial = ? ");
            query.append("WHERE id_proveedor=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setString(1, denominacion);
            ps.setString(2, ruc);
            ps.setInt(3, Constante.ESTADO_ACTIVO);
            ps.setInt(4, pUsuario.getIdUsuario());
            ps.setDouble(5, saldoInicial);
            ps.setInt(6, idProveedor);
            //--
            res=ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return res;
	}
	
	public Integer eliminarProveedor(Integer idProveedor,Usuario pUsuario){
		PreparedStatement ps=null;
		ResultSet rs=null;
		Integer res=0;
        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("UPDATE dbo.proveedor ");
            query.append("SET estado = ? ");
            query.append(",audit_usuarioid = ? ");
            query.append(",audit_fechahora = getdate() ");
            query.append("WHERE id_proveedor=? ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, Constante.ESTADO_ELIMINADO);
            ps.setInt(2, pUsuario.getIdUsuario());
            ps.setInt(3, idProveedor);
            //--
            res=ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        return res;
	}
	
	
	public List<Pago> listPagos(Integer idProveedor,Usuario pUser){
		List<Pago> lista = new ArrayList<Pago>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;

        try {
        	Connection conn = ConnectionFactory.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT p.id_pago ");
            query.append(",p.id_proveedor ");
            query.append(",v.denominacion proveedor ");
            query.append(",p.id_banco ");
            query.append(",b.denominacion banco ");
            query.append(",p.id_usuario ");
            query.append(",r.apellidos_nombres registra ");
            query.append(",dbo.getDateDDMMYYYY(p.fecha_pago) fecha_pago ");
            query.append(",p.seq_pago ");
            query.append(",p.nro_cheque ");
            query.append(",p.detalle ");
            query.append(",p.importe ");
            query.append(",p.acumulado ");
            query.append(",p.id_aprueba1 ");
            query.append(",a1.apellidos_nombres aprueba1 ");
            query.append(",p.id_aprueba2 ");
            query.append(",a2.apellidos_nombres aprueba2 ");
            query.append(",p.estado ");
            query.append(",p.id_estado_aprobado ");
            query.append(",dbo.getEstadoAprobado(p.id_estado_aprobado) estado_aprobado ");
            query.append("FROM dbo.pago p ");
            query.append("INNER JOIN dbo.proveedor v ON (p.id_proveedor=v.id_proveedor) ");
            query.append("INNER JOIN dbo.banco b ON (b.id_banco=p.id_banco) ");
            query.append("INNER JOIN dbo.usuario r ON (r.id_usuario=p.id_usuario) ");
            query.append("LEFT JOIN dbo.usuario a1 ON (a1.id_usuario=p.id_aprueba1) ");
            query.append("LEFT JOIN dbo.usuario a2 ON (a2.id_usuario=p.id_aprueba2) ");
            query.append("WHERE p.estado=1 ");
            
            query.append("and p.id_proveedor=? ");
        	
			query.append("ORDER BY p.id_pago DESC ");
			
			Integer index=1;
			
            ps = conn.prepareStatement(query.toString());
            
            ps.setInt(index++, idProveedor);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Pago obj=new Pago();
            	obj.setIdPago(rs.getInt("id_pago"));
            	obj.setIdProveedor(rs.getInt("id_proveedor"));
            	obj.setProveedor(rs.getString("proveedor"));
            	obj.setIdBanco(rs.getInt("id_banco"));
            	obj.setBanco(rs.getString("banco"));
            	obj.setIdUsuario(rs.getInt("id_usuario"));
            	obj.setUsuario(rs.getString("registra"));
            	obj.setFechaPago(rs.getString("fecha_pago"));
            	obj.setSeqPago(rs.getInt("seq_pago"));
            	obj.setNroCheque(rs.getString("nro_cheque"));
            	obj.setDetalle(rs.getString("detalle"));
            	obj.setImporte(rs.getDouble("importe"));
            	obj.setAcumulado(rs.getDouble("acumulado"));
            	obj.setIdAprueba1(rs.getInt("id_aprueba1"));
            	obj.setAprueba1(rs.getString("aprueba1"));
            	obj.setIdAprueba2(rs.getInt("id_aprueba2"));
            	obj.setAprueba2(rs.getString("aprueba2"));
            	obj.setIdEstadoAprobado(rs.getInt("id_estado_aprobado"));
            	obj.setEstadoAprobado(rs.getString("estado_aprobado"));
            	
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
	
	
}


 


