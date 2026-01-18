package metodosLibro;

import java.util.List;

import LibroModel.Libro;

public interface interfaceMetodos {
	public List<Libro> lista();
	public int create(Libro libro);
	public Libro view(int id);
	public Libro update(Libro libro);
	public boolean delete(int id);
}
