<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registro a Edición Evento - EventosUy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">
    <jsp:include page="/templates/header.jsp" />
	<div class="flex-grow-1">
  
    <main class="container my-5">
        <c:choose>
            <c:when test="${not empty edicion and not empty edicion.tiposRegistro}">
                <div class="row">
                    <div class="col-md-8">
                        <div class="card shadow-sm border-0 rounded-3 overflow-hidden">
                            <div class="card-body p-0">
                                <div class="p-3">
                                    <h2 class="card-title mb-2 fs-2">${edicion.nombre}</h2>
                                    <p class="card-subtitle text-muted">Estás a un paso de registrarte. Por favor, seleccione uno de los siguientes tipos de registros.</p>
                                </div>
                                <div class="p-3 bg-dark">
                                    <h4 class="fs-4 text-white mb-0">Selecciona un Tipo de Registro</h4>
                                </div>
                                <div class="card-body">
                                    <form action="RegistroAEdicionServlet" method="post">
                                        <input type="hidden" name="evento" value="${nombreEvento}">
                                        <input type="hidden" name="edicion" value="${nombreEdicion}">
                                        
                                        <div class="list-group">
                                            <c:forEach var="tipo" items="${edicion.tiposRegistro}">
                                                <div class="list-group-item list-group-item-action d-flex align-items-center py-3">
                                                    <input type="radio" name="tipoRegistro" id="tipo-${tipo.nombre}" value="${tipo.nombre}" required class="form-check-input me-3">
                                                    <label for="tipo-${tipo.nombre}" class="w-100">
                                                        <span class="d-flex w-100 justify-content-between">
                                                            <strong class="mb-1 fst-italic fs-5">${tipo.nombre}</strong>
                                                            <span class="badge bg-success rounded-pill d-flex align-items-center justify-content-center px-3 py-1 fs-7 shadow">$${tipo.costo}</span>
                                                        </span>
                                                        <span class="mb-1 text-muted d-block">${tipo.descripcion}</span>
                                                        <small class="text-muted">Cupos disponibles: ${tipo.cupo - tipo.registrosOcupados}</small>
                                                    </label>
                                                </div>
                                            </c:forEach>
                                        </div>
                                        <div class="mt-4">
                                            <label for="codigoPatrocinio" class="form-label">Código de Patrocinio (Opcional)</label>
                                            <input type="text" class="form-control" id="codigoPatrocinio" name="codigoPatrocinio" placeholder="Ingresa tu código si tienes uno">
                                        </div>
										<div class="mt-4 d-flex justify-content-center gap-3">
											<button type="submit"
												class="btn btn-primary shadow-sm border-0 rounded-3">Confirmar
												Registro</button>
                                            <c:url var="cancelUrl" value="consultaEdicion">
                                                <c:param name="evento" value="${nombreEvento}" />
                                                <c:param name="edicion" value="${nombreEdicion}" />
                                            </c:url>
											<a href="${cancelUrl}"
												class="btn btn-outline-secondary shadow-sm border-0 rounded-3">Cancelar</a>
										</div>
									</form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="sticky-top" style="top: 20px;">
                            <div class="card shadow-sm rounded-3 overflow-hidden border-0">
                                <div class="card-header bg-dark text-white text-center">
                                    <h3 class="h5 mb-0">Resumen de la Edición</h3>
                                </div>
                                <div class="card-body">
                                    <h5>${edicion.nombre}</h5>
                                    <p class="mb-1"><strong>Del:</strong> ${fechaDesdeString}</p>
                                    <p class="mb-2"><strong>Al:</strong> ${fechaHastaString}</p>
                                    <p class="mb-1"><strong>Lugar:</strong> ${edicion.ciudad}, ${edicion.pais}</p>
                                    <p class="mb-2"><strong>Organizado por:</strong> ${edicion.organizador}</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="alert alert-warning" role="alert">
                    No se encontraron tipos de registro para esta edición, la edición no es válida o ya no quedan cupos.
                </div>
            </c:otherwise>
        </c:choose>
    </main>
</div>
    <jsp:include page="/templates/footer.jsp" />
</body>
</html>