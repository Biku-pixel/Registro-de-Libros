package metodoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import LibroModel.Libro;
import Script.DBConnection;
import metodosLibro.interfaceMetodos;

public class impLibro implements interfaceMetodos {
	
	@Override
	public List<Libro> lista() {
		List<Libro> lis = new ArrayList<>();
	    String SQL = "SELECT id, nombre, autor, descripcion, editorial FROM libros";
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(SQL);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            lis.add(new Libro(
	                rs.getInt("id"),
	                rs.getString("nombre"),
	                rs.getString("autor"),
	                rs.getString("descripcion"),
	                rs.getString("editorial")
	            ));
	        }
	    } catch (Exception e) {
	        System.out.println("Error - Lista: " + e.getMessage());
	    }
	    return lis;
	}

	@Override
	public int create(Libro libro) {
		int r = 0;
	    String SQL = "INSERT INTO libros (nombre, autor, descripcion, editorial) VALUES (?,?,?,?)";
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(SQL);
	        ps.setString(1, libro.getNombre());
	        ps.setString(2, libro.getAutor());
	        ps.setString(3, libro.getDescripcion());
	        ps.setString(4, libro.getEditorial());

	        r = ps.executeUpdate();
	    } catch (Exception e) {
	        System.out.println("Error al crear libro: " + e.getMessage());
	    }
	    return r;
	}

	@Override
	public Libro view(int id) {
		Libro l = null;
	    String SQL = "SELECT * FROM libros WHERE id=?";
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(SQL);
	        ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                l = new Libro(
	                    rs.getInt("id"),
	                    rs.getString("nombre"),
	                    rs.getString("autor"),
	                    rs.getString("descripcion"),
	                    rs.getString("editorial")
	                );
	            }
	        }
	    } catch (Exception e) {
	        System.out.println("Error al mostrar datos: " + e.getMessage());
	    }
	    return l;
	}

	@Override
	public Libro update(Libro libro) {
		String SQL="UPDATE libros SET nombre=?, autor=?, descripcion=?, editorial=? WHERE id=?";
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(SQL);
			ps.setString(1, libro.getNombre());
			ps.setString(2, libro.getAutor());
			ps.setString(3, libro.getDescripcion());
			ps.setString(4, libro.getEditorial());
			ps.setInt(5, libro.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error update: " + e);
		}
		return libro;
	}

	@Override
	public boolean delete(int id) {
		boolean eliminado = false;
	    String SQL = "DELETE FROM libros WHERE id=?";
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(SQL);
	        ps.setInt(1, id);
	        eliminado = ps.executeUpdate() > 0;
	    } catch (Exception e) {
	        System.out.println("Error al eliminar: " + e);
	    }
	    return eliminado;
	}

}
