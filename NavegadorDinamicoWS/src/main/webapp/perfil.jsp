<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Perfil - EventosUy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>

<body class="d-flex flex-column min-vh-100">

<jsp:include page="/templates/header.jsp" />

<c:set var="usuario" value="${requestScope.usuario}" />
<c:set var="usuarioLogueado" value="${sessionScope.usuario_logueado}" />
<c:set var="esPropioPerfil" value="${not empty usuarioLogueado and not empty usuario and usuarioLogueado.nickname eq usuario.nickname}" />

<c:choose>
    <c:when test="${not empty usuario.imagenUrl}">
        <c:set var="imagen" value="${usuario.imagenUrl}" />
    </c:when>
    <c:otherwise>
        <c:set var="imagen" value="img/default-user.png" />
    </c:otherwise>
</c:choose>

<main class="flex-grow-1">
<div class="container my-5">

<div class="row g-4">
    <div class="col-md-12">
        <div class="d-flex justify-content-between align-items-start mb-4">
            <div class="d-flex align-items-center gap-4">
                <img src="${imagen}" class="rounded-circle shadow-sm" width="96" height="96" alt="Foto del usuario"/>
                <div>
                    <h2 class="h4 mb-1">
                        <c:choose>
                            <c:when test="${usuario['class'].simpleName eq 'DtAsistente'}">Datos del asistente</c:when>
                            <c:otherwise>Datos del organizador</c:otherwise>
                        </c:choose>
                    </h2>
                    <p class="text-secondary mb-0">
                        <strong>Nickname:</strong> ${usuario.nickname} |
                        <strong>Email:</strong> ${usuario.email}
                    </p>

                    <c:if test="${usuario['class'].simpleName eq 'DtAsistente'}">
                        <p class="text-secondary mb-0"><strong>Nombre:</strong> ${usuario.nombre} | <strong>Apellido:</strong> ${usuario.apellido}</p>
                        <p class="text-secondary mb-0"><strong>Fecha de Nacimiento:</strong> ${requestScope.fechaNacString}</p>
                        <p class="text-secondary mb-0">
                            <strong>Institución:</strong> ${not empty usuario.institucion ? usuario.institucion : 'Ninguna'}
                        </p>
                    </c:if>

                    <c:if test="${usuario['class'].simpleName eq 'DtOrganizador'}">
                        <p class="text-secondary mb-0"><strong>Nombre:</strong> ${usuario.nombre}</p>
                        <p class="text-secondary mb-0">
                            <strong>Sitio Web:</strong>
                            <c:choose>
                                <c:when test="${not empty usuario.linkWeb}">
                                    <a href="${usuario.linkWeb}" target="_blank" rel="noopener" class="text-primary text-decoration-none">${usuario.linkWeb}</a>
                                </c:when>
                                <c:otherwise>
                                    <span class="text-secondary">Ninguno</span>
                                </c:otherwise>
                            </c:choose>
                        </p>
                    </c:if>
                    
                    <div class="d-flex gap-2 mt-2">
                        <button type="button" class="btn btn-outline-secondary btn-sm" data-bs-toggle="modal" data-bs-target="#seguidoresModal">
                            Seguidores <span class="badge bg-secondary">${fn:length(seguidores)}</span>
                        </button>
                        <button type="button" class="btn btn-outline-secondary btn-sm" data-bs-toggle="modal" data-bs-target="#seguidosModal">
                            Seguidos <span class="badge bg-secondary">${fn:length(seguidos)}</span>
                        </button>
                    </div>
                </div>
            </div>

            <div class="d-flex flex-column align-items-end gap-2 ms-auto">
                <c:if test="${esPropioPerfil}">
                    <c:url var="modificarUrl" value="/modificarPerfil">
                        <c:param name="returnUrl" value="perfil" />
                        <c:param name="nickname" value="${usuario.nickname}" />
                    </c:url>
                    <a href="${modificarUrl}" class="btn btn-primary shadow-sm">Modificar perfil</a>
                </c:if>

                <c:if test="${not esPropioPerfil and not empty usuarioLogueado}">
                    <form action="seguirUsuario" method="POST" class="d-inline">
                        <input type="hidden" name="nicknameSeguido" value="${usuario.nickname}" />
                        <c:url var="currentUrl" value="/perfil">
                            <c:param name="nickname" value="${usuario.nickname}" />
                        </c:url>
                        <input type="hidden" name="returnUrl" value="${currentUrl}" />
                        <c:choose>
                            <c:when test="${sigueAlUsuario}">
                                <input type="hidden" name="accion" value="dejarDeSeguir" />
                                <button type="submit" class="btn btn-danger shadow-sm">Dejar de Seguir</button>
                            </c:when>
                            <c:otherwise>
                                <input type="hidden" name="accion" value="seguir" />
                                <button type="submit" class="btn btn-success shadow-sm">Seguir</button>
                            </c:otherwise>
                        </c:choose>
                    </form>
                </c:if>
            </div>
        </div>

        <c:if test="${usuario['class'].simpleName eq 'DtAsistente' and esPropioPerfil}">
        <section class="mb-4">
            <h3 class="h5 mb-3">Mis registros</h3>
            <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-3">
            <c:choose>
                <c:when test="${not empty registros}">
                    <c:forEach var="reg" items="${registros}" varStatus="loop">
                        <c:set var="ed" value="${reg.edicion}" />
                        <c:set var="eventoPadre" value="${mapaEventoPorEdicion[ed.nombre]}" />
                        <c:set var="modalId" value="modalRegistro${loop.index}" />
                        <c:choose>
                            <c:when test="${not empty reg.patrocinio and not empty reg.patrocinio.institucionNombre}">
                                <c:set var="formaRegistro" value="Patrocinio de ${reg.patrocinio.institucionNombre}" />
                            </c:when>
                            <c:otherwise>
                                <c:set var="formaRegistro" value="General" />
                            </c:otherwise>
                        </c:choose>

                        <div class="col">
                            <div class="card h-100 shadow-sm border-0" role="button" data-bs-toggle="modal" data-bs-target="#${modalId}">
                                <c:choose>
                                    <c:when test="${not empty ed.imagenUrl}">
                                        <img src="${ed.imagenUrl}" class="card-img-top" alt="${ed.nombre}" />
                                    </c:when>
                                    <c:otherwise>
                                        <div class="d-flex align-items-center justify-content-center bg-light text-muted" style="height: 180px; border-bottom: 1px solid #ddd;">
                                            <span>No hay imagen</span>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                                <div class="card-body">
                                    <h3 class="h6 card-title mb-1">${ed.nombre} • ${ed.sigla}</h3>
                                    <p class="card-text small text-secondary mb-1">${ed.ciudad}, ${ed.pais}</p>
                                    <p class="card-text small mb-0">
                                        Registro: ${reg.tipoRegistro} • ${mapaFechasRegistros[ed.nombre]} • ${reg.costo}
                                    </p>
                                </div>
                            </div>

                            <div class="modal fade" id="${modalId}" tabindex="-1" aria-labelledby="${modalId}Label" aria-hidden="true">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header">
                                            <h5 class="modal-title" id="${modalId}Label">Detalle del Registro</h5>
                                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                        </div>
                                        <div class="modal-body">
                                            <p><strong>Evento:</strong> ${eventoPadre}</p>
                                            <p><strong>Edición:</strong> ${ed.nombre}</p>
                                            <p><strong>Tipo de Registro:</strong> ${reg.tipoRegistro}</p>
                                            <p><strong>Fecha de Registro:</strong> ${mapaFechasRegistros[ed.nombre]}</p>
                                            <p><strong>Costo:</strong> ${reg.costo}</p>
                                            <p><strong>Forma de Registro:</strong> ${formaRegistro}</p>
                                            <p><strong>Asistencia confirmada:</strong> 
                                                <c:choose>
                                                    <c:when test="${reg.isAsistencia() == true}">
                                                        Sí
                                                    </c:when>
                                                    <c:otherwise>
                                                        No
                                                    </c:otherwise>
                                                </c:choose>
                                            </p>
																<c:if test="${reg.isAsistencia() == true}">
																	<form action="descargarConstancia" method="get"
																		target="_blank">
																		<input type="hidden" name="evento"
																			value="${eventoPadre}"> <input type="hidden"
																			name="edicion" value="${ed.nombre}">
																		<button type="submit"
																			class="btn btn-outline-success btn-sm">
																			Descargar Constancia (PDF)</button>
																	</form>
																</c:if>
															</div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <p class="text-secondary">No hay registros disponibles.</p>
                </c:otherwise>
            </c:choose>
            </div>
        </section>
        </c:if>

        <c:if test="${usuario['class'].simpleName eq 'DtOrganizador'}">
        <section class="mb-4">
            <div class="card shadow-sm rounded-3 border-0">
                <div class="card-body">
                    <h3 class="h5 mb-2">Descripción</h3>
                    <p class="mb-0">${usuario.descripcion}</p>
                </div>
            </div>
        </section>

        <c:if test="${esPropioPerfil}">
            <div class="mt-3 d-flex flex-wrap gap-2">
                <a href="altaEventoServlet" class="btn btn-outline-primary shadow-sm">+ Evento</a>
                <a href="altaEdicionEventoServlet" class="btn btn-outline-primary shadow-sm">+ Edición</a>
                <a href="altaTipoDeRegistro" class="btn btn-outline-primary shadow-sm">+ Tipo Registro</a>
                <a href="altaInstitucion.jsp" class="btn btn-outline-primary shadow-sm">+ Institución</a>
                <a href="altaPatrocinioServlet" class="btn btn-outline-primary shadow-sm">+ Patrocinio</a>
                <a href="finalizarEventoServlet" class="btn btn-outline-danger shadow-sm">✖ Finalizar Evento</a>
            </div>
        </c:if>

        <section class="mt-5 mb-4">
            <h3 class="h5 mb-3">Ediciones Aceptadas</h3>
            <div class="row g-4">
                <c:choose>
                    <c:when test="${not empty edicionesAceptadas}">
                        <c:forEach var="e" items="${edicionesAceptadas}">
                            <c:set var="eventoPadre" value="${mapaEventoPorEdicion[e.nombre]}" />
                            <div class="col-md-6 col-lg-4">
                                <div class="card h-100 shadow-sm border-0">
                                    <c:choose>
                                        <c:when test="${not empty e.imagenUrl}">
                                            <div class="imagen-evento card-img-top" style="height: 180px; background-image: url('${e.imagenUrl}'); background-size: cover; background-position: center;"></div>
                                        </c:when>
                                        <c:otherwise>
                                            <div class="imagen-evento card-img-top bg-light d-flex align-items-center justify-content-center" style="height: 180px;">No hay imagen</div>
                                        </c:otherwise>
                                    </c:choose>
                                    <div class="card-body d-flex flex-column justify-content-between">
                                        <div>
                                            <h4 class="card-title h6">${e.nombre} • ${e.sigla}</h4>
                                            <p class="text-secondary mb-1"><strong>Evento:</strong> ${eventoPadre}</p>
                                            <p class="text-secondary mb-1">${e.ciudad}, ${e.pais}</p>
                                            <p class="mb-2"> 
                                                Inicio: ${mapaFechasEdicion[e.nombre][1]} • 
                                                Fin: ${mapaFechasEdicion[e.nombre][2]}
                                            </p>
                                        </div>
                                        <div class="text-end">
                                            <c:url var="detalleEdicionUrl" value="consultaEdicion">
                                                <c:param name="evento" value="${eventoPadre}" />
                                                <c:param name="edicion" value="${e.nombre}" />
                                            </c:url>
                                            <a href="${detalleEdicionUrl}" class="btn btn-sm btn-outline-primary px-3 py-1 rounded-3 shadow-sm">Ver detalle</a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <p class="text-secondary">No hay ediciones aceptadas.</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </section>

        <c:if test="${esPropioPerfil}">
        <section class="mb-4">
            <h3 class="h5 mb-3">Ediciones Ingresadas / Rechazadas</h3>
            <div class="row g-4">
                <c:choose>
                    <c:when test="${not empty edicionesPendientes}">
                        <c:forEach var="e" items="${edicionesPendientes}">
                            <c:set var="eventoPadre" value="${mapaEventoPorEdicion[e.nombre]}" />
                            <c:choose>
                                <c:when test="${e.estado eq 'RECHAZADA'}">
                                    <c:set var="badgeColor" value="bg-danger" />
                                    <c:set var="badgeText" value="Rechazada" />
                                </c:when>
                                <c:when test="${e.estado eq 'INGRESADA'}">
                                    <c:set var="badgeColor" value="bg-warning" />
                                    <c:set var="badgeText" value="Ingresada" />
                                </c:when>
                                <c:otherwise>
                                    <c:set var="badgeColor" value="bg-secondary" />
                                    <c:set var="badgeText" value="${not empty e.estado ? e.estado : 'Pendiente'}" />
                                </c:otherwise>
                            </c:choose>
                            <div class="col-md-6 col-lg-4">
                                <div class="card h-100 shadow-sm border-0">
                                    <c:choose>
                                        <c:when test="${not empty e.imagenUrl}">
                                            <div class="imagen-evento card-img-top" style="height: 180px; background-image: url('${e.imagenUrl}'); background-size: cover; background-position: center;"></div>
                                        </c:when>
                                        <c:otherwise>
                                            <div class="imagen-evento card-img-top bg-light d-flex align-items-center justify-content-center" style="height: 180px;">No hay imagen</div>
                                        </c:otherwise>
                                    </c:choose>
                                    <div class="card-body d-flex flex-column justify-content-between">
                                        <div>
                                            <h4 class="card-title h6">
                                                ${e.nombre} • ${e.sigla} 
                                                <span class="badge ${badgeColor} ms-2">${badgeText}</span>
                                            </h4>
                                            <p class="text-secondary mb-1"><strong>Evento:</strong> ${eventoPadre}</p>
                                            <p class="text-secondary mb-1">${e.ciudad}, ${e.pais}</p>
                                            <c:choose>
                                                <c:when test="${e.estado eq 'INGRESADA'}">
                                                    <p class="mb-0 text-warning">Esta edición aún está pendiente de aprobación.</p>
                                                </c:when>
                                                <c:when test="${e.estado eq 'RECHAZADA'}">
                                                    <p class="mb-0 text-danger">Esta edición ha sido rechazada.</p>
                                                </c:when>
                                                <c:otherwise>
                                                    <p class="mb-0 text-muted">Estado: ${not empty e.estado ? e.estado : 'Desconocido'}</p>
                                                </c:otherwise>
                                            </c:choose>
                                        </div>
                                        <div class="text-end">
                                            <c:url var="detalleEdicionUrl" value="consultaEdicion">
                                                <c:param name="evento" value="${eventoPadre}" />
                                                <c:param name="edicion" value="${e.nombre}" />
                                            </c:url>
                                            <a href="${detalleEdicionUrl}" class="btn btn-sm btn-outline-primary px-3 py-1 rounded-3 shadow-sm">Ver detalle</a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <p class="text-secondary">No hay ediciones ingresadas o rechazadas.</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </section>
        </c:if>
        </c:if>
    </div>
