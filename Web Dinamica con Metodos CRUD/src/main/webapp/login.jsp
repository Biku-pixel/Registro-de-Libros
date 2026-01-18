<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="assets/css/bootstrap.min.css">
<title>Insert title here</title>
</head>
<body class="container-xl bg-light">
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

	<div>
		<form action="serverLibro" method="post" class="w-25 mx-auto mt-5">
			<h3>Iniciar Sesión</h3>

			<div class="mb-3">
				<label class="form-label">Usuario</label> <input type="text"
					name="usuario" class="form-control">
			</div>

			<div class="mb-3">
				<label class="form-label">Password</label> <input type="password"
					name="password" class="form-control">
			</div>

			<button class="btn btn-primary w-100" name="accion" value="login">Ingresar</button>
		</form>
	</div>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
	
</body>
</html>