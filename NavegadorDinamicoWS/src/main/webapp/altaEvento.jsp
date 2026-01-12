<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">

<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Alta de Evento</title>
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
                        <a href="${contextPath}/altaEdicionEventoServlet"
                           class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaEdicionEventoServlet') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                            Alta Edición Evento
                        </a>
                        <a href="${contextPath}/altaInstitucion"
                           class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaInstitucion') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                            Alta Institución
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
          <div class="row justify-content-center">
            <div class="col-lg-8">
              <div class="titulo-pagina mb-4 text-center">
                <h2>Alta de Evento</h2>
                <p class="text-secondary mb-4 text-center">Ingrese los datos del evento.</p>
              </div>
            </div>
          </div>
          <div class="card shadow-sm">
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
              <form action="altaEventoServlet" method="post" enctype="multipart/form-data">
                <div class="mb-3">
                  <label for="nombre" class="form-label">Nombre</label>
                  <input type="text" class="form-control" id="nombre" name="nombre"
                    placeholder="Ej.: Tech Conference" value="${nombreIngresado}" required />
                </div>
                
                <div class="mb-3">
                  <label for="sigla" class="form-label">Sigla</label>
                  <input type="text" class="form-control" id="sigla" name="sigla"
                    placeholder="Ej.: TECHCONF" value="${siglaIngresada}" required />
                </div>

                <div class="mb-3">
                  <label for="desc" class="form-label">Descripción</label>
                  <textarea class="form-control" id="desc" name="desc" rows="4"
                    placeholder="Breve descripción del evento." required >${descIngresada}</textarea>
                </div>

                <div class="mb-3 mt-3">
                  <label for="categorias" class="form-label">Seleccione categoría(s)</label>
                  <select id="categorias" name="categorias" class="form-select" size="5" multiple>
                    <c:forEach var="c" items="${categorias}">
                        <option value="${c}">${c}</option>
                    </c:forEach>
                  </select>
                  <div class="form-text">Mantenga presionada Ctrl (o Cmd en Mac) para seleccionar varias.</div>
                </div>

                <div class="mb-3">
                  <label for="imgEvento" class="form-label">Agregar imagen (opcional)</label>
                  <input class="form-control" type="file" id="imgEvento" name="imgEvento" accept="image/*" />
                </div>

                <div class="d-flex gap-2">
                  <button type="submit" class="btn btn-primary">Crear evento</button>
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