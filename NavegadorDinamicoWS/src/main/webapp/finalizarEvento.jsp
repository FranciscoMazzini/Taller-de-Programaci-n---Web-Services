<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Finalizar Evento</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/main.css">
</head>
<body class="d-flex flex-column min-vh-100">
  <jsp:include page="/templates/header.jsp" />

  <main class="flex-grow-1">
    <c:set var="paginaActual" value="${pageContext.request.requestURI}" />
    <c:set var="contextPath" value="${pageContext.request.contextPath}" />

  <div class="container my-5">
    <div class="row g-4">
      <div class="col-lg-3">
        <div class="card bg-light shadow-sm rounded-3 sticky-top" style="top: 20px;">
          <div class="card-body text-center">
            <h3 class="h5 mb-3">Altas</h3>
            <div class="d-flex flex-column gap-2">
              <a href="${contextPath}/altaEventoServlet"
                 class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaEventoServlet') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                 Alta Evento
             </a>
             <a href="${contextPath}/altaEdicionEventoServlet"
                 class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaEdicionEventoServlet') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                 Alta Edición de Evento
            </a>
             <a href="${contextPath}/altaInstitucion"
	             class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaInstitucion') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                 Alta Instución
             </a>
             <a href="${contextPath}/altaTipoDeRegistro"
                 class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaTipoDeRegistro') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                 Alta Tipo de Registro
             </a>
             <a href="${contextPath}/altaPatrocinioServlet"
                 class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaPatrocinioServlet') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                 Alta Patrocinio
             </a>
            </div>
          </div>
        </div>
      </div>

      <div class="col">
        <div class="form-wrapper mx-auto">
          <div class="titulo-pagina mb-4 text-center">
            <h2>Finalizar Evento</h2>
            <p class="text-secondary">Seleccione un evento activo para finalizarlo.</p>
          </div>

          <div class="card shadow-sm border-0 rounded-3">
            <div class="card-body">
              <c:if test="${not empty exito}">
                <div class="alert alert-success">${exito}</div>
              </c:if>
              <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
              </c:if>

              <form action="finalizarEventoServlet" method="post">
                <div class="mb-3">
                  <label for="evento" class="form-label">Evento</label>
                  <select class="form-select" id="evento" name="evento" required>
                    <option value="">Seleccione un evento...</option>
                    <c:forEach var="e" items="${eventos}">
                        <option value="${e}" ${e eq eventoSeleccionado ? 'selected' : ''}>${e}</option>
                    </c:forEach>
                  </select>
                </div>
                <div class="d-flex gap-2">
                  <button type="submit" class="btn btn-danger">Finalizar Evento</button>
                  <button type="reset" class="btn btn-outline-secondary">Limpiar</button>
                </div>
              </form>
            </div>
          </div>

        </div>
      </div>
    </div>
  </div>
  </main>

  <jsp:include page="/templates/footer.jsp" />
</body>
</html>