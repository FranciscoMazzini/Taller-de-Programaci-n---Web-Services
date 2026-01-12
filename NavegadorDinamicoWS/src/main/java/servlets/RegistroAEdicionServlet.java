package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.time.LocalDate;
import servidor.DtUsuario;
import servidor.DtEdicionEvento;
import servidor.Publicador;
import servicios.ProveedorPublicador;

@WebServlet("/RegistroAEdicionServlet")
public class RegistroAEdicionServlet extends HttpServlet {
  private static final long serialVersionUID = 1L;

  protected void doGet(HttpServletRequest request, HttpServletResponse response)
          throws ServletException, IOException {
      
      String nombreEvento = request.getParameter("evento");
      String nombreEdicion = request.getParameter("edicion");
      
      if (nombreEvento != null && nombreEdicion != null) {
          try {
              Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
              
              DtEdicionEvento edicion = port.consultarEdicionEvento(nombreEvento, nombreEdicion);
              
              if (edicion != null) {
                  String fechaDesdeString = port.obtenerFechaInicioEdicion(nombreEvento, nombreEdicion);
                  String fechaHastaString = port.obtenerFechaFinEdicion(nombreEvento, nombreEdicion);

                  request.setAttribute("edicion", edicion);
                  request.setAttribute("tiposRegistro", edicion.getTiposRegistro());
                  request.setAttribute("nombreEvento", nombreEvento);
                  request.setAttribute("nombreEdicion", nombreEdicion);
                  request.setAttribute("fechaDesdeString", fechaDesdeString);
                  request.setAttribute("fechaHastaString", fechaHastaString);
              }
              
          } catch (Exception e) {
              request.setAttribute("error_message", "Error al cargar los datos.");
              e.printStackTrace();
          }
      }
      
      request.getRequestDispatcher("/registroAEdicion.jsp").forward(request, response);
  }
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String nombreEvento = request.getParameter("evento");
    String nombreEdicion = request.getParameter("edicion");
    String tipoRegistro = request.getParameter("tipoRegistro");
    String codigoPatrocinio = request.getParameter("codigoPatrocinio");

    HttpSession session = request.getSession();
    DtUsuario usuarioLogueado = (DtUsuario) session.getAttribute("usuario_logueado");
    String nickname = null;
    if (usuarioLogueado != null) {
      nickname = usuarioLogueado.getNickname();
    }

    String redirectUrl = "consultaEdicion?evento=" + URLEncoder.encode(nombreEvento, "UTF-8")
        + "&edicion=" + URLEncoder.encode(nombreEdicion, "UTF-8");

    if (nickname == null || nickname.isEmpty()) {
      session.setAttribute("error_message", "Debes iniciar sesión para registrarte.");
      response.sendRedirect(redirectUrl);
      return;
    }
  
    if (tipoRegistro == null || tipoRegistro.isEmpty()) {
      session.setAttribute("error_message", "Debes seleccionar un tipo de registro.");
      response.sendRedirect(redirectUrl);
      return;
    }
    Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

    try {
        String fechaDesdeString = port.obtenerFechaInicioEdicion(nombreEvento, nombreEdicion);
        request.setAttribute("fechaDesdeString", fechaDesdeString);
        
        String fechaHastaString = port.obtenerFechaFinEdicion(nombreEvento, nombreEdicion);
        request.setAttribute("fechaHastaString", fechaHastaString);
        
        LocalDate fechaEvento = LocalDate.parse(fechaHastaString);
        
        if (fechaEvento.isBefore(LocalDate.now())){
          session.setAttribute("error_message", "No puedes registrarte a una edición que ya finalizó:(");
          response.sendRedirect(redirectUrl);
          return;
        }
        
        boolean exito = port.registrarAsistente(nickname, nombreEvento, nombreEdicion, tipoRegistro,
            codigoPatrocinio);
            
        if (exito) {
            session.setAttribute("success_message",
                "¡Te has registrado a la edición '" + nombreEdicion + "' con éxito!");
        } else {
            session.setAttribute("error_message",
                "No se pudo completar el registro. Es posible que ya no queden cupos, "
                + "que ya estés registrado o que no pertenezcas "
                + "a la institución que brinda el patrocinio.");
        }
        
      } catch (Exception e) {
        session.setAttribute("error_message", 
            "Error inesperado al procesar el registro.");
        e.printStackTrace(); 
      }

    response.sendRedirect(redirectUrl);
  }
}