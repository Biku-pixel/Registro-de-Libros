package LibroControlador;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import LibroModel.Libro;
import metodoimp.impLibro;

@WebServlet("/serverLibro")
public class serverLibro extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public serverLibro() {
        super();
    }

    private impLibro dao = new impLibro();

    // =====================
    // GET: LISTAR / EDITAR
    // =====================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            listar(request, response);
        } 
        else if ("editar".equals(accion)) {
            editar(request, response);
        }else if(accion.equals("eliminar")) {
        	eliminar(request, response);
        }else if(accion.equals("cerrar")) {
        	logout(request,response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion.equals("login")) {
        	inicio(request, response);
        }else if ("agregar".equals(accion)) {
            agregar(request, response);
        } 
        else if ("actualizar".equals(accion)) {
            actualizar(request, response);
        }
    }
    
    private void inicio(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String usuario=request.getParameter("usuario");
    	String password=request.getParameter("password");
    	
    	if(usuario.equals("admin") && password.equals("1234")) {
    		HttpSession sesion=request.getSession();
    		sesion.setAttribute("usuario", usuario);
    		response.sendRedirect("serverLibro");
    	}else {
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    	
    }
    
    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	HttpSession sesion=request.getSession(false);
    	if(sesion!=null) {
    		sesion.invalidate();
    	}
    	response.sendRedirect("login.jsp");
    }
    
    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("lista", dao.lista());
        request.getRequestDispatcher("Listing.jsp").forward(request, response);
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Libro libro = dao.view(id);

        request.setAttribute("libro", libro);
        request.getRequestDispatcher("Editar.jsp").forward(request, response);
    }

    private void agregar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String nom = request.getParameter("nombre");
        String aut = request.getParameter("autor");
        String des = request.getParameter("descripcion");
        String edi = request.getParameter("editorial");

        dao.create(new Libro(0, nom, aut, des, edi));

        response.sendRedirect("serverLibro");
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
    	
        int id = Integer.parseInt(request.getParameter("id"));

        Libro libro = new Libro(
            id,
            request.getParameter("nombre"),
            request.getParameter("autor"),
            request.getParameter("descripcion"),
            request.getParameter("editorial")
        );

        dao.update(libro);

        response.sendRedirect("serverLibro");
    }
    
    protected void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        dao.delete(id);
        response.sendRedirect("serverLibro");
    }

}