</div>
</div>
</main>

<div class="modal fade" id="seguidoresModal" tabindex="-1" aria-labelledby="seguidoresModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-scrollable">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="seguidoresModalLabel">Seguidores</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
        <c:choose>
          <c:when test="${not empty seguidores}">
            <ul class="list-group list-group-flush">
              <c:forEach var="u" items="${seguidores}">
                <li class="list-group-item d-flex justify-content-between align-items-center">
                  <div class="d-flex align-items-center">
                    <img src="${not empty u.imagenUrl ? u.imagenUrl : 'img/default-user.png'}" class="rounded-circle me-3" width="40" height="40">
                    <span>${u.nickname}</span>
                  </div>
                  <a href="perfil?nickname=${u.nickname}" class="btn btn-sm btn-outline-primary">Ver Perfil</a>
                </li>
              </c:forEach>
            </ul>
          </c:when>
          <c:otherwise>
            <p class="text-center text-secondary">Este usuario aún no tiene seguidores.</p>
          </c:otherwise>
        </c:choose>
      </div>
    </div>
  </div>
</div>

<div class="modal fade" id="seguidosModal" tabindex="-1" aria-labelledby="seguidosModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-scrollable">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="seguidosModalLabel">Seguidos</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
        <c:choose>
          <c:when test="${not empty seguidos}">
            <ul class="list-group list-group-flush">
              <c:forEach var="u" items="${seguidos}">
                <li class="list-group-item d-flex justify-content-between align-items-center">
                  <div class="d-flex align-items-center">
                    <img src="${not empty u.imagenUrl ? u.imagenUrl : 'img/default-user.png'}" class="rounded-circle me-3" width="40" height="40">
                    <span>${u.nickname}</span>
                  </div>
                  <a href="perfil?nickname=${u.nickname}" class="btn btn-sm btn-outline-primary">Ver Perfil</a>
                </li>
              </c:forEach>
            </ul>
          </c:when>
          <c:otherwise>
            <p class="text-center text-secondary">Este usuario aún no sigue a nadie.</p>
          </c:otherwise>
        </c:choose>
      </div>
    </div>
  </div>
</div>

<jsp:include page="/templates/footer.jsp" />
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>