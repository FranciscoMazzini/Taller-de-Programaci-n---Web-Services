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
<body class="d-flex flex-column min-vh-100">

<jsp:include page="/templates/headerMovil.jsp" />

<c:if test="${not empty error}">
    <div class="container mt-3">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <strong>Error:</strong> <c:out value="${error}" />
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </div>
</c:if>

<main class="flex-grow-1">
    <div class="container my-5">
        <div class="row gx-5">
            <div class="col-md-9">
                <div class="titulo-pagina mb-4 text-center">
                    <h2>Consulta de Evento</h2>
                </div>
                
                <div class="card shadow-sm border-0 rounded-3 mb-5">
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
                        <div class="descripcion-evento mb-3">
                            <p>
                                <strong>Descripción:</strong> 
                                <c:out value="${evento.descripcion}" />
                            </p>
                        </div>
                        
                        <div class="sigla-evento mb-3">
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
                                    <strong>Categorías:</strong><br>
                                    <c:forEach var="cat" items="${evento.categorias}">
                                        <span class="badge bg-primary shadow-sm rounded-3 me-1 mb-1">
                                            <c:out value="${cat.nombre}" />
                                        </span>
                                    </c:forEach>
                                </p>
                            </c:if>
                        </div>
                    </div>
                </div>
                
                <div class="titulo-pagina mb-4 text-center">
                    <h2>Ediciones del Evento</h2>
                </div>
                
                <div class="card shadow-sm border-0 rounded-3 mb-5">
                    <div class="card-body">
                        <div class="lista-ediciones">
                            <div class="row row-cols-1 row-cols-md-2 g-4">
                                <c:choose>
                                    <c:when test="${not empty ediciones}">
                                        <c:forEach var="edicion" items="${ediciones}">
                                            <div class="col">
                                                <div class="card evento-card h-100 shadow-sm border-0 rounded-3">
                                                    <c:choose>
                                                        <c:when test="${not empty edicion.imagenUrl}">
                                                            <div class="imagen-evento card-img-top" 
                                                                 style="height: 200px; background-image: url('${edicion.imagenUrl}'); background-size: cover; background-position: center;">
                                                            </div>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <div class="imagen-evento card-img-top" 
                                                                 style="height: 200px; background-color: #e9ecef; display: flex; align-items: center; justify-content: center;">
                                                                <span class="text-muted">Imagen no disponible</span>
                                                            </div>
                                                        </c:otherwise>
                                                    </c:choose>
                                                    <div class="card-body">
                                                        <h3 class="card-title">${edicion.nombre}</h3>
                                                        <c:url var="edicionUrl" value="consultaEdicion">
                                                            <c:param name="evento" value="${evento.nombre}" />
                                                            <c:param name="edicion" value="${edicion.nombre}" />
                                                        </c:url>
                                                        <a href="${edicionUrl}" class="stretched-link"></a>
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
                
                <c:if test="${not empty paginacion && paginacion.hayMultiplesPaginas()}">
                    <jsp:include page="/templates/paginacion.jsp" />
                </c:if>
                
            </div>
        </div>
    </div>
</main>

<jsp:include page="/templates/footerMovil.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
