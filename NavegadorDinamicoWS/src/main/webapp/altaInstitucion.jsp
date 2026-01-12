<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!doctype html>
<html>

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Alta de Institución</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/main.css">
</head>

<body class="d-flex flex-column min-vh-100">
  <jsp:include page="/templates/header.jsp" />
  
  <main class="flex-grow-1">
    <c:set var="contextPath" value="${pageContext.request.contextPath}" />
    <c:set var="paginaActual" value="${pageContext.request.requestURI}" />

<div class="container my-5">
    <div class="row g-4">
        <div class="col-lg-3">
            <div class="card bg-light shadow-sm rounded-3 sticky-top"  style="top: 20px;">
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

      <div class="col-lg-9">
        <div class="form-wrapper mx-auto">
           <div class="titulo-pagina mb-4 text-center">
                <h2>Alta Institución</h2>
                <p class="text-secondary mb-4 text-center">Ingrese los datos de la institución</p>
              </div>
            <div class="card border shadow-sm">
              <div class="card-body p-4">

                <c:if test="${not empty exito}">
                    <div class="alert alert-success" role="alert">${exito}</div>
                </c:if>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger" role="alert">${error}</div>
                </c:if>

                <form action="altaInstitucion" method="post" novalidate>
                  <div class="mb-3">
                    <label for="nombre" class="form-label">Nombre</label>
                    <input type="text" class="form-control" id="nombre" name="nombre"
                    placeholder="Ej.: Facultad de Ingeniería"/>
                  </div>
                  <div class="mb-3">
                    <label for="descripcion" class="form-label">Descripción</label>
                    <textarea class="form-control" id="descripcion" name="descripcion" rows="4"
                      placeholder="Breve descripcion de la institución."></textarea>
                  </div>
                  <div class="mb-3">
                    <label for="sitioWeb" class="form-label">Sitio web</label>
                    <input type="url" class="form-control" id="sitioWeb" name="sitioWeb"
                    placeholder=" Ej.: https://www.fing.edu.uy"/>
                  </div>
                  <div class="mb-3">
                    <label for="imagen" class="form-label">Agregar imagen (opcional)</label>
                    <input class="form-control" type="file" id="imagen" name="imagen"
                      accept="image/*" />
                  </div>
                  <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary">Crear Institución</button>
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