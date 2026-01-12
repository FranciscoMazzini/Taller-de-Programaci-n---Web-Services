<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<c:set var="rutaActual" value="${requestScope['jakarta.servlet.forward.request_uri'] != null ? requestScope['jakarta.servlet.forward.request_uri'] : pageContext.request.requestURI}" />
<c:set var="queryActual" value="${requestScope['jakarta.servlet.forward.query_string'] != null ? requestScope['jakarta.servlet.forward.query_string'] : pageContext.request.queryString}" />

<c:set var="urlDeRetorno" value="${rutaActual}" />
<c:if test="${not empty queryActual}">
    <c:set var="urlDeRetorno" value="${urlDeRetorno}?${queryActual}" />
</c:if>

<c:set var="servletPath" value="${pageContext.request.servletPath}" />
<c:choose>
    <c:when test="${fn:contains(servletPath, 'listarUsuarios')}">
        <c:set var="formAction" value="${pageContext.request.contextPath}/usuarios" />
    </c:when>
    <c:otherwise>
        <c:set var="formAction" value="${pageContext.request.contextPath}/Home" />
    </c:otherwise>
</c:choose>

<style>
    .perfil-link {
        transition: all 0.2s ease;
    }
    
    .perfil-link:hover {
        opacity: 1;
    }
    
    .perfil-link:hover .rounded-circle {
        box-shadow: 0 0 0 4px rgba(13, 110, 253, 1);
        transform: scale(1.05);
    }
    
    .perfil-link:hover span {
        color: #0d6efd !important;
    }
</style>

<style>
	.btn-outline-primary.custom-outline {
		background-color: #fff !important; /* Fondo blanco en estado normal */
		color: #0d6efd !important; /* Color del texto igual al borde */
	}

	.btn-outline-primary.custom-outline:hover {
		background-color: #0d6efd !important; /* Fondo azul al hacer hover */
		color: #fff !important; /* Texto blanco al hacer hover */
	}
</style>

<header class="py-2 bg-dark shadow-sm">
    <div class="container d-flex justify-content-between align-items-center">
        <a href="${pageContext.request.contextPath}/" class="logo fs-3 fw-bold text-decoration-none text-white">
            Eventos<span>Uy</span>
        </a>
        <div class="barra-navegacion w-50">
            <form method="get" action="${formAction}">
                <div class="input-group">
                    <input type="text" name="busqueda" class="form-control shadow-sm rounded-3 border-0  px-3 py-1"
                        placeholder="Buscar..."
                        value="${param.busqueda}">
                </div>
            </form>
        </div>
        <div class="acciones-usuario d-flex gap-3 align-items-center">
            <c:choose>
                <c:when test="${not empty sessionScope.usuario_logueado}">
                   <a href="perfil" class="perfil-link d-flex align-items-center gap-2 text-decoration-none">
                        <c:choose>
                            <c:when test="${not empty sessionScope.usuario_logueado.imagenUrl}">
                                <img src="${sessionScope.usuario_logueado.imagenUrl}" 
                                     alt="Perfil de ${sessionScope.usuario_logueado.nickname}" 
                                     width="40" 
                                     height="40" 
                                     class="rounded-circle shadow" 
                                     style="cursor: pointer; object-fit: cover; transition: all 0.2s ease;" />
                            </c:when>
                            <c:otherwise>
                                <img src="img/default-user.png" 
                                     alt="Perfil genérico" 
                                     width="40" 
                                     height="40" 
                                     class="rounded-circle shadow" 
                                     style="cursor: pointer; object-fit: cover; transition: all 0.2s ease;" />
                            </c:otherwise>
                        </c:choose>
                        <span class="text-white shadow borders-0 rounded-3 px-3 py-1" style="cursor: pointer;">
                            Hola, <c:out value="${sessionScope.usuario_logueado.nickname}" />
                        </span>
                    </a>
                    <c:url var="logoutUrl" value="logout">
                        <c:param name="urlDeRetorno" value="${urlDeRetorno}" />
                    </c:url>
                    <a href="${logoutUrl}" 
                       class="text-white bg-primary shadow borders-0 rounded-3 px-3 py-1 text-decoration-none d-inline-block" 
                       style="cursor: pointer;">
                        Cerrar Sesión
                    </a>
                </c:when>
                <c:otherwise>
                    <c:url var="loginUrl" value="/login.jsp">
                        <c:param name="urlDeRetorno" value="${urlDeRetorno}" />
                    </c:url>
                    <a href="${loginUrl}" class="btn btn-outline-primary custom-outline shadow border-0 rounded-3 px-3 py-1">Iniciar Sesión</a>
                    <a href="<c:url value='/registro'/>" class="btn btn-primary shadow border-0 rounded-3 px-3 py-1">Registrarse</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</header>