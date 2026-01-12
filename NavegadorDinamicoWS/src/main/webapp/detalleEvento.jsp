<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>
        <c:choose>
            <c:when test="${not empty evento}">
                <c:out value="${evento.nombre}" /> - EventosUy
            </c:when>
            <c:otherwise>Detalle de Evento</c:otherwise>
        </c:choose>
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body>
    <jsp:include page="/templates/header.jsp" />

    <c:if test="${not empty error}">
        <div class="container mt-3">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <strong>Error:</strong> <c:out value="${error}" />
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        </div>
    </c:if>

    <c:choose>
        <c:when test="${not empty evento}">
            <div class="container my-5">
                <div class="row gx-5">
                    <div class="col-md-3 mb-4 mb-md-0">
                        <div class="row">
                            <jsp:include page="/templates/barraLateralCategorias.jsp" />
                        </div>
                        <div class="row mt-3">
                            <a href="usuarios" class="btn btn-outline-primary rounded-3 shadow-sm">Usuarios</a>
                        </div>
                    </div>

                    <div class="col-md-9">
                        <div class="titulo-pagina mb-4 text-center">
                            <h2>Consulta de Evento</h2>
                        </div>
                        
                        <div class="card shadow-sm border-0 rounded-3">
                            <div class="card-body">
                                <div class="header-evento mb-4">
                                    <h1 class="card-title">
                                        <c:out value="${evento.nombre}" />
                                    </h1>
                                </div>
                            </div>

                            <c:choose>
                                <c:when test="${not empty evento.imagenUrl}">
                                    <div class="imagen-evento mb-4" 
                                         style="height: 300px; background-image: url('<c:out value="${evento.imagenUrl}" />'); background-size: cover; background-position: center;">
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div class="imagen-evento mb-4" 
                                         style="height: 300px; background-color: #e9ecef; display: flex; align-items: center; justify-content: center;">
                                        <span class="text-muted">Imagen no disponible</span>
                                    </div>
                                </c:otherwise>
                            </c:choose>

                            <div class="card-body">
                                <div class="descripcion-evento mb-3 pr-md-5">
                                    <p>
                                        <strong>Descripción:</strong> 
                                        <c:out value="${evento.descripcion}" />
                                    </p>
                                </div>
                                
                                <div class="sigla-evento pr-md-5">
                                    <p>
                                        <strong>Sigla:</strong> 
                                        <c:out value="${evento.sigla}" />
                                    </p>
                                </div>
                                
                                <div class="fecha-alta-evento mb-3">
                                    <p>
                                        <strong>Fecha Alta:</strong> 
                                        <c:out value="${not empty fechaAlta ? fechaAlta : 'No disponible'}" />
                                    </p>
                                </div>
                                
                                <div class="categoria-evento mb-4">
                                    <c:if test="${not empty evento.categorias}">
                                        <p>
                                            <c:forEach var="cat" items="${evento.categorias}">
                                                <span class="badge bg-primary shadow-sm rounded-3 me-1 mb-1">
                                                    <c:out value="${cat.nombre}" />
                                                </span>
                                            </c:forEach>
                                        </p>
                                    </c:if>
                                </div>

                                <div class="titulo-edicion d-flex justify-content-between align-items-center mb-3">
                                    <h3>Ediciones del Evento</h3>
                                </div>

                                <div class="lista-ediciones">
                                    <div class="row row-cols-1 row-cols-md-2 g-4">
                                        <c:choose>
                                            <c:when test="${not empty ediciones}">
                                                <c:forEach var="edInfo" items="${ediciones}">
                                                    <div class="col">
                                                        <div class="card h-100 border-0 shadow-sm">
                                                            <c:choose>
                                                                <c:when test="${not empty edInfo.edicion.imagenUrl}">
                                                                    <div class="imagen-edicion" 
                                                                         style="height: 150px; background-image: url('<c:out value="${edInfo.edicion.imagenUrl}" />'); background-size: cover; background-position: center;">
                                                                    </div>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <div class="imagen-edicion" 
                                                                         style="height: 150px; background-color: #e9ecef; display: flex; justify-content: center;">
                                                                        <small class="text-muted">Sin imagen</small>
                                                                    </div>
                                                                </c:otherwise>
                                                            </c:choose>
                                                            
                                                            <div class="card-body">
                                                                <h4 class="card-title">
                                                                    <c:out value="${edInfo.edicion.nombre}" />
                                                                </h4>
                                                                
                                                                <p class="card-text small text-muted">
                                                                    <c:out value="${edInfo.fechaInicio}" /> al <c:out value="${edInfo.fechaFin}" />
                                                                </p>
                                                                
                                                                <div class="d-flex justify-content-end">
                                                                    <c:url var="urlEdicion" value="consultaEdicion">
                                                                        <c:param name="evento" value="${evento.nombre}" />
                                                                        <c:param name="edicion" value="${edInfo.edicion.nombre}" />
                                                                    </c:url>
                                                                    <a href="${urlEdicion}" 
                                                                       class="btn btn-sm btn-outline-primary px-3 py-1 rounded-3 shadow-sm">
                                                                        Ver detalle
                                                                    </a>
                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </c:forEach>
                                            </c:when>
                                            <c:otherwise>
                                                <div class="col-12">
                                                    <p>No hay ediciones para este evento.</p>
                                                </div>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </c:when>
        <c:otherwise>
            <div class="container my-5">
                <div class="alert alert-warning text-center rounded-3" role="alert">
                    <i class="bi bi-exclamation-triangle me-2"></i>
                    El evento solicitado no fue encontrado.
                </div>
            </div>
        </c:otherwise>
    </c:choose>

    <jsp:include page="/templates/footer.jsp" />

</body>
</html>