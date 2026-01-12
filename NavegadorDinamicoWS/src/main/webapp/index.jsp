<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EventosUy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">

    <jsp:include page="/templates/header.jsp" />

    <main class="flex-grow-1">
        <div class="container my-5">
            <div class="row gx-5">
                <div class="col-md-3 mb-4 mb-md-0">
                    <div class="row">
                        <jsp:include page="/templates/barraLateralCategorias.jsp" />
                    </div>
                    <div class="row mt-3">
                        <a href="usuarios" class="btn btn-outline-primary rounded-3 shadow-sm">
                            Usuarios
                        </a>
                    </div>
                </div>
                
                <div class="col-md-9">
                    <div class="titulo-pagina mb-3 text-center">
                        <h2>Eventos destacados</h2>
                    </div>
                    
                    <jsp:include page="/templates/selectorOrdenamiento.jsp" />
                    
                    <div class="row g-4">
                        <c:choose>
                            <c:when test="${not empty eventos}">
                                <c:forEach var="evento" items="${eventos}">
                                    <div class="col-md-6">
                                        <div class="card evento-card h-100 shadow-sm border-0 rounded-3 transition-all">
                                            <c:choose>
                                                <c:when test="${not empty evento.imagenUrl}">
                                                    <div class="imagen-evento card-img-top" 
                                                         style="height: 200px; background-image: url('${evento.imagenUrl}'); background-size: cover; background-position: center;">
                                                    </div>
                                                </c:when>
                                                <c:otherwise>
                                                    <div class="imagen-evento card-img-top d-flex align-items-center justify-content-center" 
                                                         style="height: 200px; background-color: #e9ecef;">
                                                        <span class="text-muted">Imagen no disponible</span>
                                                    </div>
                                                </c:otherwise>
                                            </c:choose>
                                            
                                            <div class="card-body">
                                                <h3 class="card-title">${evento.nombre}</h3>
                                                <c:if test="${not empty evento.tipo}">
                                                    <h6 class="card-subtitle mb-2 text-muted" style="font-size: 0.8rem;">${evento.tipo}</h6>
                                                </c:if>

                                                <p class="card-text descripcion">${evento.descripcion}</p>
                                                
                                                <a href="${evento.link}" class="stretched-link"></a>
                                                
                                                <c:if test="${not empty evento.categorias}">
                                                    <div class="mt-2">
                                                        <c:forEach var="cat" items="${evento.categorias}">
                                                            <span class="tag-categoria badge bg-primary shadow-sm rounded-3 me-1 mb-1">
                                                                ${cat.nombre}
                                                            </span>
                                                        </c:forEach>
                                                    </div>
                                                </c:if>
                                            </div>
                                        </div>
                                    </div>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <div class="col-12">
                                    <div class="alert alert-info text-center rounded-3" role="alert">
                                        <i class="bi bi-info-circle me-2"></i>
                                        No hay eventos que mostrar con los filtros seleccionados.
                                    </div>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                    
                    <c:if test="${not empty paginacion && paginacion.hayMultiplesPaginas()}">
                        <jsp:include page="/templates/paginacion.jsp" />
                    </c:if>
                </div>
            </div>
        </div>
    </main>

    <jsp:include page="/templates/footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="js/eventos.js"></script>
</body>
</html>