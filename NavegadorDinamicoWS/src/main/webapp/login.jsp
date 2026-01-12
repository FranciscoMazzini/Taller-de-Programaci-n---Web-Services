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
<body class="d-flex flex-column min-vh-100">
  
  <jsp:include page="/templates/header.jsp" />

  <div class="container my-5">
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
            <div class="text-center mt-3">
              <p class="mb-0">¿No tienes cuenta? <a href="<c:url value='/registro'/>">Regístrate</a></p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="/templates/footer.jsp" />