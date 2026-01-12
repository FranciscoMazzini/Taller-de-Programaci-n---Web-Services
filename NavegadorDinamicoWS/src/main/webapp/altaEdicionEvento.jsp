<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html>

<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <title>Alta Edición de Evento</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/main.css">
</head>

<body class="d-flex flex-column min-vh-100">
    <jsp:include page="/templates/header.jsp" />

    <main class="flex-grow-1">
<div class="container my-5">
    <div class="row g-4">
        <div class="col-lg-3">
            <div class="card bg-light shadow-sm rounded-3 sticky-top"  style="top: 20px;">
                <div class="card-body text-center">
                    <h3 class="h5 mb-3">Altas</h3>
                    <div class="d-flex flex-column gap-2">
						<a href="${pageContext.request.contextPath}/altaEventoServlet"
						   class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(pageContext.request.requestURI, 'altaEventoServlet') ? 'bg-primary text-white' : 'bg-white text-dark'}">
						    Alta Evento
						</a>
						<a href="${pageContext.request.contextPath}/altaInstitucion"
						   class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(pageContext.request.requestURI, 'altaInstitucion') ? 'bg-primary text-white' : 'bg-white text-dark'}">
						    Alta Instución
						</a>
						<a href="${pageContext.request.contextPath}/altaTipoDeRegistro"
						   class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(pageContext.request.requestURI, 'altaTipoDeRegistro') ? 'bg-primary text-white' : 'bg-white text-dark'}">
						    Alta Tipo de Registro
						</a>
						<a href="${pageContext.request.contextPath}/altaPatrocinioServlet"
						   class="categoria px-3 py-2 rounded-3 border-0 shadow-sm text-decoration-none ${fn:endsWith(pageContext.request.requestURI, 'altaPatrocinioServlet') ? 'bg-primary text-white' : 'bg-white text-dark'}">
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
                                <h2>Alta de Edición de Evento</h2>
                                <p class="text-secondary mb-4 text-center">Ingrese los datos de la edición de evento</p>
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
                                <form action="altaEdicionEventoServlet" method="post" enctype="multipart/form-data">
                                    <div class="mb-3">
                                        <label for="eventos" class="form-label">Eventos (seleccione uno)</label>
                                        <select class="form-select" name="eventos" required>
                                            <option value="">Seleccione un evento...</option>
                                            <c:forEach var="e" items="${eventos}">
                                                <option value="${e}" ${e == eventoSeleccionado ? 'selected' : ''}>${e}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="mb-3">
                                        <label for="nombre" class="form-label">Nombre</label>
                                        <input type="text" class="form-control" id="nombre" name="nombre"
                                        placeholder="Ej.: Tech Conference 2026" value="${nombreIngresado}" required />
                                        
                                    </div>
                                    <div class="mb-3">
                                        <label for="sigla" class="form-label">Sigla</label>
                                        <input type="text" class="form-control" id="sigla" name="sigla"
                                        placeholder="Ej.: TECHCONF2026" value="${siglaIngresada}" required />
                                    </div>
                                    <div class="mb-3">
                                        <label for="fechainicio" class="form-label">Fecha de inicio del evento</label>
                                        <input type="date" class="form-control" id="fechainicio" name="fechainicio" value="${fechaIniIngresada}" required />
                                    </div>
                                    <div class="mb-3">
                                        <label for="fechafin" class="form-label">Fecha de finalización del evento</label>
                                        <input type="date" class="form-control" id="fechafin" name="fechafin" value="${fechaFinIngresada}" required />
                                    </div>
                                    <div class="mb-3">
                                        <label for="pais" class="form-label">País</label>
                                        <input type="text" class="form-control" id="pais" name="pais"
                                        placeholder="Ej.: Uruguay" value="${paisIngresado}" required />
                                    </div>
                                    <div class="mb-3">
                                        <label for="ciudad" class="form-label">Ciudad</label>
                                        <input type="text" class="form-control" id="ciudad" name="ciudad"
                                        placeholder="Ej.: Montevideo" value="${ciudadIngresada}" required />
                                    </div>
										<div class="mb-3">
											<label for="imgEdEvento" class="form-label">Agregar
												imagen (opcional)</label> <input class="form-control" type="file"
												id="imgEvento" name="imgEdEvento" accept="image/*" />
										</div>
										<div class="mb-3">
											<label for="videoUrl" class="form-label"> Agregar video (URL
												de YouTube, opcional)</label> <input type="url" class="form-control"
												id="videoUrl" name="videoUrl"
												placeholder="https://www.youtube.com/watch?v=XXXXXXXXXXX">
										</div>
										<div class="d-flex gap-2">
                                        <button type="submit" class="btn btn-primary">Crear edición</button>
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