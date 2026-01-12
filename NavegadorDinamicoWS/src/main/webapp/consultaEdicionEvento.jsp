<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Consulta de Edición - EventosUy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">
    <jsp:include page="/templates/header.jsp" />
    <div class="flex-grow-1">

    <main class="container my-5 px-1">
        <c:if test="${not empty sessionScope.success_message}">
            <div class="alert alert-success" role="alert">
                ${sessionScope.success_message}
            </div>
            <c:remove var="success_message" scope="session" />
        </c:if>
        <c:if test="${not empty sessionScope.error_message}">
            <div class="alert alert-danger" role="alert">
                ${sessionScope.error_message}
            </div>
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

							<div class="card shadow-sm mt-4 rounded-3 overflow-hidden border-0">
                            <div class="bg-dark p-3 border-0">
                                <h4 class="fs-4 text-white">Patrocinios</h4>
                            </div>
                            <div class="card-body border-0">
                                <c:choose>
                                    <c:when test="${not empty edicion.patrocinios}">
                                        <div class="list-group">
                                            <c:forEach var="patrocinio" items="${edicion.patrocinios}">
                                                <c:set var="nivelLowerCase" value="${fn:toLowerCase(patrocinio.nivel)}" />
                                                <c:choose>
                                                    <c:when test="${nivelLowerCase eq 'platino'}"><c:set var="badgeClass" value="bg-light text-dark border border-dark" /></c:when>
                                                    <c:when test="${nivelLowerCase eq 'oro'}"><c:set var="badgeClass" value="bg-warning text-dark" /></c:when>
                                                    <c:when test="${nivelLowerCase eq 'plata'}"><c:set var="badgeClass" value="bg-secondary" /></c:when>
                                                    <c:when test="${nivelLowerCase eq 'bronce'}"><c:set var="badgeClass" value="bg-danger" /></c:when>
                                                    <c:otherwise><c:set var="badgeClass" value="bg-secondary" /></c:otherwise>
                                                </c:choose>
                                                <a href="#" class="list-group-item list-group-item-action border-0"
                                                   data-bs-toggle="modal" data-bs-target="#modalConsultaPatrocinio"
                                                   data-codigo="${patrocinio.codigo}"
                                                   data-tipo-registro="${patrocinio.tipoRegistroNombre}"
                                                   data-cantidad="${patrocinio.cantidadRegistros}"
                                                   data-nivel="${patrocinio.nivel}"
                                                   data-aporte="${patrocinio.monto}"
                                                   data-institucion="${patrocinio.institucionNombre}"
                                                   data-fecha-alta="${patrocinio.fechaString}">
                                                    <span class="d-flex w-100 justify-content-between align-items-center">
                                                        <span class="mb-1 fst-italic fs-5 fw-normal">${patrocinio.codigo}</span>
                                                        <span class="badge ${badgeClass} rounded-pill d-flex align-items-center justify-content-center px-3 py-1 fs-7 shadow">
                                                            ${patrocinio.nivel}
                                                        </span>
                                                    </span>
                                                    <span class="mb-1 d-block">${patrocinio.institucionNombre}</span>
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
																	$${tipo.costo} </span>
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
								<c:if test="${not empty sessionScope.usuario_logueado and sessionScope.usuario_logueado['class'].simpleName eq 'DtAsistente'}">
                                <div class="card shadow-sm rounded-3 mt-4 overflow-hidden border-0">
                                    <div class="card-header bg-dark text-white text-center ">
                                        <h3 class="h5 mb-0">Regístrate ahora</h3>
                                    </div>
                                    <div class="card-body">
                                        <div class="d-flex justify-content-center">
                                            <c:url var="registroUrl" value="RegistroAEdicionServlet">
                                                <c:param name="evento" value="${nombreEvento}" />
                                                <c:param name="edicion" value="${edicion.nombre}" />
                                            </c:url>
                                            <a href="${registroUrl}" class="btn btn-outline-primary rounded-3 shadow-sm w-100">Registrarse</a>
                                        </div>
                                    </div>
                                </div>
                            </c:if>

                            <c:if test="${empty sessionScope.usuario_logueado}">
                                <c:set var="rutaActual" value="${requestScope['jakarta.servlet.forward.request_uri'] != null ? requestScope['jakarta.servlet.forward.request_uri'] : pageContext.request.requestURI}" />
                                <c:set var="queryActual" value="${requestScope['jakarta.servlet.forward.query_string'] != null ? requestScope['jakarta.servlet.forward.query_string'] : pageContext.request.queryString}" />
                                <c:set var="urlDeRetorno" value="${rutaActual}${not empty queryActual ? '?' : ''}${queryActual}" />
                                <c:url var="loginUrl" value="login.jsp">
                                    <c:param name="urlDeRetorno" value="${urlDeRetorno}" />
                                </c:url>
                                <div class="card shadow-sm rounded-3 mt-4 overflow-hidden border-0">
                                    <div class="card-header bg-dark text-white text-center">
                                        <h3 class="h5 mb-0">Regístrate ahora</h3>
                                    </div>
                                    <div class="card-body rounded-3">
                                        <div class="d-flex justify-content-center">
                                            <span class="d-flex w-100" tabindex="0" data-bs-toggle="popover" data-bs-trigger="hover focus" data-bs-placement="right" data-bs-content="Inicia sesión para poder registrarte" data-bs-custom-class="popover-custom">
                                                <button class="btn btn-outline-primary rounded-3 w-100" style="pointer-events: none;" type="button" disabled>
                                                    Registrarse
                                                </button>
                                            </span>
                                        </div>
                                        <div class="d-flex justify-content-center mt-3">
                                            <a href="${loginUrl}" class="btn btn-primary rounded-3 w-100"> Iniciar Sesión </a>
                                        </div>
                                    </div>
                                </div>
                            </c:if>

                            <c:if test="${not empty sessionScope.usuario_logueado and sessionScope.usuario_logueado['class'].simpleName eq 'DtOrganizador' and sessionScope.usuario_logueado.nickname eq edicion.organizador}">
                                <div class="card shadow-sm rounded-3 mt-4 overflow-hidden border-0">
                                    <div class="card-header bg-dark text-white text-center">
                                        <h3 class="h5 mb-0">Usuarios registrados</h3>
                                    </div>
                                    <div class="card-body border-0">
                                        <c:choose>
                                            <c:when test="${not empty registros}">
                                                <div class="list-group">
                                                    <c:forEach var="reg" items="${registros}">
                                                        
                                                        <c:set var="fechaRegistroStr" value="${mapaFechasRegistros[reg.nickname]}" />
                                                        
                                                        <a href="#" class="list-group-item list-group-item-action border-0"
                                                           data-bs-toggle="modal"
                                                           data-bs-target="#modalConsultaRegistro"
                                                           
                                                           data-nickname="${reg.nickname}"
                                                           data-tipo="${reg.tipoRegistro}"
                                                           data-costo="${reg.costo}"
                                                           
                                                           data-fecha="${fechaRegistroStr}" 
                                                           data-asistencia="${reg.isAsistencia()}"
                                                           data-codigo="${not empty reg.patrocinio ? reg.patrocinio.codigo : 'N/A'}">
                                                            
                                                            <span class="fw-bold">${reg.nickname}</span>
                                                            <span class="text-muted d-block">Tipo: ${reg.tipoRegistro}</span>
                                                            
                                                        </a>
                                                    </c:forEach>
                                                </div>
                                            </c:when>
                                            <c:otherwise>
                                                <p>No hay asistentes registrados en esta edición.</p>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </div>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="alert alert-warning" role="alert">
                    No se encontró la edición solicitada o no se proporcionaron los datos necesarios.
                </div>
            </c:otherwise>
        </c:choose>

        <div class="modal fade border-0" id="modalConsultaTipoRegistro" tabindex="-1" role="dialog" aria-labelledby="modalTipoRegistroLabel" aria-hidden="true">
            <div class="modal-dialog border-0" role="document">
                <div class="modal-content border-0">
                    <div class="modal-header bg-dark shadow border-0">
                        <h5 class="modal-title mx-auto text-center text-white border-0 fs-3" id="modalTipoRegistroLabel">Tipo de Registro</h5>
                        <button type="button" class="btn btn-white text-white fs-4 btn-close-lg" data-bs-dismiss="modal" aria-label="Cerrar">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body border-0 bg-light p-2">
                        <ul class="list-group bg-light list-group-flush rounded-3">
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Nombre:</strong> <span id="modalNombre"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Costo:</strong> $<span id="modalCosto"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Cupos disponibles:</strong> <span id="modalCupos"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Descripción:</strong> <span id="modalDescripcion"></span></li>
                        </ul>
                    </div>
                    <div class="modal-footer bg-light border-0"></div>
                </div>
            </div>
        </div>

        <div class="modal fade border-0" id="modalConsultaPatrocinio" tabindex="-1" role="dialog" aria-labelledby="modalPatrocinioLabel" aria-hidden="true">
            <div class="modal-dialog border-0" role="document">
                <div class="modal-content border-0">
                    <div class="modal-header bg-dark shadow border-0">
                        <h5 class="modal-title mx-auto text-white border-0 text-center fs-3" id="modalPatrocinioLabel">Consulta de Patrocinio</h5>
                        <button type="button" class="btn btn-white text-white fs-4 btn-close-lg" data-bs-dismiss="modal" aria-label="Cerrar">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body border-0 bg-light p-2">
                        <ul class="list-group bg-light list-group-flush rounded-3">
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Código:</strong> <span id="modalCodigo"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Tipo de registro:</strong> <span id="modalTipoRegistro"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Cantidad registros:</strong> <span id="modalCantidad"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Nivel de patrocinio:</strong> <span id="modalNivel"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Aporte económico:</strong> $<span id="modalAporte"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Institución:</strong> <span id="modalInstitucion"></span></li>
                            <li class="list-group-item bg-light p-3 py-2 border-0"><strong>Fecha de alta:</strong> <span id="modalFechaAlta"></span></li>
                        </ul>
                    </div>
                    <div class="modal-footer bg-light border-0"></div>
                </div>
            </div>
        </div>

        <div class="modal fade border-0" id="modalConsultaRegistro" tabindex="-1" aria-labelledby="modalRegistroLabel" aria-hidden="true">
            <div class="modal-dialog border-0">
                <div class="modal-content border-0">
                    <div class="modal-header bg-dark text-white border-0">
                        <h5 class="modal-title mx-auto" id="modalRegistroLabel">Consulta de Registro</h5>
                        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Cerrar"></button>
                    </div>
                    <div class="modal-body bg-light">
                        <ul class="list-group list-group-flush">
                            <li class="list-group-item bg-light border-0"><strong>Asistente:</strong> <span id="regNickname"></span></li>
                            <li class="list-group-item bg-light border-0"><strong>Tipo de registro:</strong> <span id="regTipo"></span></li>
                            <li class="list-group-item bg-light border-0"><strong>Costo:</strong> $<span id="regCosto"></span></li>
                            <li class="list-group-item bg-light border-0"><strong>Fecha de registro:</strong> <span id="regFecha"></span></li>
                            <li class="list-group-item bg-light border-0"><strong>Código de patrocinio:</strong> <span id="regCodigo"></span></li>
                            <li class="list-group-item bg-light border-0"><strong>Asistencia:</strong> <span id="regAsistencia"></span></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <script>
            var modal = document.getElementById('modalConsultaTipoRegistro');
            modal.addEventListener('show.bs.modal', function(event) {
                var button = event.relatedTarget;
                modal.querySelector('#modalNombre').textContent = button.getAttribute('data-nombre');
                modal.querySelector('#modalDescripcion').textContent = button.getAttribute('data-descripcion');
                modal.querySelector('#modalCosto').textContent = button.getAttribute('data-costo');
                modal.querySelector('#modalCupos').textContent = button.getAttribute('data-cupos');
            });

            var modalPatrocinio = document.getElementById('modalConsultaPatrocinio');
            modalPatrocinio.addEventListener('show.bs.modal', function(event) {
                var button = event.relatedTarget;
                modalPatrocinio.querySelector('#modalCodigo').textContent = button.getAttribute('data-codigo');
                modalPatrocinio.querySelector('#modalTipoRegistro').textContent = button.getAttribute('data-tipo-registro');
                modalPatrocinio.querySelector('#modalCantidad').textContent = button.getAttribute('data-cantidad');
                modalPatrocinio.querySelector('#modalNivel').textContent = button.getAttribute('data-nivel');
                modalPatrocinio.querySelector('#modalAporte').textContent = button.getAttribute('data-aporte');
                modalPatrocinio.querySelector('#modalInstitucion').textContent = button.getAttribute('data-institucion');
                modalPatrocinio.querySelector('#modalFechaAlta').textContent = button.getAttribute('data-fecha-alta');
            });

            var modalRegistro = document.getElementById('modalConsultaRegistro');
            modalRegistro.addEventListener('show.bs.modal', function(event) {
                var button = event.relatedTarget;
                var asistenciaBoolean = button.getAttribute('data-asistencia');
                var asistenciaTexto = (asistenciaBoolean === 'true') ? 'Sí' : 'No';
                modalRegistro.querySelector('#regNickname').textContent = button.getAttribute('data-nickname');
                modalRegistro.querySelector('#regTipo').textContent = button.getAttribute('data-tipo');
                modalRegistro.querySelector('#regCosto').textContent = button.getAttribute('data-costo');
                modalRegistro.querySelector('#regFecha').textContent = button.getAttribute('data-fecha');
                modalRegistro.querySelector('#regCodigo').textContent = button.getAttribute('data-codigo');
                modalRegistro.querySelector('#regAsistencia').textContent = asistenciaTexto;
            });

            document.addEventListener('DOMContentLoaded', function () {
                const popoverTriggerList = document.querySelectorAll('[data-bs-toggle="popover"]');
                popoverTriggerList.forEach(el => new bootstrap.Popover(el));
            });
        </script>
    </main>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
 </div>
    <jsp:include page="/templates/footer.jsp" />
</body>
</html>