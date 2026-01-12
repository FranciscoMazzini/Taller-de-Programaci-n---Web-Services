<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

<header class="py-3 bg-dark shadow">
    <div class="container d-flex justify-content-between align-items-center">

        <!-- DROPDOWN IZQUIERDA -->
		<div class="dropdown me-auto">
			<button class="btn p-0 dropdown-toggle" type="button"
				data-bs-toggle="dropdown">
				<span class="bar"></span> <span class="bar"></span> <span
					class="bar"></span>
			</button>

			<ul class="dropdown-menu rounded-3 border-0 shadow">
				<li><a class="dropdown-item"
					href="${pageContext.request.contextPath}/consultaEdicionHamb">Consulta Edición</a></li>
				<li><a class="dropdown-item"
					href="${pageContext.request.contextPath}/consultaRegistro">Consulta Registro</a></li>
				<li><a class="dropdown-item"
					href="${pageContext.request.contextPath}/">Cerrar Sesión</a></li>
			</ul>
		</div>


		<!-- TÍTULO CENTRADO -->
        <div class="mx-auto text-center">
            <a href="${pageContext.request.contextPath}/indexMovil" class="logo fs-2 fw-bold text-decoration-none text-white">
                Eventos<span>Uy</span>
            </a>
        </div>

        <!-- ACCIONES USUARIO DERECHA -->
        <div class="acciones-usuario d-flex gap-3 align-items-center ms-auto">
            <c:if test="${not empty sessionScope.usuario_logueado}">
                <a class="perfil-link d-flex align-items-center gap-2 text-decoration-none">
                    <c:choose>
                        <c:when test="${not empty sessionScope.usuario_logueado.imagenUrl}">
                            <%-- Si tiene imagen definida y no vacía --%>
                            <img src="${sessionScope.usuario_logueado.imagenUrl}"
                                alt="Perfil de ${sessionScope.usuario_logueado.nickname}"
                                width="45" height="45" class="rounded-circle shadow"
                                style="cursor: pointer; object-fit: cover; transition: all 0.2s ease;" />
                        </c:when>
                        <c:otherwise>
                            <%-- Si no tiene imagen definida --%>
                            <img src="img/default-user.png" alt="Perfil genérico" width="40"
                                height="40" class="rounded-circle shadow"
                                style="cursor: pointer; object-fit: cover; transition: all 0.2s ease;" />
                        </c:otherwise>
                    </c:choose>
                </a>
            </c:if>
        </div>
    </div>
</header>