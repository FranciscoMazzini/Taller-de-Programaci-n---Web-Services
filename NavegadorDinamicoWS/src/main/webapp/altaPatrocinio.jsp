<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="es">

<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Alta de Patrocinio</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/main.css">
</head>

<body class="d-flex flex-column min-vh-100">
  <jsp:include page="/templates/header.jsp" />

  <main class="flex-grow-1">
    <c:set var="contextPath" value="${pageContext.request.contextPath}" />
    <c:set var="paginaActual" value="${pagePageContext.request.requestURI}" />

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
                         <a href="${contextPath}/altaTipoDeRegistro"
                           class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(paginaActual, 'altaTipoDeRegistro') ? 'bg-primary text-white' : 'bg-white text-dark'}">
                            Alta Tipo de Registro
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
                <h2>Alta de Patrocinio</h2>
                <p class="text-secondary mb-4">Ingrese datos del Patrocinio. </p>
              </div>
            </div>
          </div>
          <div class="card shadow-sm">
            <div class="card-body">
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

              <form action="altaPatrocinioServlet" method="post">
              	<div class="col-12 mb-3">
                  <label for="eventos" class="form-label">Eventos</label> 
                  <select class="form-select" id="evento" name="evento" onchange="this.form.submit()" required>
                  	<option value="">Seleccione un evento...</option>
                    <c:forEach var="ev" items="${eventos}">
                      <option value="${ev}" ${eventoSeleccionado eq ev ? 'selected' : ''}>${ev}</option>
                    </c:forEach>
                  </select>
                </div>
                <div class="col-12 mb-3">
                  <label for="ediciones" class="form-label">Ediciones de Evento</label> 
                  <select class="form-select" id="edicion" name="edicion" onchange="this.form.submit()" required>
                  	<option value="">Seleccione una edición...</option>
                    <c:forEach var="ed" items="${ediciones}">
                      <option value="${ed}" ${edicionSeleccionada eq ed ? 'selected' : ''}>${ed}</option>
                    </c:forEach>
                  </select>
                </div>
                
                <div class="col-12 mb-3">
				    <label for="tipoRegistro" class="form-label">Tipo de Registro</label>
				    <select class="form-select" id="tipoRegistro" name="tipoRegistro" required>
				      <option value="">Seleccione un tipo...</option>
                      <c:forEach var="tipo" items="${tiposRegistro}">
                        <option value="${tipo}" ${tipoRegistroSeleccionado eq tipo ? 'selected' : ''}>${tipo}</option>
                      </c:forEach>
				    </select>
				</div>
                
                <div class="col-12 mb-3">
                  <label for="institucion" class="form-label">Institución</label> 
                  <select class="form-select" id="institucion" name="institucion" required>
                  	<option value="">Seleccione una institución...</option>
                    <c:forEach var="inst" items="${instituciones}">
                      <option value="${inst}" ${institucionSeleccionada eq inst ? 'selected' : ''}>${inst}</option>
                    </c:forEach>
                  </select>
                </div>

                <div class="col-12">
                  <label for="aporte" class="form-label">Aporte económico</label>
                  <div class="input-group">
                    <span class="input-group-text">$</span>
                    	 <input type="number" class="form-control" id="aporte" name="aporte" placeholder="0.0" step="0.1" min="0" value="${aporteIngresado}" required />
                  </div>
                </div>

                <div class="mb-3">
                  <label for="cantidadregistros" class="form-label">Cantidad de registros gratuitos </label>
                  	<input type="number" class="form-control" id="cantidadregistros" name="cantidadregistros" min="1" placeholder="0" value="${cantidadIngresada}" required />
                </div>

                <div class="mb-3">
                  <label for="codigo" class="form-label">Código para el patrocinio </label>
                  <input type="text" class="form-control" id="codigo" name="codigo" placeholder="Ej.: TECHUDELAR" value="${codigoIngresado}" required />
                </div>

                <div class="row g-3">
                  <div class="col-sm-6">
                    <label for="nivelPatrocinio" class="form-label">Nivel de patrocinio</label>
                    <select class="form-select" id="nivelPatrocinio" name="nivelPatrocinio" required>
						<option value="">Seleccione un nivel...</option>
						<option value="Platino" ${nivelSeleccionado eq 'Platino' ? 'selected' : ''}>Platino</option>
						<option value="Oro" ${nivelSeleccionado eq 'Oro' ? 'selected' : ''}>Oro</option>
						<option value="Plata" ${nivelSeleccionado eq 'Plata' ? 'selected' : ''}>Plata</option>
						<option value="Bronce" ${nivelSeleccionado eq 'Bronce' ? 'selected' : ''}>Bronce</option>
					</select>
                  </div>
                </div>

                <div class="d-flex gap-2 mt-3">
                	<input type="hidden" name="accion" id="accion" value="actualizar">
                  	<button type="submit" onclick="document.getElementById('accion').value='confirmar'" class="btn btn-primary">Crear Patrocinio</button>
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