package servlets;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import servidor.DtAsistente;

import java.io.OutputStream;

@WebServlet("/descargarConstancia")
public class descargarConstanciaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String evento = request.getParameter("evento");
        String edicion = request.getParameter("edicion");
        String ciudad = request.getParameter("cuidad");

        
        DtAsistente asistente = (DtAsistente) session.getAttribute("usuario_logueado");

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=\"Constancia_" + asistente.getNickname() + "_" + edicion + ".pdf\"");

        try (OutputStream out = response.getOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, out);

            document.open();

            Font tituloFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, new BaseColor(0, 51, 102));
            Paragraph titulo = new Paragraph("CONSTANCIA DE ASISTENCIA", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);

            document.add(new Paragraph("\n\n"));
         
            document.add(new Paragraph("Se certifica que: " + asistente.getNombre() + " " + asistente.getApellido()));
            document.add(new Paragraph("Ha asistido a la edición: " + edicion));
            document.add(new Paragraph("Del evento: " + evento));
            document.add(new Paragraph("Fecha de emisión: " +
                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));

    

            document.close();
        } catch (DocumentException e) {
            throw new ServletException("Error al generar el PDF", e);
        }
    }
}