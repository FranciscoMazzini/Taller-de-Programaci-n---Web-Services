<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="d-flex justify-content-end align-items-center mb-4 flex-wrap gap-2">
    <div class="d-flex align-items-center gap-2">
        <label for="ordenEvento" class="mb-0 text-nowrap small fw-semibold">
            Ordenar por:
        </label>
        <select id="ordenEvento" 
                class="form-select form-select-sm shadow-sm" 
                style="min-width: 160px; cursor: pointer;">
            <c:forEach var="opcion" items="${opcionesOrden}">
                <option value="${opcion.key}" 
                        ${ordenActual.codigo eq opcion.key ? 'selected' : ''}>
                    ${opcion.value}
                </option>
            </c:forEach>
        </select>
    </div>
</div>

<script>
(function() {
    'use strict';
    
    const selectOrden = document.getElementById('ordenEvento');
    
    if (!selectOrden) return;
    
    selectOrden.addEventListener('change', function() {
        const url = new URL(window.location.href);
        const nuevoOrden = this.value;
        
        if (nuevoOrden && nuevoOrden !== 'default')
            url.searchParams.set('orden', nuevoOrden);
        else
            url.searchParams.delete('orden');
        
        url.searchParams.delete('pagina');
        
        window.location.href = url.toString();
    });
    
    selectOrden.addEventListener('mouseenter', function() {
        this.style.borderColor = '#0d6efd';
    });
    
    selectOrden.addEventListener('mouseleave', function() {
        this.style.borderColor = '';
    });
})();
</script>