package co.sa.cls;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sa.inte.DbConsts;
import com.sa.mods.Product;
import com.sa.mods.RegAddView;
import com.sa.mods.Register;

/**
 * DbClass provides database operations for retrieving products.
 * It establishes a static connection to the database and offers methods
 * to fetch product lists in different orders.
 */
public class DbClass implements DbConsts {
	/** Static database connection. */
	static Connection conn=null;
	/** Static initializer to establish database connection. */
	static {
		try {
			conn=DriverManager.getConnection(connStr, uname, pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Retrieves all products from the database in forward order.
	 * @return List of Product objects
	 */
	public List<Product> retProds(){
		List<Product> lip=new ArrayList<Product>();
		try {
			Statement st=conn.createStatement();
			ResultSet rs= st.executeQuery(querya);
			while(rs.next()) {
				Product p=new Product(rs.getInt(1), rs.getString(2), rs.getFloat(3));
				lip.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lip;
	}

	/**
	 * Retrieves all products from the database in reverse order.
	 * @return List of Product objects in reverse order
	 */
	public List<Product> retProdsa(){
		List<Product> lip=new ArrayList<Product>();
		List<Product> lipaaa=retProds();
		try {
			Statement st=conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs= st.executeQuery(querya);
			System.out.println("*"+rs.last());
			while(rs.previous()) {
				Product p=new Product(rs.getInt(1), rs.getString(2), rs.getFloat(3));
				lip.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lip;
	}
	
	public List<Register> retRegs(){
		List<Register> lir=new ArrayList<Register>();
		try {
			CallableStatement cs=conn.prepareCall(queryb);
			ResultSet rs=cs.executeQuery();
			Register r=null;
			while(rs.next()) {
				r=new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4));
				lir.add(r);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lir;
	}
	
	public List<RegAddView> retAddView(){
		List<RegAddView> lra=new ArrayList<RegAddView>();
		try {
			PreparedStatement ps=conn.prepareStatement(queryc);
			ResultSet rs=ps.executeQuery();
			RegAddView r=null;
			while(rs.next()) {
				r=new RegAddView( rs.getString(1), rs.getString(2), rs.getString(3));
				lra.add(r);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lra;
	}
}
