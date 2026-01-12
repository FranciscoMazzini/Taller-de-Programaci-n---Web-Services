<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>EventosUy</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">

	<jsp:include page="/templates/headerMovil.jsp" />

	<main class="flex-grow-1">
		<div class="container my-5">
			<div class="row gx-5">
				<div class="col-md-9">
					<div class="titulo-pagina mb-4 text-center">
						<h2>Consulta Edición</h2>
					</div>
					<div class="card shadow-sm rounded-3 border-0">
						<div class="card-body">
							<form action="consultaEdicionHamb" method="get">
								<div class="col-12 mb-3">
									<label for="eventos" class="form-label">Eventos</label> <select
										class="form-select shadow-sm rounded-3 border-0" id="evento"
										name="evento" onchange="this.form.submit()" required>
										<option value="">Seleccione un evento...</option>
										<c:forEach var="ev" items="${eventos}">
											<option value="${ev}"
												${eventoSeleccionado eq ev ? 'selected' : ''}>${ev}</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-12 mb-3">
									<label for="ediciones" class="form-label">Ediciones de
										Evento</label> <select
										class="form-select shadow-sm rounded-3 border-0" id="edicion"
										name="edicion" onchange="this.form.submit()" required>
										<option value="">Seleccione una edición...</option>
										<c:forEach var="ed" items="${ediciones}">
											<option value="${ed}"
												${edicionSeleccionada eq ed ? 'selected' : ''}>${ed}</option>
										</c:forEach>
									</select>
								</div>
								<div class="d-flex justify-content-center mb-2">
									<button type="submit" name="consultar" value="1"
										class="btn btn-primary shadow-sm rounded-3 border-0 w-100 mt-2">Consultar</button>
								</div>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>
	</main>

	<jsp:include page="/templates/footerMovil.jsp" />
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

