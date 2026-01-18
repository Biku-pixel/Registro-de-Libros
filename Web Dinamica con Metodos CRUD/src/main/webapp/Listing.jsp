<%@page import="LibroModel.Libro"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="assets/css/bootstrap.min.css">
</head>
<body class="bg-light">
	<nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm mb-4">
		<div class="container">
			<a class="navbar-brand fw-bold" href="#"> Sistema CRUD </a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNav">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse justify-content-end" id="navbarNav">
				<ul class="navbar-nav gap-3">
					<li class="nav-item"><a class="nav-link" href="serverLibro">Tabla</a></li>
					<li class="nav-item"><a class="nav-link" href="login.jsp">Login</a></li>
				</ul>
			</div>
		</div>
	</nav>
	
	<% 
		HttpSession sesion = request.getSession(false);
		boolean logeado = (sesion != null && sesion.getAttribute("usuario") != null);
		String user=(String) sesion.getAttribute("usuario");
	%>
	<% if(logeado){ %>
	<div class="container-xl ">
		<div class="d-flex justify-content-between align-items-center mb-4 bg-light p-3 mb-4 rounded shadow-sm">
			<h1 class="m-0">Bienvenido <%=user%></h1>
		</div>
		<a href="add.jsp" class="btn btn-success btn-sm mb-4">Agregar Nuevo Libro</a>
		<a href="serverLibro?accion=cerrar" class="btn btn-danger btn-sm mb-4">Cerrar Sesion</a>
		<table class="table">
			<thead>
				<tr>
					<td>Nombre</td>
					<td>Autor</td>
					<td>Descripcion</td>
					<td>Editorial</td>
					<td>Opciones</td>
				</tr>
			</thead>
			<%
			List<Libro> lib = (List<Libro>) request.getAttribute("lista");
			%>
			<tbody>
				<%
				for (Libro l : lib) {
				%>
				<tr>
					<td><%=l.getNombre()%></td>
					<td><%=l.getAutor()%></td>
					<td><%=l.getDescripcion()%></td>
					<td><%=l.getEditorial()%></td>
					<td>
						<a
							href="serverLibro?accion=editar&id=<%=l.getId()%>"
							class="btn btn-primary btn-sm">Editar
						</a> 
						<a
							href="serverLibro?accion=eliminar&id=<%=l.getId()%>"
							onclick="return confirm('¿Seguro de eliminar?')"
							class="btn btn-danger btn-sm">Eliminar
						</a>
					</td>
				</tr>
				<%
				}
				%>
				
				
			</tbody>
		</table>
	</div>
	<% } else {%>
	<h1> Se necesita iniciar sesion para poder visualizar la tabla</h1>
	<% } %>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>