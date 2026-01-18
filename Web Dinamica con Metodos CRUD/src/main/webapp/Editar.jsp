<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="assets/css/bootstrap.min.css">
<title>Insert title here</title>
</head>
<body>
	<div class="container row">
		<h1>Formulario</h1>
		<form action="serverLibro" method="post">
			<input type="hidden" name="id" value="${libro.id}">
			<div class="col-md-8 mb-3">
				<label class="form-label">Nombre</label>
				<input type="text" name="nombre" value="${libro.nombre}" class="form-control">
			</div>
			<div class="row mb-3">
				<div class="col-md-4">
					<label class="form-label">Autor</label>
					<input type="text" name="autor" value="${libro.autor}" class="form-control">
				</div>
				<div class="col-md-4">
					<label class="form-label">Editorial</label>
					<input type="text" name="editorial" value="${libro.editorial}" class="form-control">
				</div>
			</div>
			<div class="col-md-8 mb-3">
				<label class="form-label">Descripcion</label>
				<input type="text" name="descripcion" value="${libro.descripcion}" class="form-control">
			</div>
			<button type="submit" name="accion" value="actualizar" class="btn btn-success">Guardar cambios</button>
			<a href="serverLibro" class="btn btn-danger">Cerrar</a>
		</form>
	</div>
</body>
</html>