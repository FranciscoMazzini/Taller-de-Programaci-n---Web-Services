<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="es">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Registro - EventosUy</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/main.css">
  <style>
    .valid-feedback, .invalid-feedback {
      display: none;
    }
    .was-validated .form-control:valid ~ .valid-feedback,
    .form-control.is-valid ~ .valid-feedback {
      display: block;
    }
    .was-validated .form-control:invalid ~ .invalid-feedback,
    .form-control.is-invalid ~ .invalid-feedback {
      display: block;
    }
  </style>
</head>

<body>
  <jsp:include page="/templates/header.jsp" />

  <main class="d-flex justify-content-center align-items-center py-5">
    <div class="card shadow-sm border-0 p-4" style="max-width: 600px; width: 100%;">
      <h2 class="text-center mb-4">Registro de Usuario</h2>

      <div id="alerta" class="alert alert-danger ${empty requestScope.error ? 'd-none' : ''}" role="alert">
        <c:out value="${requestScope.error}" />
      </div>

      <form id="formRegistro" action="registro" method="post" enctype="multipart/form-data">
        <div class="mb-3">
          <label class="form-label">Tipo de usuario</label>
          <select class="form-select" id="tipoUsuario" name="tipoUsuario" required>
            <option value="">Selecciona una opción</option>
            <option value="asistente" ${'asistente' eq requestScope.tipoUsuario ? 'selected' : ''}>Asistente</option>
            <option value="organizador" ${'organizador' eq requestScope.tipoUsuario ? 'selected' : ''}>Organizador</option>
          </select>
        </div>

        <div class="mb-3">
          <label for="nickname" class="form-label">Nickname</label>
          <input type="text" class="form-control" id="nickname" name="nickname" required 
                 value="<c:out value="${requestScope.nickname}"/>">
          <div class="valid-feedback">
            <i class="bi bi-check-circle"></i> Nickname disponible
          </div>
          <div class="invalid-feedback" id="nicknameError">
            El nickname ya está en uso
          </div>
          <div class="form-text" id="nicknameLoading" style="display: none;">
            Verificando...
          </div>
        </div>

        <div class="row">
          <div class="col-md-12 mb-3" id="campoNombre">
            <label for="nombre" class="form-label">Nombre</label>
            <input type="text" class="form-control" id="nombre" name="nombre" required 
                   value="<c:out value="${requestScope.nombre}"/>">
          </div>
          <div class="col-md-6 mb-3 d-none" id="campoApellido">
            <label for="apellido" class="form-label">Apellido</label>
            <input type="text" class="form-control" id="apellido" name="apellido" 
                   value="<c:out value="${requestScope.apellido}"/>">
          </div>
        </div>

        <div class="mb-3">
          <label for="correo" class="form-label">Correo electrónico</label>
          <input type="email" class="form-control" id="correo" name="correo" required 
                 value="<c:out value="${requestScope.correo}"/>">
          <div class="valid-feedback">
            <i class="bi bi-check-circle"></i> Correo disponible
          </div>
          <div class="invalid-feedback" id="correoError">
            El correo ya está registrado
          </div>
          <div class="form-text" id="correoLoading" style="display: none;">
            Verificando...
          </div>
        </div>

        <div class="row">
          <div class="col-md-6 mb-3">
            <label for="password" class="form-label">Contraseña</label>
            <input type="password" class="form-control" id="password" name="password" required>
          </div>
          <div class="col-md-6 mb-3">
            <label for="confirmarPassword" class="form-label">Confirmar Contraseña</label>
            <input type="password" class="form-control" id="confirmarPassword" required>
          </div>
        </div>

        <div class="mb-3">
          <label for="imagen" class="form-label">Imagen (opcional)</label>
          <input type="file" class="form-control" id="imagen" name="imagen" accept="image/*">
        </div>

        <div id="camposOrganizador" class="d-none">
          <div class="mb-3">
            <label for="descripcion" class="form-label">Descripción</label>
            <textarea class="form-control" id="descripcion" name="descripcion" rows="3"><c:out value="${requestScope.descripcion}"/></textarea>
          </div>
          <div class="mb-3">
            <label for="web" class="form-label">Sitio web (opcional)</label>
            <input type="url" class="form-control" id="web" name="web" 
                   value="<c:out value="${requestScope.web}"/>">
          </div>
        </div>

        <div id="camposAsistente" class="d-none">
          <div class="row">
            <div class="col-md-12 mb-3">
              <label for="fechaNacimiento" class="form-label">Fecha de nacimiento</label>
              <input type="date" class="form-control" id="fechaNacimiento" name="fechaNacimiento" 
                     value="<c:out value="${requestScope.fechaNacimiento}"/>">
            </div>
          </div>
          <div class="mb-3">
            <label for="institucion" class="form-label">Institución (opcional)</label>
            <select class="form-select" id="institucion" name="institucion">
              <option value="">Selecciona una opción</option>
              <c:forEach var="institucion" items="${instituciones}">
                <option value="${institucion.nombre}" ${institucion.nombre eq requestScope.institucion ? 'selected' : ''}>
                  <c:out value="${institucion.nombre}" />
                </option>
              </c:forEach>
            </select>
          </div>
        </div>

        <button type="submit" class="btn btn-success w-100" id="btnRegistrar">Registrarse</button>
      </form>

      <div class="text-center mt-3">
        <p class="mb-0">¿Ya tienes cuenta? <a href="login.jsp">Inicia sesión</a></p>
      </div>
    </div>
  </main>

  <jsp:include page="/templates/footer.jsp" />

  <script>
    const tipoUsuario = document.getElementById("tipoUsuario");
    const camposAsistente = document.getElementById("camposAsistente");
    const camposOrganizador = document.getElementById("camposOrganizador");
    const campoApellido = document.getElementById("campoApellido");
    const campoNombre = document.getElementById("campoNombre");
    const descripcion = document.getElementById("descripcion");
    const apellido = document.getElementById("apellido");
    const fechaNacimiento = document.getElementById("fechaNacimiento");
    const formRegistro = document.getElementById("formRegistro");
    const alerta = document.getElementById("alerta");
    const btnRegistrar = document.getElementById("btnRegistrar");

    let nicknameValido = false;
    let correoValido = false;
    let nicknameValidando = false;
    let correoValidando = false;
    let timeoutNickname;
    let timeoutCorreo;

    function actualizarCampos() {
      if (tipoUsuario.value === "asistente") {
        camposAsistente.classList.remove("d-none");
        campoApellido.classList.remove("d-none");
        campoNombre.classList.remove("col-md-12");
        campoNombre.classList.add("col-md-6");
        camposOrganizador.classList.add("d-none");
        descripcion.required = false;
        apellido.required = true;
        fechaNacimiento.required = true;
      } else if (tipoUsuario.value === "organizador") {
        camposOrganizador.classList.remove("d-none");
        camposAsistente.classList.add("d-none");
        campoApellido.classList.add("d-none");
        campoNombre.classList.remove("col-md-6");
        campoNombre.classList.add("col-md-12");
        descripcion.required = true;
        apellido.required = false;
        fechaNacimiento.required = false;
      } else {
        camposAsistente.classList.add("d-none");
        camposOrganizador.classList.add("d-none");
        campoApellido.classList.add("d-none");
        campoNombre.classList.remove("col-md-6");
        campoNombre.classList.add("col-md-12");
        descripcion.required = false;
        apellido.required = false;
        fechaNacimiento.required = false;
      }
    }

    function validarNickname(nickname) {
      const nicknameInput = document.getElementById("nickname");
      const loadingText = document.getElementById("nicknameLoading");
      
      clearTimeout(timeoutNickname);
      
      if (nickname.length < 3) {
        nicknameInput.classList.remove("is-valid", "is-invalid");
        loadingText.style.display = "none";
        nicknameValido = false;
        nicknameValidando = false;
        return;
      }
      
      loadingText.style.display = "block";
      nicknameInput.classList.remove("is-valid", "is-invalid");
      nicknameValidando = true;
      
      timeoutNickname = setTimeout(function() {
        fetch('validarRegistro?campo=nickname&valor=' + encodeURIComponent(nickname))
          .then(response => {
            if (!response.ok) {
              throw new Error('Error en la respuesta del servidor');
            }
            return response.json();
          })
          .then(data => {
            loadingText.style.display = "none";
            nicknameValidando = false;
            
            if (data.existe) {
              nicknameInput.classList.add("is-invalid");
              nicknameInput.classList.remove("is-valid");
              document.getElementById("nicknameError").textContent = data.mensaje;
              nicknameValido = false;
            } else {
              nicknameInput.classList.add("is-valid");
              nicknameInput.classList.remove("is-invalid");
              nicknameValido = true;
            }
          })
          .catch(error => {
            console.error('Error validando nickname:', error);
            loadingText.style.display = "none";
            nicknameValidando = false;
            nicknameValido = false;
            nicknameInput.classList.add("is-invalid");
            document.getElementById("nicknameError").textContent = "Error al validar nickname";
          });
      }, 500);
    }

    function validarCorreo(correo) {
      const correoInput = document.getElementById("correo");
      const loadingText = document.getElementById("correoLoading");
      
      clearTimeout(timeoutCorreo);
      
      const emailRegex = /^\S+@\S+\.\S+$/;
      if (!emailRegex.test(correo)) {
        correoInput.classList.remove("is-valid", "is-invalid");
        loadingText.style.display = "none";
        correoValido = false;
        correoValidando = false;
        return;
      }
      
      loadingText.style.display = "block";
      correoInput.classList.remove("is-valid", "is-invalid");
      correoValidando = true;
      
      timeoutCorreo = setTimeout(function() {
        fetch('validarRegistro?campo=correo&valor=' + encodeURIComponent(correo))
          .then(response => {
            if (!response.ok) {
              throw new Error('Error en la respuesta del servidor');
            }
            return response.json();
          })
          .then(data => {
            loadingText.style.display = "none";
            correoValidando = false;
            
            if (data.existe) {
              correoInput.classList.add("is-invalid");
              correoInput.classList.remove("is-valid");
              document.getElementById("correoError").textContent = data.mensaje;
              correoValido = false;
            } else {
              correoInput.classList.add("is-valid");
              correoInput.classList.remove("is-invalid");
              correoValido = true;
            }
          })
          .catch(error => {
            console.error('Error validando correo:', error);
            loadingText.style.display = "none";
            correoValidando = false;
            correoValido = false;
            correoInput.classList.add("is-invalid");
            document.getElementById("correoError").textContent = "Error al validar correo";
          });
      }, 500);
    }

    document.getElementById("nickname").addEventListener("input", function() {
      validarNickname(this.value.trim());
    });

    document.getElementById("correo").addEventListener("input", function() {
      validarCorreo(this.value.trim());
    });

    tipoUsuario.addEventListener("change", actualizarCampos);

    document.addEventListener("DOMContentLoaded", function() {
      actualizarCampos();
      
      const nicknameValue = document.getElementById("nickname").value.trim();
      const correoValue = document.getElementById("correo").value.trim();
      
      if (nicknameValue.length >= 3) {
        validarNickname(nicknameValue);
      }
      
      if (correoValue.length > 0) {
        validarCorreo(correoValue);
      }
    });

    formRegistro.addEventListener("submit", (e) => {
      const tipoUsuarioSeleccionado = tipoUsuario.value;
      const nickname = document.getElementById("nickname").value.trim();
      const nombre = document.getElementById("nombre").value.trim();
      const correo = document.getElementById("correo").value.trim();
      const password = document.getElementById("password").value;
      const confirmarPassword = document.getElementById("confirmarPassword").value;
      
      const errores = [];
      
      alerta.innerHTML = "";
      alerta.classList.add("d-none");

      if (nicknameValidando || correoValidando) {
        e.preventDefault();
        errores.push("Por favor espera a que se complete la validación de los campos.");
        alerta.innerHTML = errores.join("<br>");
        alerta.classList.remove("d-none");
        window.scrollTo({ top: 0, behavior: 'smooth' });
        return;
      }

      if (!tipoUsuarioSeleccionado)
        errores.push("Debes seleccionar un tipo de usuario.");
      if (nickname === "")
        errores.push("El nickname es obligatorio.");
      if (nickname.length >= 3 && !nicknameValido)
        errores.push("El nickname ya está en uso o no ha sido validado.");
      if (nombre === "")
        errores.push("El nombre es obligatorio.");
      if (correo === "")
        errores.push("El correo electrónico es obligatorio.");
      else if (!/^\S+@\S+\.\S+$/.test(correo))
        errores.push("El formato del correo electrónico no es válido.");
      else if (!correoValido)
        errores.push("El correo ya está registrado o no ha sido validado.");
      if (password === "")
        errores.push("La contraseña es obligatoria.");
      if (password !== confirmarPassword)
        errores.push("Las contraseñas no coinciden.");

      if (tipoUsuarioSeleccionado === "asistente") {
        if (document.getElementById("apellido").value.trim() === "")
          errores.push("El apellido es obligatorio para los asistentes.");
        if (document.getElementById("fechaNacimiento").value === "")
          errores.push("La fecha de nacimiento es obligatoria para los asistentes.");
      } else if (tipoUsuarioSeleccionado === "organizador") {
        if (document.getElementById("descripcion").value.trim() === "")
          errores.push("La descripción es obligatoria para los organizadores.");
      }

      if (errores.length > 0) {
        e.preventDefault();
        alerta.innerHTML = errores.join("<br>");
        alerta.classList.remove("d-none");
        window.scrollTo({ top: 0, behavior: 'smooth' });
        return;
      }

      btnRegistrar.disabled = true;
      btnRegistrar.textContent = "Registrando...";
    });
  </script>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script></body>
</html>