package presentacion;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import java.util.Comparator; // Necesario para el Comparator
import java.util.List;
import servidor.*;

/**
 * Ventana interna para consultar información de un evento.
 * - Muestra eventos en comboBox (no carga automáticamente; se debe llamar a cargarEventos() desde FabricaVentanas)
 * - Si no hay eventos, muestra "No hay Eventos"
 * - Si hay eventos, muestra primero "Seleccione un Evento..." y luego la lista ordenada A-Z
 * - Al cerrarse (cruz) limpia todos los campos para que no quede información residual
 */
public class ConsultaEvento extends JInternalFrame {
    private JTextField textFieldNombre;
    private JTextField textFieldSigla;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldFecha;
    private JList<String> listCategorias;
    private JComboBox<DtEvento> comboBoxEventos;
    private JComboBox<DtEdicionEvento> comboBoxEdiciones;

    public ConsultaEvento(Principal principal) {
        // Configuración general
        setTitle("Consulta de Evento");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        getContentPane().setLayout(null);

        // Listener para limpiar campos al cerrar (cruz)
        this.addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                limpiarCampos();
            }
        });

        JLabel lblEventos = new JLabel("Eventos:");
        lblEventos.setBounds(12, 15, 80, 15);
        getContentPane().add(lblEventos);

        comboBoxEventos = new JComboBox<>();
        comboBoxEventos.setBounds(90, 10, 280, 24);
        getContentPane().add(comboBoxEventos);

        // Render personalizado
        comboBoxEventos.setRenderer(new EventoCellRenderer());

        // Acción al seleccionar evento
        comboBoxEventos.addActionListener(e -> {
            Object sel = comboBoxEventos.getSelectedItem();
            if (sel instanceof DtEvento) {
                DtEvento seleccionado = (DtEvento) sel;
                String nombre = seleccionado.getNombre();
                // No hacer nada si es placeholder o “No hay Eventos”
                if (nombre == null) return;
                if ("Seleccione un Evento...".equals(nombre) || 
                    "No hay Eventos".equals(nombre) ||
                    "Error al cargar eventos".equals(nombre)) {
                    // Limpiar campos relacionados si se selecciona placeholder
                    limpiarCamposDetalles(); 
                    return;
                }
                cargarDatosEvento(seleccionado);
            }
        });

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(12, 50, 70, 15);
        getContentPane().add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setBackground(new Color(212, 212, 212));
        textFieldNombre.setEditable(false);
        textFieldNombre.setBounds(90, 50, 200, 20);
        getContentPane().add(textFieldNombre);

        JLabel lblSigla = new JLabel("Sigla:");
        lblSigla.setBounds(12, 80, 70, 15);
        getContentPane().add(lblSigla);

        textFieldSigla = new JTextField();
        textFieldSigla.setBackground(new Color(212, 212, 212));
        textFieldSigla.setEditable(false);
        textFieldSigla.setBounds(90, 80, 200, 20);
        getContentPane().add(textFieldSigla);

        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(12, 110, 100, 15);
        getContentPane().add(lblDescripcion);

        JScrollPane scrollDescripcion = new JScrollPane();
        scrollDescripcion.setBounds(12, 130, 358, 70);
        getContentPane().add(scrollDescripcion);

        textAreaDescripcion = new JTextArea();
        textAreaDescripcion.setBackground(new Color(212, 212, 212));
        textAreaDescripcion.setEditable(false);
        scrollDescripcion.setViewportView(textAreaDescripcion);

        JLabel lblFecha = new JLabel("Fecha de Alta:");
        lblFecha.setBounds(12, 210, 120, 15);
        getContentPane().add(lblFecha);

        textFieldFecha = new JTextField();
        textFieldFecha.setBackground(new Color(212, 212, 212));
        textFieldFecha.setEditable(false);
        textFieldFecha.setBounds(120, 208, 160, 20);
        getContentPane().add(textFieldFecha);

        JLabel lblCategorias = new JLabel("Categorías:");
        lblCategorias.setBounds(12, 240, 100, 15);
        getContentPane().add(lblCategorias);

        listCategorias = new JList<>();
        listCategorias.setBackground(new Color(212, 212, 212));
        JScrollPane scrollCategorias = new JScrollPane(listCategorias);
        scrollCategorias.setBounds(12, 260, 358, 70);
        getContentPane().add(scrollCategorias);

        JLabel lblEdiciones = new JLabel("Ediciones del Evento:");
        lblEdiciones.setBounds(12, 340, 180, 15);
        getContentPane().add(lblEdiciones);

        comboBoxEdiciones = new JComboBox<>();
        comboBoxEdiciones.setBounds(12, 360, 358, 24);
        getContentPane().add(comboBoxEdiciones);
        comboBoxEdiciones.setRenderer(new EdicionCellRenderer());

        JButton btnConsultarEdicion = new JButton("Consultar Edición Evento");
        btnConsultarEdicion.setBounds(80, 400, 240, 25);
        getContentPane().add(btnConsultarEdicion);

        btnConsultarEdicion.addActionListener(e -> {
            // 1. Obtener Evento y Edición seleccionados
            DtEvento eventoSel = (DtEvento) comboBoxEventos.getSelectedItem();
            DtEdicionEvento edicionSel = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
            
            // 2. Validación del Evento
            if (eventoSel == null || 
                "Seleccione un Evento...".equals(eventoSel.getNombre()) || 
                "No hay Eventos".equals(eventoSel.getNombre())) {
                JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un Evento válido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 3. Validación de la Edición
            if (edicionSel == null || "Seleccione una Edición...".equals(edicionSel.getNombre())) {
                JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una Edición.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 4. Manejo del placeholder "No hay Ediciones"
            if ("No hay Ediciones".equals(edicionSel.getNombre())){
                JOptionPane.showMessageDialog(this,
                    "No existen ediciones para el evento seleccionado.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 5. Llamar a la ventana principal para mostrar la consulta detallada
            try {
                 principal.mostrarConsultaEdicionEvento(eventoSel, edicionSel);
            } catch (Exception ex) {
                 JOptionPane.showMessageDialog(this, "Error al mostrar consulta de edición: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                 ex.printStackTrace();
            }
        });
        
        setSize(400, 480); // Ajuste de tamaño para los nuevos elementos
        limpiarCampos();
    }
    

    /**
     * Carga los datos del evento seleccionado y las ediciones.
     */
    public void cargarDatosEvento(DtEvento seleccionado) {
        // Limpiamos los campos de edición y detalles antes de cargar nuevos datos
        limpiarCamposDetalles(); 
        comboBoxEdiciones.removeAllItems();

        if (seleccionado == null || seleccionado.getNombre() == null ||
                "Seleccione un Evento...".equals(seleccionado.getNombre()) ||
                "No hay Eventos".equals(seleccionado.getNombre())) {
            return;
        }

        textFieldNombre.setText(seleccionado.getNombre());
        textFieldSigla.setText(seleccionado.getSigla());
        textAreaDescripcion.setText(seleccionado.getDescripcion());

        // Obtener la fecha real del evento
        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            String fecha = port.obtenerFechaAltaEvento(seleccionado.getNombre());
            textFieldFecha.setText(fecha != null ? fecha : "No disponible");
        } catch (Exception e) {
            textFieldFecha.setText("Error al obtener fecha");
            e.printStackTrace();
        }

        // Cargar categorías
        DefaultListModel<String> modelo = new DefaultListModel<>();
        if (seleccionado.getCategorias() != null) {
            // Ordenamos las categorías por nombre antes de cargarlas
            seleccionado.getCategorias().sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
            for (DtCategoria cat : seleccionado.getCategorias()) {
                modelo.addElement(cat.getNombre());
            }
        }
        listCategorias.setModel(modelo);

        // Cargar y ordenar ediciones del evento desde el servicio
        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            DtEdicionEventoArray array = port.listarEdicionesDeEvento(seleccionado.getNombre());

            List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null) 
                                            ? array.getItem() 
                                            : java.util.Collections.emptyList();

            if (!ediciones.isEmpty()) {
                // 🛑 ORDENACIÓN DE EDICIONES POR NOMBRE (A-Z) 🛑
                ediciones.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

                // Agregar placeholder
                DtEdicionEvento placeholder = new DtEdicionEvento();
                placeholder.setNombre("Seleccione una Edición...");
                comboBoxEdiciones.addItem(placeholder);

                for (DtEdicionEvento ed : ediciones) {
                    comboBoxEdiciones.addItem(ed);
                }
            } else {
                // Mostrar mensaje si no hay ediciones
                DtEdicionEvento sinEd = new DtEdicionEvento();
                sinEd.setNombre("No hay Ediciones");
                comboBoxEdiciones.addItem(sinEd);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar ediciones: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            
            DtEdicionEvento sinEd = new DtEdicionEvento();
            sinEd.setNombre("Error al cargar Ediciones");
            comboBoxEdiciones.addItem(sinEd);
        }
    }

    /**
     * Carga todos los eventos desde el servidor y los ordena por nombre A-Z.
     */
    public void cargarEventos() {
        comboBoxEventos.removeAllItems();
        // Limpiamos los campos de edición por si acaso
        comboBoxEdiciones.removeAllItems();
        
        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            DtEventoArray array = port.listarEventos2();

            List<DtEvento> eventos = (array != null && array.getItem() != null) 
                                    ? array.getItem() 
                                    : java.util.Collections.emptyList();

            if (!eventos.isEmpty()) {
                // 🛑 ORDENACIÓN DE EVENTOS POR NOMBRE (A-Z) 🛑
                eventos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

                // Placeholder inicial
                DtEvento placeholder = new DtEvento();
                placeholder.setNombre("Seleccione un Evento...");
                comboBoxEventos.addItem(placeholder);

                for (DtEvento ev : eventos) {
                    comboBoxEventos.addItem(ev);
                }
            } else {
                // No hay eventos → mostrar mensaje
                DtEvento sin = new DtEvento();
                sin.setNombre("No hay Eventos");
                comboBoxEventos.addItem(sin);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar eventos: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            
            DtEvento sin = new DtEvento();
            sin.setNombre("Error al cargar eventos");
            comboBoxEventos.addItem(sin);
        }
        // Inicializar combo de ediciones
        DtEdicionEvento sinEd = new DtEdicionEvento();
        sinEd.setNombre("No hay Ediciones");
        comboBoxEdiciones.addItem(sinEd);
        limpiarCamposDetalles();
    }

    /**
     * Limpia los campos de detalle del evento (no el combo de eventos).
     */
    private void limpiarCamposDetalles() {
        textFieldNombre.setText("");
        textFieldSigla.setText("");
        textAreaDescripcion.setText("");
        textFieldFecha.setText("");
        listCategorias.setModel(new DefaultListModel<>());
        
        // Limpiar y resetear ediciones a 'No hay Ediciones' o 'Seleccione...'
        comboBoxEdiciones.removeAllItems();
        DtEdicionEvento sinEd = new DtEdicionEvento();
        sinEd.setNombre("No hay Ediciones");
        comboBoxEdiciones.addItem(sinEd);
    }
    
    /**
     * Limpia todos los campos visuales al cerrar la ventana.
     */
    private void limpiarCampos() {
        limpiarCamposDetalles();
        comboBoxEventos.removeAllItems();
    }

    // Renderizadores personalizados (Sin cambios)
    private static class EventoCellRenderer extends JLabel implements ListCellRenderer<DtEvento> {
        public EventoCellRenderer() { setOpaque(true); }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends DtEvento> list, DtEvento value,
                int index, boolean isSelected, boolean cellHasFocus) {

            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
            if (isSelected) {
                setBackground(list.getSelectionBackground());
                setForeground(list.getSelectionForeground());
            } else {
                setBackground(list.getBackground());
                setForeground(list.getForeground());
            }
            return this;
        }
    }

    private static class EdicionCellRenderer extends JLabel implements ListCellRenderer<DtEdicionEvento> {
        public EdicionCellRenderer() { setOpaque(true); }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends DtEdicionEvento> list, DtEdicionEvento value,
                int index, boolean isSelected, boolean cellHasFocus) {

            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
            if (isSelected) {
                setBackground(list.getSelectionBackground());
                setForeground(list.getSelectionForeground());
            } else {
                setBackground(list.getBackground());
                setForeground(list.getForeground());
            }
            return this;
        }
    }
}

