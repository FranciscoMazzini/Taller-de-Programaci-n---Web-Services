package presentacion;


import javax.swing.JInternalFrame;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JList;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.ListCellRenderer;

import java.awt.Color;
import java.awt.Component;

import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import java.util.List;

import servidor.Publicador;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtCategoria;

public class ConsultaEvento extends JInternalFrame {
    private Publicador publi;
    private JTextField textFieldNombre;
    private JTextField textFieldSigla;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldFecha;
    private JList<String> listCategorias;
    private JComboBox<DtEvento> comboBoxEventos;
    private JComboBox<DtEdicionEvento> comboBoxEdiciones;
    private JTextField textEvento;

    public ConsultaEvento(Publicador Publi, Principal principal) {
    	publi = Publi;
        setTitle("Consulta de Evento");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        getContentPane().setLayout(null);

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

        comboBoxEventos.setRenderer(new EventoCellRenderer());

        comboBoxEventos.addActionListener(e -> {
            Object sel = comboBoxEventos.getSelectedItem();
            if (sel instanceof DtEvento) {
                DtEvento seleccionado = (DtEvento) sel;
                String nombre = seleccionado.getNombre();
                if (nombre == null) return;
                if ("Seleccione un Evento...".equals(nombre) || 
                    "No hay Eventos".equals(nombre) ||
                    "Error al cargar eventos".equals(nombre)) {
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
        lblEdiciones.setBounds(12, 367, 180, 15);
        getContentPane().add(lblEdiciones);

        comboBoxEdiciones = new JComboBox<>();
        comboBoxEdiciones.setBounds(12, 394, 358, 24);
        getContentPane().add(comboBoxEdiciones);
        comboBoxEdiciones.setRenderer(new EdicionCellRenderer());

        JButton btnConsultarEdicion = new JButton("Consultar Edición Evento");
        btnConsultarEdicion.setBounds(79, 430, 240, 25);
        getContentPane().add(btnConsultarEdicion);
        
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(12, 339, 61, 16);
        getContentPane().add(lblEstado);
        
        textEvento = new JTextField();
        textEvento.setEditable(false);
        textEvento.setBounds(63, 334, 130, 26);
        getContentPane().add(textEvento);
        textEvento.setColumns(10);

        btnConsultarEdicion.addActionListener(e -> {
            DtEvento eventoSel = (DtEvento) comboBoxEventos.getSelectedItem();
            DtEdicionEvento edicionSel = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
            
            if (eventoSel == null || 
                "Seleccione un Evento...".equals(eventoSel.getNombre()) || 
                "No hay Eventos".equals(eventoSel.getNombre())) {
                JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un Evento válido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (edicionSel == null || "Seleccione una Edición...".equals(edicionSel.getNombre())) {
                JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una Edición.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("No hay Ediciones".equals(edicionSel.getNombre())){
                JOptionPane.showMessageDialog(this,
                    "No existen ediciones para el evento seleccionado.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                 principal.mostrarConsultaEdicionEvento(eventoSel, edicionSel);
            } catch (Exception ex) {
                 JOptionPane.showMessageDialog(this, "Error al mostrar consulta de edición: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                 ex.printStackTrace();
            }
        });
        
        setSize(400, 507); 
        limpiarCampos();
    }
    


    public void cargarDatosEvento(DtEvento seleccionado) {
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
        if(seleccionado.isFinalizado()) {
        	textEvento.setText("FINALIZADO");
        } else {
        	textEvento.setText("ACTIVO");
        }

        try {
            String fecha = publi.obtenerFechaAltaEvento(seleccionado.getNombre());
            textFieldFecha.setText(fecha != null ? fecha : "No disponible");
        } catch (Exception e) {
            textFieldFecha.setText("Error al obtener fecha");
            e.printStackTrace();
        }

        DefaultListModel<String> modelo = new DefaultListModel<>();
        if (seleccionado.getCategorias() != null) {
            seleccionado.getCategorias().sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
            for (DtCategoria cat : seleccionado.getCategorias()) {
                modelo.addElement(cat.getNombre());
            }
        }
        listCategorias.setModel(modelo);

        try {
            DtEdicionEventoArray array = publi.listarEdicionesDeEvento(seleccionado.getNombre());

            List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null) 
                                            ? array.getItem() 
                                            : java.util.Collections.emptyList();

            if (!ediciones.isEmpty()) {
                ediciones.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

                DtEdicionEvento placeholder = new DtEdicionEvento();
                placeholder.setNombre("Seleccione una Edición...");
                comboBoxEdiciones.addItem(placeholder);

                for (DtEdicionEvento ed : ediciones) {
                    comboBoxEdiciones.addItem(ed);
                }
            } else {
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

    public void cargarEventos() {
        comboBoxEventos.removeAllItems();
        comboBoxEdiciones.removeAllItems();
        
        try {
            DtEventoArray array = publi.listarEventos2();

            List<DtEvento> eventos = (array != null && array.getItem() != null) 
                                    ? array.getItem() 
                                    : java.util.Collections.emptyList();

            if (!eventos.isEmpty()) {
                //
                eventos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

                DtEvento placeholder = new DtEvento();
                placeholder.setNombre("Seleccione un Evento...");
                comboBoxEventos.addItem(placeholder);

                for (DtEvento ev : eventos) {
                    comboBoxEventos.addItem(ev);
                }
            } else {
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
        DtEdicionEvento sinEd = new DtEdicionEvento();
        sinEd.setNombre("No hay Ediciones");
        comboBoxEdiciones.addItem(sinEd);
        limpiarCamposDetalles();
    }

    private void limpiarCamposDetalles() {
        textFieldNombre.setText("");
        textFieldSigla.setText("");
        textAreaDescripcion.setText("");
        textFieldFecha.setText("");
        listCategorias.setModel(new DefaultListModel<>());
        
        comboBoxEdiciones.removeAllItems();
        DtEdicionEvento sinEd = new DtEdicionEvento();
        sinEd.setNombre("No hay Ediciones");
        comboBoxEdiciones.addItem(sinEd);
    }
    
    private void limpiarCampos() {
        limpiarCamposDetalles();
        comboBoxEventos.removeAllItems();
    }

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

