<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Eventos por Categoría</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body>

<jsp:include page="/templates/header.jsp" />

 <main class="flex-grow-1">
    <div class="container my-5">
        <div class="row gx-5">
            <div class="col-md-3 mb-md-0">
                <div class="row">
                    <jsp:include page="/templates/barraLateralCategorias.jsp" />
                </div>
                <div class="row mt-3">
                    <a href="<c:url value='/usuarios'/>" class="btn btn-outline-primary shadow-sm">Usuarios</a>
                </div>
            </div>

            <div class="col-md-9">
                <h3>Eventos de la categoría: <c:out value="${categoriaSeleccionada}" /></h3>
                <hr>

                <c:choose>
                    <c:when test="${not empty eventos}">
                        <div class="row g-4">
                            <c:forEach var="evento" items="${eventos}">
                                <div class="col-md-6">
                                    <div class="card h-100 shadow-sm border-0 position-relative">
                                        <c:choose>
                                            <c:when test="${not empty evento.imagenUrl}">
                                                <div class="imagen-evento card-img-top" style="height: 200px; background-image: url('${evento.imagenUrl}'); background-size: cover; background-position: center;">
                                                </div>
                                            </c:when>
                                            <c:otherwise>
                                                <div class="imagen-evento card-img-top" style="height: 200px; background-color: #e9ecef; display: flex; align-items: center; justify-content: center; color: #6c757d;">
                                                    Imagen no disponible
                                                </div>
                                            </c:otherwise>
                                        </c:choose>
                                        <div class="card-body">
                                            <h5 class="card-title"><c:out value="${evento.nombre}" /></h5>
                                            <p class="card-text descripcion"><c:out value="${evento.descripcion}" /></p>
                                            <div class="mt-2">
                                                <c:if test="${not empty evento.categorias}">
                                                    <c:forEach var="cat" items="${evento.categorias}">
                                                        <span class="badge bg-primary me-1"><c:out value="${cat.nombre}" /></span>
                                                    </c:forEach>
                                                </c:if>
                                            </div>
                                        </div>
                                        <c:url var="detalleUrl" value="/detalle">
                                            <c:param name="evento" value="${evento.nombre}" />
                                        </c:url>
                                        <a href="${detalleUrl}" class="stretched-link"></a>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="alert alert-danger mt-3" role="alert">
                            No se encontraron eventos para esta categoría.
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</main>

<jsp:include page="/templates/footer.jsp" />