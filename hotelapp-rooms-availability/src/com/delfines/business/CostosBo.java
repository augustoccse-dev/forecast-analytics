package com.delfines.business;

public class CostosBo {
	
	/*
	public void insertarOutlHjtrb(String query){
		PreparedStatement ps=null;
        try {
        	Connection conn = ConnectionFactoryOperaBat.getInstance().getConnection();
            ps = conn.prepareStatement(query);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
        }
	}
	
	public void deleteOutlHjtrb(Integer lastRow){
		PreparedStatement ps=null;
        try {
        	Connection conn = ConnectionFactoryCostos.getInstance().getConnection();
        	StringBuilder query = new StringBuilder();
	        query.append("delete from dbo.outl_hjtrb where lastrow=? ");
            ps = conn.prepareStatement(query.toString());
            ps.setInt(1, lastRow);
            Integer ins=ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
        	if (ps != null) {try {ps.close();} catch (SQLException e) {e.printStackTrace();}}
        }
	}
	
	*/
	
	
	
	
}

