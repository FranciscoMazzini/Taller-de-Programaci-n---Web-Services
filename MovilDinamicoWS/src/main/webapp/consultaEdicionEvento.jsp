<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Consulta de Edición - EventosUy</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">
	<jsp:include page="/templates/headerMovil.jsp" />
	<div class="flex-grow-1">

		<main class="container my-5 px-1">
			<c:if test="${not empty sessionScope.success_message}">
				<div class="alert alert-success" role="alert">
					${sessionScope.success_message}</div>
				<c:remove var="success_message" scope="session" />
			</c:if>
			<c:if test="${not empty sessionScope.error_message}">
				<div class="alert alert-danger" role="alert">
					${sessionScope.error_message}</div>
				<c:remove var="error_message" scope="session" />
			</c:if>

			<c:choose>
				<c:when test="${not empty edicion}">
					<div class="row">
						<div class="col-md-8 mb-4 mb-md-0">
							<div class="card shadow-sm border-0">
								<div class="card-body">
									<h2 class="card-title mb-3 fs-2">${edicion.nombre}</h2>
									<p class="card-subtitle mb-2 text-muted fst-italic">Organizador:
										${edicion.organizador}</p>
								</div>
								<c:choose>
									<c:when test="${not empty edicion.imagenUrl}">
										<div class="imagen-evento"
											style="height: 300px; background-image: url('${edicion.imagenUrl}'); background-size: cover; background-position: center;">
										</div>
									</c:when>
									<c:otherwise>
										<div class="imagen-evento"
											style="height: 300px; background-color: #e9ecef; display: flex; align-items: center; justify-content: center;">
											Imagen no disponible</div>
									</c:otherwise>
								</c:choose>
								<div class="card-body p-0">
									<div class="p-3 bg-dark">
										<h4 class="fs-4 text-white">Detalles de la edición</h4>
									</div>
									<div class="card-body flex-grow-1">
										<div class="row mt-1 ">
											<div class="col-md-6">
												<p>
													<strong>Sigla:</strong> ${edicion.sigla}
												</p>
												<p>
													<strong>Ciudad:</strong> ${edicion.ciudad}
												</p>
												<p>
													<strong>País:</strong> ${edicion.pais}
												</p>
											</div>
											<div class="col-md-6">
												<p>
													<strong>Fecha de Inicio:</strong> ${fechaInicio}
												</p>
												<p>
													<strong>Fecha de Fin:</strong> ${fechaFin}
												</p>
												<p>
													<strong>Fecha de Alta:</strong> ${fechaAlta}
												</p>
											</div>
										</div>
									</div>
								</div>
								<c:if test="${not empty edicion.videoUrl}">
									<div class="p-3 bg-dark">
										<h4 class="fs-4 text-white">Video de la edición</h4>
									</div>
									<div class="ratio ratio-16x9">
										<iframe src="${edicion.videoUrl}" title="Video de la edición"
											frameborder="0" allowfullscreen> </iframe>
									</div>
								</c:if>
							</div>

							<div
								class="card shadow-sm rounded-3 mt-4 overflow-hidden border-0">
								<div class="card-header bg-dark text-white text-center">
									<h3 class="h5 mb-0">Mi Registro</h3>
								</div>
								<div class="card-body">
									<c:choose>
										<c:when
											test="${sessionScope.usuario_logueado != null && not empty registroUsuarioActual}">
											<button type="button" class="btn btn-outline-primary w-100"
												data-bs-toggle="modal" data-bs-target="#modalMiRegistro">
												Ver mi registro</button>
										</c:when>
										<c:otherwise>
											<span class="d-block" tabindex="0" data-bs-toggle="popover"
												data-bs-trigger="hover focus" data-bs-placement="top"
												data-bs-content="Debes estar registrado a esta edición para poder ver el detalle de tu registro.">
												<button class="btn btn-outline-primary w-100" type="button"
													disabled>Ver mi registro</button>
											</span>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
							<div
								class="card shadow-sm mt-4 rounded-3 overflow-hidden border-0">
								<div class="bg-dark p-3 border-0">
									<h4 class="fs-4 text-white">Patrocinios</h4>
								</div>
								<div class="card-body border-0">
									<c:choose>
										<c:when test="${not empty edicion.patrocinios}">
											<div class="list-group">
												<c:forEach var="patrocinio" items="${edicion.patrocinios}">
													<c:set var="nivelLowerCase"
														value="${fn:toLowerCase(patrocinio.nivel)}" />
													<c:choose>
														<c:when test="${nivelLowerCase eq 'platino'}">
															<c:set var="badgeClass"
																value="bg-light text-dark border border-dark" />
														</c:when>
														<c:when test="${nivelLowerCase eq 'oro'}">
															<c:set var="badgeClass" value="bg-warning text-dark" />
														</c:when>
														<c:when test="${nivelLowerCase eq 'plata'}">
															<c:set var="badgeClass" value="bg-secondary" />
														</c:when>
														<c:when test="${nivelLowerCase eq 'bronce'}">
															<c:set var="badgeClass" value="bg-danger" />
														</c:when>
														<c:otherwise>
															<c:set var="badgeClass" value="bg-secondary" />
														</c:otherwise>
													</c:choose>
													<a href="#"
														class="list-group-item list-group-item-action border-0"
														data-bs-toggle="modal"
														data-bs-target="#modalConsultaPatrocinio"
														data-codigo="${patrocinio.codigo}"
														data-tipo-registro="${patrocinio.tipoRegistroNombre}"
														data-cantidad="${patrocinio.cantidadRegistros}"
														data-nivel="${patrocinio.nivel}"
														data-aporte="${patrocinio.monto}"
														data-institucion="${patrocinio.institucionNombre}"
														data-fecha-alta="${patrocinio.fechaString}"> <span
														class="d-flex w-100 justify-content-between align-items-center">
															<span class="mb-1 fst-italic fs-5 fw-normal">${patrocinio.codigo}
														</span> <span
															class="badge ${badgeClass} rounded-pill d-flex align-items-center justify-content-center px-3 py-1 fs-7 shadow">
																${patrocinio.nivel} </span>
													</span> <span class="mb-1 d-block">${patrocinio.institucionNombre}
													</span>
													</a>
												</c:forEach>
											</div>
										</c:when>
										<c:otherwise>
											<p>No hay patrocinios disponibles para esta edición.</p>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="sticky-top" style="top: 20px;">
								<div class="card shadow-sm rounded-3 overflow-hidden border-0">
									<div class="card-header bg-dark text-white text-center ">
										<h3 class="h5 mb-0 text-white">Tipos de registro</h3>
									</div>
									<div class="card-body border-0">
										<c:choose>
											<c:when test="${not empty edicion.tiposRegistro}">
												<div class="list-group">
													<c:forEach var="tipo" items="${edicion.tiposRegistro}">
														<a href="#"
															class="list-group-item list-group-item-action border-0"
															data-bs-toggle="modal"
															data-bs-target="#modalConsultaTipoRegistro"
															data-nombre="${tipo.nombre}"
															data-descripcion="${tipo.descripcion}"
															data-costo="${tipo.costo}" data-cupos="${tipo.cupo - tipo.registrosOcupados}">
															<span
															class="d-flex w-100 justify-content-between align-items-center">
																<span class="mb-1 fst-italic fs-5 fw-normal">${tipo.nombre}</span>
																<span
																class="badge bg-success rounded-pill d-flex align-items-center justify-content-center px-3 py-1 fs-7 shadow">
																	${tipo.costo} </span>
														</span> <span class="mb-1 d-block">${tipo.descripcion}</span>
														</a>
													</c:forEach>
												</div>
											</c:when>
											<c:otherwise>
												<p>No hay tipos de registro disponibles para esta
													edición.</p>
											</c:otherwise>
										</c:choose>
									</div>
								</div>
							</div>
						</div>
					</div>
				</c:when>
				<c:otherwise>
					<div class="alert alert-warning" role="alert">No se encontró
						la edición solicitada o no se proporcionaron los datos necesarios.
					</div>
				</c:otherwise>
			</c:choose>

			<div class="modal fade" id="modalConsultaTipoRegistro" tabindex="-1"
				aria-labelledby="modalTipoRegistroLabel" aria-hidden="true">
				<div class="modal-dialog">
					<div class="modal-content">
						<div class="modal-header bg-dark text-white">
							<h5 class="modal-title" id="modalTipoRegistroLabel">Detalles
								del Tipo de Registro</h5>
							<button type="button" class="btn-close btn-close-white"
								data-bs-dismiss="modal" aria-label="Close"></button>
						</div>
						<div class="modal-body">
							<p>
								<strong>Nombre:</strong> <span id="modalNombre"></span>
							</p>
							<p>
								<strong>Descripción:</strong> <span id="modalDescripcion"></span>
							</p>
							<p>
								<strong>Costo:</strong> $<span id="modalCosto"></span>
							</p>
							<p>
								<strong>Cupos:</strong> <span id="modalCupos"></span>
							</p>
						</div>
					</div>
				</div>
			</div>

			<div class="modal fade" id="modalConsultaPatrocinio" tabindex="-1"
				aria-labelledby="modalPatrocinioLabel" aria-hidden="true">
				<div class="modal-dialog">
					<div class="modal-content">
						<div class="modal-header bg-dark text-white">
							<h5 class="modal-title" id="modalPatrocinioLabel">Detalles
								del Patrocinio</h5>
							<button type="button" class="btn-close btn-close-white"
								data-bs-dismiss="modal" aria-label="Close"></button>
						</div>
						<div class="modal-body">
							<p>
								<strong>Código:</strong> <span id="patrocinioCodigo"></span>
							</p>
							<p>
								<strong>Tipo de registro:</strong> <span
									id="patrocinioTipoRegistro"></span>
							</p>
							<p>
								<strong>Cantidad de registros:</strong> <span
									id="patrocinioCantidad"></span>
							</p>
							<p>
								<strong>Nivel:</strong> <span id="patrocinioNivel"></span>
							</p>
							<p>
								<strong>Aporte:</strong> $<span id="patrocinioAporte"></span>
							</p>
							<p>
								<strong>Institución:</strong> <span id="patrocinioInstitucion"></span>
							</p>
							<p>
								<strong>Fecha de alta:</strong> <span id="patrocinioFechaAlta"></span>
							</p>
						</div>
					</div>
				</div>
			</div>

			<div class="modal fade" id="modalMiRegistro" tabindex="-1"
				aria-labelledby="modalMiRegistroLabel" aria-hidden="true">
				<div class="modal-dialog modal-dialog-centered">
					<div class="modal-content">
						<div class="modal-header bg-dark text-white">
							<h5 class="modal-title" id="modalMiRegistroLabel">Detalle de
								mi Registro</h5>
							<button type="button" class="btn-close btn-close-white"
								data-bs-dismiss="modal" aria-label="Close"></button>
						</div>
						<div class="modal-body">

							<c:set var="reg" value="${registroUsuarioActual}" />
							<c:set var="ed" value="${reg.edicion}" />
							<c:set var="eventoPadre"
								value="${mapaEventoPorEdicion[ed.nombre]}" />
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
								<strong>Fecha de Registro:</strong>
								${mapaFechasRegistros[ed.nombre]}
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

		</main>
	</div>
	<jsp:include page="/templates/footerMovil.jsp" />

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	<script>
document.addEventListener('DOMContentLoaded', function () {
    const popoverTriggerList = document.querySelectorAll('[data-bs-toggle="popover"]');
    popoverTriggerList.forEach(el => new bootstrap.Popover(el));
    
    const modalTipoRegistro = document.getElementById('modalConsultaTipoRegistro');
    if (modalTipoRegistro) {
        modalTipoRegistro.addEventListener('show.bs.modal', function(event) {
            const button = event.relatedTarget;
            modalTipoRegistro.querySelector('#modalNombre').textContent = button.getAttribute('data-nombre') || '';
            modalTipoRegistro.querySelector('#modalDescripcion').textContent = button.getAttribute('data-descripcion') || '';
            modalTipoRegistro.querySelector('#modalCosto').textContent = button.getAttribute('data-costo') || '';
            modalTipoRegistro.querySelector('#modalCupos').textContent = button.getAttribute('data-cupos') || '';
        });
    }

    const modalPatrocinio = document.getElementById('modalConsultaPatrocinio');
    if (modalPatrocinio) {
        modalPatrocinio.addEventListener('show.bs.modal', function(event) {
            const button = event.relatedTarget;
            modalPatrocinio.querySelector('#patrocinioCodigo').textContent = button.getAttribute('data-codigo') || '';
            modalPatrocinio.querySelector('#patrocinioTipoRegistro').textContent = button.getAttribute('data-tipo-registro') || '';
            modalPatrocinio.querySelector('#patrocinioCantidad').textContent = button.getAttribute('data-cantidad') || '';
            modalPatrocinio.querySelector('#patrocinioNivel').textContent = button.getAttribute('data-nivel') || '';
            modalPatrocinio.querySelector('#patrocinioAporte').textContent = button.getAttribute('data-aporte') || '';
            modalPatrocinio.querySelector('#patrocinioInstitucion').textContent = button.getAttribute('data-institucion') || '';
            modalPatrocinio.querySelector('#patrocinioFechaAlta').textContent = button.getAttribute('data-fecha-alta') || '';
        });
    }
});
</script>
</body>
</html>