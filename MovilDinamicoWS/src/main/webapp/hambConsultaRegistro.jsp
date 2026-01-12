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
						<h2>Consulta Registro</h2>
					</div>
					<div class="card shadow-sm rounded-3 border-0">
						<div class="card-body">
							<c:if test="${not empty successMessage}">
							    <div class="alert alert-success" role="alert">
							        ${successMessage}
							    </div>
							</c:if>
							<c:if test="${not empty error}">
							    <div class="alert alert-danger" role="alert">
							        ${error}
							    </div>
							</c:if>
						
							<form action="consultaRegistro" method="get">
								<div class="col-12 mb-3">
									<label for="ediciones" class="form-label">Ediciones a las que se ha registrado
										</label> <select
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
								
								<c:set var="asistenciaConfirmada" value="${true}" />
								<c:if test="${not empty edicionSeleccionada}">
									<c:forEach var="r" items="${registros}">
										<c:if test="${r.edicion.nombre eq edicionSeleccionada}">
											<c:set var="asistenciaConfirmada" value="${r.isAsistencia()}" />
										</c:if>
									</c:forEach>
								</c:if>
								
								<div class="d-flex justify-content-center mb-2">
							    <button 
							        type="submit" 
							        name="confirmar" 
							        value="1"
							        class="btn shadow-sm rounded-3 border-0 w-100 mt-2 
							               ${asistenciaConfirmada ? 'btn-danger' : 'btn-success'}"
							        ${asistenciaConfirmada ? 'disabled' : ''}
							    >
							        ${asistenciaConfirmada ? 'Asistencia Confirmada' : 'Confirmar Asistencia'}
							    </button>
							</div>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>
	</main>

	
	<c:if test="${not empty registroSeleccionado}">
		<div class="modal fade mt-4" id="modalRegistro" tabindex="-1"
			aria-labelledby="modalRegistroLabel" aria-hidden="true">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-header bg-dark text-white border-0 ">
						<h5 class="modal-title" id="modalRegistroLabel">Detalle del
							Registro</h5>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Close"></button>
					</div>
					<div class="modal-body">
						<c:set var="reg" value="${registroSeleccionado}" />
						<c:set var="ed" value="${reg.edicion}" />
						<c:set var="eventoPadre" value="${mapaEventoPorEdicion[ed.nombre]}" />
						<c:choose>
							<c:when
								test="${not empty reg.patrocinio and not empty reg.patrocinio.institucionNombre}">
								<c:set var="formaRegistro"
									value="Patrocinio de ${reg.patrocinio.institucionNombre}" />
							</c:when>
							<c:otherwise>
								<c:set var="formaRegistro" value="General" />
							</c:otherwise>
						</c:choose>

						<p>
							<strong>Evento:</strong> ${eventoPadre}
						</p>
						<p>
							<strong>Edición:</strong> ${ed.nombre}
						</p>
						<p>
							<strong>Tipo de Registro:</strong> ${reg.tipoRegistro}
						</p>
						<p>
							<strong>Fecha de Registro:</strong> ${mapaFechasRegistros[ed.nombre]}
						</p>
						<p>
							<strong>Costo:</strong> $${reg.costo}
						</p>
						<p>
							<strong>Forma de Registro:</strong> ${formaRegistro}
						</p>
						<p>
							<strong>Asistencia confirmada:</strong>
							<c:choose>
								<c:when test="${reg.isAsistencia() == true}">Sí</c:when>
								<c:otherwise>No</c:otherwise>
							</c:choose>
						</p>
					</div>
				</div>
			</div>
		</div>
	</c:if>

	<jsp:include page="/templates/footerMovil.jsp" />
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

	<!-- Script to show modal -->
	<script>
		document.addEventListener('DOMContentLoaded', function() {
			<c:if test="${mostrarModal == true}">
			var myModal = new bootstrap.Modal(document
					.getElementById('modalRegistro'), {});
			myModal.show();
			</c:if>
		});
	</script>
</body>
</html>

