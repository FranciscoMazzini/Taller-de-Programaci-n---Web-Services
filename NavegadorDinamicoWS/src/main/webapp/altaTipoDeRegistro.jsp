<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html>

<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Alta Tipo de Registro</title>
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
                        <a href="${contextPath}/altaInstitucion"
                           class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaInstitucion') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                            Alta Institución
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
          <div class="row justify-content-center">
            <div class="col-lg-8">
              <div class="titulo-pagina mb-4 text-center">
                <h1 class="h2 mb-3">Alta de Tipo de Registro</h1>
                <p class="text-secondary mb-4">Ingrese los datos del tipo de registro</p>
              </div>
            </div>
            <div class="card border shadow-sm">
              <div class="card-body p-4">
                <c:if test="${not empty exito}">
                    <div class="alert alert-success" role="alert">
                        ${exito}
                    </div>
                </c:if>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger" role="alert">
                        ${error}
                    </div>
                </c:if>
                <form action="altaTipoDeRegistro" method="post">
                  <div class="mb-3">
                    <label for="edeventos" class="form-label">Ediciones de Eventos (seleccione una)</label>
                    <select class="form-select" name="ediciones">
                    <option value="">Seleccione una de las ediciones que usted organiza...</option>
                      <c:forEach var="e" items="${ediciones}">
                        <option value="${e}" ${edicionSeleccionada eq e ? 'selected' : ''}>${e}</option>
                      </c:forEach>
                    </select>
                  </div>
                  <div class="mb-3">
                    <label for="nombre" class="form-label">Nombre</label>
                    <input type="text" class="form-control" id="nombre" name="nombre"
                    placeholder="Ej.: General" value="${nombreIngresado}" required/>
                  </div>
                  <div class="mb-3">
                    <label for="desc" class="form-label">Descripción</label>
                    <textarea class="form-control" id="desc" name="desc" rows="4"
                      placeholder="Breve descripción del tipo de registro." required >${descripcionIngresada}</textarea>
                  </div>
                  
                  <div class="mb-3">
                    <label for="costo" class="form-label">Costo</label>
                    <div class="input-group">
                     <span class="input-group-text">$</span> <input type="number" class="form-control" id="costo"
                      name="costo" placeholder="0.0" step="0.1" min="0" value="${costoIngresado}" required/>
                      </div>
                  </div>
                  
                  <div class="mb-3">
                    <label for="cupo" class="form-label">Cupo</label>
                    <input type="number" class="form-control" id="cupo" name="cupo" 
                    placeholder="0" value="${cupoIngresado}" required />
                  </div>
                  <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary">Crear Tipo de Registro</button>
                    <button type="reset" class="btn btn-outline-secondary">Limpiar</button>
                  </div>
                </form>
              </div>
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