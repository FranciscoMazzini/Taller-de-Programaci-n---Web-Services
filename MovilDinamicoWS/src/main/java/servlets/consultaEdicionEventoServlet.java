package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import servidor.Publicador;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtAsistente;
import servidor.DtEdicionEvento;
import servidor.DtRegistro;
import servidor.DtUsuario;
import servidor.DtRegistroArray;
import servicios.ProveedorPublicador;

@WebServlet("/consultaEdicion")
public class consultaEdicionEventoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public consultaEdicionEventoServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String eventoNombre = request.getParameter("evento");
		String edicionNombre = request.getParameter("edicion");
		String consultar = request.getParameter("consultar");

		if (eventoNombre != null && !eventoNombre.isEmpty() && edicionNombre != null && !edicionNombre.isEmpty()) {

			Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

			try {
				String fechaInicio = port.obtenerFechaInicioEdicion(eventoNombre, edicionNombre);
				request.setAttribute("fechaInicio", fechaInicio);

				String fechaFin = port.obtenerFechaFinEdicion(eventoNombre, edicionNombre);
				request.setAttribute("fechaFin", fechaFin);

				String fechaAlta = port.obtenerFechaAltaEdicion(eventoNombre, edicionNombre);
				request.setAttribute("fechaAlta", fechaAlta);

				DtEdicionEvento edicion = port.consultarEdicionEvento(eventoNombre, edicionNombre);
				request.setAttribute("edicion", edicion);
				request.setAttribute("nombreEvento", eventoNombre);

				Map<String, String> mapaEventoPorEdicion = new HashMap<>();
				Map<String, String> mapaFechasRegistros = new HashMap<>();

				HttpSession session = request.getSession(false);
				DtUsuario usuarioLogueado = (session != null) ? (DtUsuario) session.getAttribute("usuario_logueado")
						: null;

				if (usuarioLogueado != null && usuarioLogueado instanceof DtAsistente) {
					DtAsistente asistente = (DtAsistente) usuarioLogueado;
					String nickname = asistente.getNickname();

					try {
						DtRegistroArray registrosArray = port.getRegistrosAsistente(nickname);

						if (registrosArray != null && registrosArray.getItem() != null) {
							List<DtRegistro> registrosAsistente = registrosArray.getItem();

							for (DtRegistro reg : registrosAsistente) {
								if (reg.getEdicion() != null && reg.getEdicion().getNombre() != null
										&& reg.getEdicion().getNombre().equals(edicionNombre)) {

									request.setAttribute("registroUsuarioActual", reg);

									try {
										String eventoPadre = port.obtenerEventoDeEdicion(edicionNombre);
										mapaEventoPorEdicion.put(edicionNombre, eventoPadre);
									} catch (ExcepcionGeneral_Exception e) {
										System.err.println("No se pudo obtener evento padre: " + e.getMessage());
										mapaEventoPorEdicion.put(edicionNombre, eventoNombre);
									}

									try {
										String fechaRegistro = port.obtenerFechaRegistro(nickname, edicionNombre);
										mapaFechasRegistros.put(edicionNombre, fechaRegistro);
										request.setAttribute("fechaRegistroUsuario", fechaRegistro);
									} catch (Exception e) {
										System.err.println("No se pudo obtener fecha de registro: " + e.getMessage());
									}

									if ("1".equals(consultar)) {
										request.setAttribute("mostrarModal", true);
									}

									break;
								}
							}
						}

					} catch (ExcepcionGeneral_Exception e) {
						System.err.println("Error al obtener registros del asistente: " + e.getMessage());
					}
				}

				request.setAttribute("mapaEventoPorEdicion", mapaEventoPorEdicion);
				request.setAttribute("mapaFechasRegistros", mapaFechasRegistros);

			} catch (ExcepcionGeneral_Exception e) {
				e.printStackTrace();
				request.getSession().setAttribute("error_message", e.getMessage());
			}
		} else {
			request.setAttribute("error", "Evento o edición no especificados");
		}

		request.getRequestDispatcher("/consultaEdicionEvento.jsp").forward(request, response);
	}
}
