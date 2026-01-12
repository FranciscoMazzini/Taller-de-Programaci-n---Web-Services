<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div class="categorias bg-light p-3 rounded-3 shadow-sm text-center">
    <h3>Categorías</h3>
    <div class="d-flex flex-column gap-2">
        <c:choose>
            <c:when test="${not empty applicationScope.categorias}">
                <c:forEach var="cat" items="${applicationScope.categorias}">
                    <c:set var="categoriaActual" value="${not empty param.categoria ? param.categoria : categoriaSeleccionada}" />
                    <c:set var="seleccionada" value="${fn:toLowerCase(cat) eq fn:toLowerCase(categoriaActual)}" />

                    <c:url var="link" value="/Home">
                        <c:if test="${!seleccionada}">
                            <c:param name="categoria" value="${cat}" />
                        </c:if>
                        <c:if test="${not empty param.busqueda}">
                            <c:param name="busqueda" value="${param.busqueda}" />
                        </c:if>
                    </c:url>

                    <a href="${link}"
                       class="categoria px-3 py-2 rounded-3 border-0 shadow-sm mt-1 text-decoration-none 
                              ${seleccionada ? 'bg-primary text-white' : 'bg-white text-dark'}">
                        <c:out value="${cat}" />
                    </a>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <p class="text-muted small">No hay categorías para mostrar.</p>
            </c:otherwise>
        </c:choose>
    </div>
</div>