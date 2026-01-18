package LibroModel;

public class Libro {
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	private String nombre;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getEditorial() {
		return editorial;
	}
	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}
	public Libro(int id,String nombre, String autor, String descripcion, String editorial) {
		super();
		this.id=id;
		this.nombre = nombre;
		this.autor = autor;
		this.descripcion = descripcion;
		this.editorial = editorial;
	}
	private String autor;
	private String descripcion;
	private String editorial;
}
