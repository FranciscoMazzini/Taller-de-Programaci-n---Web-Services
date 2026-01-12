<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login - EventosUy</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/main.css">
</head>

<body class="d-flex flex-column min-vh-100 bg-light">

  <%-- ===== HEADER COPIADO DIRECTAMENTE ===== --%>

  <c:set var="rutaActual" value="${requestScope['jakarta.servlet.forward.request_uri'] != null ? requestScope['jakarta.servlet.forward.request_uri'] : pageContext.request.requestURI}" />
  <c:set var="queryActual" value="${requestScope['jakarta.servlet.forward.query_string'] != null ? requestScope['jakarta.servlet.forward.query_string'] : pageContext.request.queryString}" />

  <c:set var="urlDeRetorno" value="${rutaActual}" />
  <c:if test="${not empty queryActual}">
      <c:set var="urlDeRetorno" value="${urlDeRetorno}?${queryActual}" />
  </c:if>

  <header class="py-2 bg-dark shadow-sm">
      <div class="container d-flex justify-content-between align-items-center">
          <a href="${pageContext.request.contextPath}/" class="logo fs-1 fw-bold text-decoration-none text-white">
              Eventos<span>Uy</span>
          </a>
      </div>
  </header>

  <%-- ===== FIN HEADER ===== --%>

  <div class="container my-5 mt-5 pt-4 bg-light">
    <div class="row justify-content-center">
      <div class="col-md-6 col-lg-4">
        <div class="card shadow-sm border-0 rounded-3">
          <div class="card-body">
            <h3 class="text-center mb-4">Iniciar Sesión</h3>

            <c:if test="${not empty requestScope.error}">
                <div class="alert alert-danger" role="alert">
                    <c:out value="${requestScope.error}"/>
                </div>
            </c:if>

            <form id="loginForm" action="login" method="post">
              <c:if test="${not empty param.urlDeRetorno}">
                <input type="hidden" name="urlDeRetorno" value="${param.urlDeRetorno}">
              </c:if>

              <div class="mb-3">
                <label for="usuario" class="form-label">Nickname o Correo</label>
                <input type="text" class="form-control" id="usuario" name="usuario" placeholder="Tu usuario o email">
              </div>

              <div class="mb-3">
                <label for="password" class="form-label">Contraseña</label>
                <input type="password" class="form-control" id="password" name="password" placeholder="********">
              </div>

              <button type="submit" class="btn btn-primary w-100">Ingresar</button>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="/templates/footerMovil.jsp" />

</body>
</html>
