<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="usuario" value="${requestScope.usuario}" />
<c:set var="returnUrl" value="${not empty param.returnUrl ? param.returnUrl : 'perfil'}" />

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Modificar Perfil - EventosUy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">

<jsp:include page="/templates/header.jsp" />

<main class="container my-5">
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="titulo-pagina mb-4 text-center">
                <h2>Modificar Datos del Perfil</h2>
                <p class="text-secondary">Actualice su información personal y de la cuenta.</p>
            </div>

            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>
                    <c:if test="${not empty exito}">
                        <div class="alert alert-success">${exito}</div>
                    </c:if>

                    <c:choose>
                        <c:when test="${not empty usuario}">
                            <form action="modificarPerfil" method="post" enctype="multipart/form-data">
                                <div class="mb-3">
                                    <label class="form-label">Nickname</label>
                                    <input type="text" class="form-control" value="${usuario.nickname}" disabled readonly>
                                </div>
                                <div class="mb-3">
                                    <label class="form-label">Email</label>
                                    <input type="email" class="form-control" value="${usuario.email}" disabled readonly>
                                </div>
                                <hr class="my-4">

                                <div class="mb-3">
                                    <label for="nombre" class="form-label">Nombre</label>
                                    <input type="text" class="form-control" id="nombre" name="nombre" value="${usuario.nombre}">
                                </div>

                                <c:if test="${usuario['class'].simpleName eq 'DtAsistente'}">
                                    <div class="mb-3">
                                        <label for="apellido" class="form-label">Apellido</label>
                                        <input type="text" class="form-control" id="apellido" name="apellido" value="${usuario.apellido}">
                                    </div>
                                    <div class="mb-3">
                                        <label for="fechaNac" class="form-label">Fecha de Nacimiento</label>
                                        <input type="date" class="form-control" id="fechaNac" name="fechaNac" value="${usuario.fechaNac}">
                                    </div>
                                </c:if>

                                <c:if test="${usuario['class'].simpleName eq 'DtOrganizador'}">
                                    <div class="mb-3">
                                        <label for="descripcion" class="form-label">Descripción</label>
                                        <textarea class="form-control" id="descripcion" name="descripcion" rows="3">${usuario.descripcion}</textarea>
                                    </div>
                                    <div class="mb-3">
                                        <label for="linkWeb" class="form-label">Sitio Web</label>
                                        <input type="url" class="form-control" id="linkWeb" name="linkWeb" value="${usuario.linkWeb}">
                                    </div>
                                </c:if>

                                <div class="mb-3">
                                    <label for="imagen" class="form-label">Cambiar Imagen</label>
                                    <input class="form-control" type="file" id="imagen" name="imagen" accept="image/*">
                                </div>
                                <hr class="my-4">

                                <h5 class="mb-3">Cambiar Contraseña</h5>
                                <div class="mb-3">
                                    <label for="password_actual" class="form-label">Contraseña Actual</label>
                                    <input type="password" class="form-control" id="password_actual" name="password_actual">
                                </div>
                                <div class="mb-3">
                                    <label for="password_nueva" class="form-label">Nueva Contraseña</label>
                                    <input type="password" class="form-control" id="password_nueva" name="password_nueva">
                                </div>
                                <div class="mb-3">
                                    <label for="password_confirmar" class="form-label">Confirmar Nueva Contraseña</label>
                                    <input type="password" class="form-control" id="password_confirmar" name="password_confirmar">
                                </div>

                                <div class="d-flex gap-2 mt-4">
                                    <button type="submit" class="btn btn-primary">Guardar Cambios</button>
                                    <c:url var="cancelUrl" value="${returnUrl}">
                                        <c:param name="nickname" value="${usuario.nickname}" />
                                    </c:url>
                                    <a href="${cancelUrl}" class="btn btn-outline-secondary">Cancelar</a>
                                </div>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <div class="alert alert-info">No hay usuario logueado. Por favor, inicie sesión.</div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</main>

<jsp:include page="/templates/footer.jsp" />
</body>
</html>