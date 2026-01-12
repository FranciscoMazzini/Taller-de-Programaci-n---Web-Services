<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Lista de Usuarios - EventosUy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body>
    <jsp:include page="/templates/header.jsp" />

    <main class="container my-5">
        <h2 class="text-center mb-4">Usuarios del Sistema</h2>

        <div class="row justify-content-center g-3">
            <div class="col-lg-6 col-md-8 col-sm-10">
                <c:choose>
                    <c:when test="${not empty usuarios}">
                        <c:forEach var="usuario" items="${usuarios}">
                            <div class="card shadow-sm my-2 rounded-3 border-0">
                                <div class="card-body d-flex align-items-center justify-content-between">
                                    <div class="d-flex align-items-center gap-3">
                                        <c:choose>
                                            <c:when test="${not empty usuario.imagenUrl}">
                                                <img src="${usuario.imagenUrl}" alt="Perfil de ${usuario.nickname}"
                                                     width="60" height="60" class="rounded-circle" />
                                            </c:when>
                                            <c:otherwise>
                                                <img src="img/default-user.png" alt="Perfil genérico"
                                                     width="60" height="60" class="rounded-circle" />
                                            </c:otherwise>
                                        </c:choose>
                                        <div>
                                            <h5 class="mb-0"><c:out value="${usuario.nickname}"/></h5>
                                            <small class="text-muted"><c:out value="${usuario.email}"/></small>
                                        </div>
                                    </div>
                                    <div class="d-flex align-items-center gap-2">
                                        <a href="perfil?nickname=${usuario.nickname}" class="btn btn-primary btn-sm shadow-sm rounded-3 px-3 py-1">Ver perfil</a>

                                        <c:if test="${not empty sessionScope.usuario_logueado and usuario.nickname ne sessionScope.usuario_logueado.nickname}">
                                            <c:set var="esSeguido" value="${false}" />
                                            <c:if test="${not empty seguidosPorLogueado}">
                                                <c:forEach var="seguidoNick" items="${seguidosPorLogueado}">
                                                    <c:if test="${seguidoNick eq usuario.nickname}">
                                                        <c:set var="esSeguido" value="${true}" />
                                                    </c:if>
                                                </c:forEach>
                                            </c:if>

                                            <form action="seguirUsuario" method="POST" class="m-0">
                                                <input type="hidden" name="nicknameSeguido" value="${usuario.nickname}" />
                                                <input type="hidden" name="returnUrl" value="${pageContext.request.contextPath}/usuarios?pagina=${paginacion.paginaActual}&busqueda=${param.busqueda}" />
                                                <c:choose>
                                                    <c:when test="${esSeguido}">
                                                        <input type="hidden" name="accion" value="dejarDeSeguir" />
                                                        <button type="submit" class="btn btn-outline-danger btn-sm shadow-sm rounded-3 px-3 py-1">Dejar de seguir</button>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <input type="hidden" name="accion" value="seguir" />
                                                        <button type="submit" class="btn btn-success btn-sm shadow-sm rounded-3 px-3 py-1">Seguir</button>
                                                    </c:otherwise>
                                                </c:choose>
                                            </form>
                                        </c:if>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <p class="text-center">No hay usuarios para mostrar.</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <c:if test="${paginacion != null && paginacion.hayMultiplesPaginas()}">
            <jsp:include page="/templates/paginacion.jsp" />
        </c:if>
    </main>

    <jsp:include page="/templates/footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>