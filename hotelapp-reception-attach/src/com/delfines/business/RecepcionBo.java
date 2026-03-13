package com.delfines.business;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.delfines.dao.ConnectionFactoryOpera;
import com.delfines.vo.Arrival;

public class RecepcionBo {
	
	public List<Arrival> listArrivals(String fecha){
		List<Arrival> lista = new ArrayList<Arrival>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactoryOpera.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append(" SELECT a.confirmation_no,a.guest_name,a.guest_first_name,TO_CHAR(a.arrival,'DD/MM/RR') arrival,TO_CHAR(a.departure,'DD/MM/RR') departure,a.guest_country,a.guest_country_desc,a.guest_name_id,o.problem_desc file_desc,o.bfile_locator, ");  
            query.append(" (CASE WHEN o.bfile_locator IS NULL THEN 'NO' ELSE 'SI' END) IS_ATTACHMENT,  ");
            query.append(" (select wm_concat(note_code||' '||notes) from name$notes where name_id=a.guest_name_id) notes "); 
            query.append(" FROM reservation_general_view_hld a  ");
            query.append(" LEFT JOIN ACC_CON_ALL_ATTACHMENTS_HLD t on (a.guest_name_id=t.link_id) "); 
            query.append(" LEFT JOIN work_orders o on (o.wo_number=t.attach_id)  ");
            query.append(" WHERE TO_CHAR(a.ARRIVAL,'DD/MM/RRRR')=? ");
            query.append(" AND (A.RESV_STATUS='RESERVED' OR A.RESV_STATUS='PROSPECT') "); 
            query.append(" ORDER BY a.sguest_name ASC ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setString(1, fecha);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Arrival att=new Arrival();
    			att.setConfirmationNo(rs.getString("confirmation_no"));
    			att.setGuestName(rs.getString("guest_name"));
    			att.setGuestFirstName(rs.getString("guest_first_name"));
    			att.setArrival(rs.getString("arrival"));
    			att.setDeparture(rs.getString("departure"));
    			att.setGuestCountry(rs.getString("guest_country_desc"));
    			att.setIsAttachment(rs.getString("IS_ATTACHMENT"));
    			att.setNotes(rs.getString("notes"));
    			lista.add(att);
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
		String fecha=null; 
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactoryOpera.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append("SELECT TO_CHAR(SYSDATE,'DD/MM/RRRR') FECHA FROM DUAL");
            ps = conn.prepareStatement(query.toString());
            
            rs = ps.executeQuery();
            
            if(rs.next()){
            	fecha=rs.getString("FECHA");
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return fecha;
	}
	
	
	public List<Arrival> listArrivalsSpecial(String fecha){
		List<Arrival> lista = new ArrayList<Arrival>(); 
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactoryOpera.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append(" SELECT a.resv_name_id,a.confirmation_no,TO_CHAR(a.arrival,'DD/MM/RR') arrival,TO_CHAR(a.departure,'DD/MM/RR') departure,a.room,a.room_category_label room_type,a.guest_name,a.guest_first_name,a.guest_country_desc,a.company_name, ");
            query.append(" TO_CHAR(a.actual_check_in_date,'DD/MM/RR') actual_check_in_date,TO_CHAR(a.actual_check_out_date,'DD/MM/RR') actual_check_out_date, ");
            query.append(" (case when a.nights=0 then 0 else ROUND(a.room_revenue/a.nights,2) end) revenue, "); 
            query.append(" a.arrival_time,a.departure_time, ");
            query.append(" (select wm_concat(note_code||' '||notes) from name$notes where name_id=a.guest_name_id) notes, ");
            query.append(" (select wm_concat(' '||g.trace_text) trace_text from guest_rsv_traces t  INNER JOIN guest_traces g ON (g.trace_id=t.trace_id ) where t.resv_name_id=a.resv_name_id) traces, ");
            query.append(" a.comments ");
            query.append(" FROM opera.reservation_general_view_hld a  ");
    		query.append(" INNER JOIN opera.reservation_special_requests s ON (a.resv_name_id=s.resv_name_id and s.special_request_id=12740) "); 
    		query.append(" WHERE TO_CHAR(a.ARRIVAL,'DD/MM/RRRR')=? ");
    		query.append(" ORDER BY a.sguest_name ASC ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setString(1, fecha);
            
            rs = ps.executeQuery();
            
            while(rs.next()){
            	Arrival att=new Arrival();
            	att.setResvNameId(rs.getInt("resv_name_id"));
    			att.setConfirmationNo(rs.getString("confirmation_no"));
    			att.setGuestName(rs.getString("guest_name"));
    			att.setGuestFirstName(rs.getString("guest_first_name"));
    			att.setArrival(rs.getString("arrival"));
    			att.setDeparture(rs.getString("departure"));
    			att.setGuestCountry(rs.getString("guest_country_desc"));
    			att.setNotes(rs.getString("notes"));
    			
    			att.setRoom(rs.getString("room"));
    			att.setRoomType(rs.getString("room_type"));
    			att.setCompany(rs.getString("company_name"));
    			att.setCheckIn(rs.getString("actual_check_in_date"));
    			att.setCheckOut(rs.getString("actual_check_out_date"));
    			att.setRevenue(rs.getDouble("revenue"));
    			att.setsRevenue(String.valueOf(rs.getDouble("revenue")));
    			att.setArrivalTime(rs.getString("arrival_time"));
    			att.setDepartureTime(rs.getString("departure_time"));
    			att.setTraces(rs.getString("traces"));
    			att.setComments(rs.getString("comments"));
    			
    			lista.add(att);	
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return lista;
	}
	
	
	public Arrival getReservation(Integer resvNameId){
		Arrival att=null;
		
		PreparedStatement ps=null;
		ResultSet rs=null;
        try {
        	Connection conn = ConnectionFactoryOpera.getInstance().getConnection();
            
            StringBuilder query = new StringBuilder();
            query.append(" SELECT a.resv_name_id,a.confirmation_no,TO_CHAR(a.arrival,'DD/MM/RR') arrival,TO_CHAR(a.departure,'DD/MM/RR') departure,a.room,a.room_category_label room_type,a.guest_name,a.guest_first_name,a.guest_country_desc,a.company_name, ");
            query.append(" TO_CHAR(a.actual_check_in_date,'DD/MM/RR') actual_check_in_date,TO_CHAR(a.actual_check_out_date,'DD/MM/RR') actual_check_out_date, ");
            query.append(" (case when a.nights=0 then 0 else ROUND(a.room_revenue/a.nights,2) end) revenue, "); 
            query.append(" a.arrival_time,a.departure_time, ");
            query.append(" (select wm_concat(note_code||' '||notes) from name$notes where name_id=a.guest_name_id) notes, ");
            query.append(" (select wm_concat(' '||g.trace_text) trace_text from guest_rsv_traces t  INNER JOIN guest_traces g ON (g.trace_id=t.trace_id ) where t.resv_name_id=a.resv_name_id) traces, ");
            query.append(" a.comments ");
            query.append(" FROM opera.reservation_general_view_hld a  ");
    		query.append(" INNER JOIN opera.reservation_special_requests s ON (a.resv_name_id=s.resv_name_id and s.special_request_id=12740) "); 
    		query.append(" WHERE a.resv_name_id=? ");
    		query.append(" ORDER BY a.sguest_name ASC ");
            
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, resvNameId);
            
            rs = ps.executeQuery();
            
            if(rs.next()){
            	att=new Arrival();
            	att.setResvNameId(rs.getInt("resv_name_id"));
    			att.setConfirmationNo(rs.getString("confirmation_no"));
    			att.setGuestName(rs.getString("guest_name"));
    			att.setGuestFirstName(rs.getString("guest_first_name"));
    			att.setArrival(rs.getString("arrival"));
    			att.setDeparture(rs.getString("departure"));
    			att.setGuestCountry(rs.getString("guest_country_desc"));
    			att.setNotes(rs.getString("notes"));
    			
    			att.setRoom(rs.getString("room"));
    			att.setRoomType(rs.getString("room_type"));
    			att.setCompany(rs.getString("company_name"));
    			att.setCheckIn(rs.getString("actual_check_in_date"));
    			att.setCheckOut(rs.getString("actual_check_out_date"));
    			att.setRevenue(rs.getDouble("revenue"));
    			att.setsRevenue(String.valueOf(rs.getDouble("revenue")));
    			att.setArrivalTime(rs.getString("arrival_time"));
    			att.setDepartureTime(rs.getString("departure_time"));
    			att.setTraces(rs.getString("traces"));
    			att.setComments(rs.getString("comments"));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
            if (rs != null) {try {rs.close();} catch (SQLException e) {e.printStackTrace();}}
        }
        
        return att;
	}
	
}

