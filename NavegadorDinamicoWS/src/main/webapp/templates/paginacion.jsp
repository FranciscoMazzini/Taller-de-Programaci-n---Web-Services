<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<c:if test="${not empty paginacion && paginacion.hayMultiplesPaginas()}">
    <div class="d-flex justify-content-center mt-5">
        <div class="btn-group btn-group-sm shadow-sm rounded-3 paginacion-controles" 
             role="group" aria-label="Controles de paginación">
            
            <a href="${urlAnterior}"
               class="btn btn-light rounded-3 d-flex align-items-center justify-content-center 
                      ${!paginacion.hayAnterior() ? 'disabled' : ''}"
               style="min-width: 2rem;"
               <c:if test="${!paginacion.hayAnterior()}">tabindex="-1"</c:if>>
                <span class="fs-5 lh-1">&lsaquo;</span>
            </a>

            <div class="btn-group btn-light" role="group">
                <button type="button" class="btn btn-light" data-bs-toggle="dropdown">
                    ${paginacion.paginaActual}
                </button>
                <ul class="dropdown-menu" style="max-height: 300px; overflow-y: auto;">
                    <c:forEach var="i" begin="1" end="${paginacion.totalPaginas}">
                        <c:set var="separator" value="${fn:contains(baseUrlPaginacion, '?') ? '&' : '?'}" />
                        <c:set var="urlPagina" value="${baseUrlPaginacion}${separator}pagina=${i}" />
                        <li>
                            <a class="dropdown-item ${i == paginacion.paginaActual ? 'active' : ''}"
                               href="${urlPagina}">
                                ${i}
                            </a>
                        </li>
                    </c:forEach>
                </ul>
            </div>

            <a href="${urlSiguiente}"
               class="btn btn-light rounded-3 d-flex align-items-center justify-content-center 
                      ${!paginacion.haySiguiente() ? 'disabled' : ''}"
               style="min-width: 2rem;"
               <c:if test="${!paginacion.haySiguiente()}">tabindex="-1"</c:if>>
                <span class="fs-5 lh-1">&rsaquo;</span>
            </a>
        </div>
    </div>
</c:if>
