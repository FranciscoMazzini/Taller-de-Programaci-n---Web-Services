package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListCellRenderer;
import javax.swing.JList;

import java.awt.Component;
import java.util.List;

import servidor.Publicador;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtTipoRegistro;
import servidor.DtTipoRegistroArray;

@SuppressWarnings("serial")
public class ConsultaTipoRegistro extends JInternalFrame {
    private Publicador publi;
    private JComboBox<DtEvento> comboBoxEventos;
    private JComboBox<DtEdicionEvento> comboBoxEdiciones;
    private JComboBox<DtTipoRegistro> comboBoxTipos;

    public ConsultaTipoRegistro(Publicador Publi,Principal principal) {
        publi = Publi;

        getContentPane().setLayout(null);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setTitle("Consulta de Tipo de Registros");

        comboBoxEventos = new JComboBox<>();
        comboBoxEventos.setBounds(50, 30, 276, 24);
        getContentPane().add(comboBoxEventos);

        comboBoxEdiciones = new JComboBox<>();
        comboBoxEdiciones.setBounds(50, 70, 276, 24);
        getContentPane().add(comboBoxEdiciones);

        comboBoxTipos = new JComboBox<>();
        comboBoxTipos.setBounds(50, 110, 276, 24);
        getContentPane().add(comboBoxTipos);

        comboBoxEventos.setRenderer(new EventoCellRenderer());
        comboBoxEdiciones.setRenderer(new EdicionCellRenderer());
        comboBoxTipos.setRenderer(new TipoRegistroCellRenderer());

        JButton btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(112, 160, 150, 24);
        getContentPane().add(btnConfirmar);

        comboBoxEventos.addActionListener(e -> {
            DtEvento seleccionado = (DtEvento) comboBoxEventos.getSelectedItem();
            if (seleccionado != null && seleccionado.getNombre() != null &&
                !"Seleccione un Evento...".equals(seleccionado.getNombre()) &&
                !"No hay Eventos".equals(seleccionado.getNombre()) &&
                !"Error al cargar Eventos".equals(seleccionado.getNombre())) {
                cargarEdiciones(seleccionado);
            } else {
                resetEdicionesYTiposInicial();
            }
        });

        comboBoxEdiciones.addActionListener(e -> {
            DtEdicionEvento edicion = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
            if (edicion != null && edicion.getNombre() != null &&
                !"Seleccione una Edición...".equals(edicion.getNombre()) &&
                !"No hay Ediciones".equals(edicion.getNombre()) &&
                !"Error al cargar Ediciones".equals(edicion.getNombre())) {
                cargarTiposRegistro(edicion);
            } else {
                limpiarYAgregarPlaceholderTipo();
            }
        });

        btnConfirmar.addActionListener(e -> {
            DtEvento evento = (DtEvento) comboBoxEventos.getSelectedItem();
            DtEdicionEvento edicion = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
            DtTipoRegistro tipo = (DtTipoRegistro) comboBoxTipos.getSelectedItem();

            if (evento == null || evento.getNombre() == null ||
                evento.getNombre().startsWith("Seleccione") ||
                evento.getNombre().startsWith("No hay") ||
                evento.getNombre().startsWith("Error")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un Evento válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (edicion == null || edicion.getNombre() == null ||
                edicion.getNombre().startsWith("Seleccione") ||
                edicion.getNombre().startsWith("No hay") ||
                edicion.getNombre().startsWith("Error")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una Edición válida.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (tipo == null || tipo.getNombre() == null ||
                tipo.getNombre().startsWith("Seleccione") ||
                tipo.getNombre().startsWith("No hay") ||
                tipo.getNombre().startsWith("Error")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un Tipo de Registro válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            principal.mostrarInformacionTipoRegistro(tipo);
        });

        resetEdicionesYTiposInicial();
    }

    private void resetEdicionesYTiposInicial() {
        comboBoxEdiciones.removeAllItems();
        comboBoxTipos.removeAllItems();

        DtEdicionEvento edPlaceholder = new DtEdicionEvento();
        edPlaceholder.setNombre("Seleccione una Edición...");
        comboBoxEdiciones.addItem(edPlaceholder);

        limpiarYAgregarPlaceholderTipo();
    }

    private void limpiarYAgregarPlaceholderTipo() {
        comboBoxTipos.removeAllItems();
        DtTipoRegistro trPlaceholder = new DtTipoRegistro();
        trPlaceholder.setNombre("Seleccione un Tipo de Registro...");
        comboBoxTipos.addItem(trPlaceholder);
    }
    
    private void limpiarYAgregarNoHayTipo() {
        comboBoxTipos.removeAllItems();
        DtTipoRegistro sinTr = new DtTipoRegistro();
        sinTr.setNombre("No hay Tipos de Registro");
        comboBoxTipos.addItem(sinTr);
    }
    
    private void setNoHayEdicionesYTipos() {
        comboBoxEdiciones.removeAllItems();
        comboBoxTipos.removeAllItems();

        DtEdicionEvento edSin = new DtEdicionEvento();
        edSin.setNombre("No hay Ediciones");
        comboBoxEdiciones.addItem(edSin);

        limpiarYAgregarNoHayTipo();
    }


 public void cargarEventos() {
     comboBoxEventos.removeAllItems();

     try {
         DtEventoArray array = publi.listarEventos2();

         List<DtEvento> eventos = (array != null && array.getItem() != null) ? array.getItem() : java.util.Collections.emptyList();
         if (eventos.isEmpty()) {
             DtEvento sin = new DtEvento();
             sin.setNombre("No hay Eventos");
             comboBoxEventos.addItem(sin);
             setNoHayEdicionesYTipos(); 
         } else {
             eventos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
             
             DtEvento placeholder = new DtEvento();
             placeholder.setNombre("Seleccione un Evento...");
             comboBoxEventos.addItem(placeholder);
             for (DtEvento dtEvento : eventos) {
                 comboBoxEventos.addItem(dtEvento);
             }
             resetEdicionesYTiposInicial();
         }

     } catch (Exception e) {
         JOptionPane.showMessageDialog(this, "Error al cargar Eventos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         DtEvento error = new DtEvento();
         error.setNombre("Error al cargar Eventos");
         comboBoxEventos.addItem(error);
         setNoHayEdicionesYTipos(); 
     }
 }


 public void cargarEdiciones(DtEvento evento) {
     comboBoxEdiciones.removeAllItems();
     comboBoxTipos.removeAllItems();

     limpiarYAgregarPlaceholderTipo(); 

     try {
         DtEdicionEventoArray array = publi.listarEdicionesDeEvento(evento.getNombre());

         List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null) ? array.getItem() : java.util.Collections.emptyList();
                 
         if (ediciones.isEmpty()) {
             DtEdicionEvento sinEd = new DtEdicionEvento();
             sinEd.setNombre("No hay Ediciones");
             comboBoxEdiciones.addItem(sinEd);
             limpiarYAgregarNoHayTipo();
         } else {
             ediciones.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
             
             DtEdicionEvento placeholder = new DtEdicionEvento();
             placeholder.setNombre("Seleccione una Edición...");
             comboBoxEdiciones.addItem(placeholder);
             for (DtEdicionEvento edicion : ediciones) {
                 comboBoxEdiciones.addItem(edicion);
             }
         }

     } catch (Exception e) {
         JOptionPane.showMessageDialog(this, "Error al cargar Ediciones: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         DtEdicionEvento error = new DtEdicionEvento();
         error.setNombre("Error al cargar Ediciones");
         comboBoxEdiciones.addItem(error);
         limpiarYAgregarNoHayTipo(); 
     }
 }

 public void cargarTiposRegistro(DtEdicionEvento edicion) {
     comboBoxTipos.removeAllItems();

     DtEvento evento = (DtEvento) comboBoxEventos.getSelectedItem();

     if (evento == null || evento.getNombre() == null ||
         evento.getNombre().startsWith("Seleccione") ||
         evento.getNombre().startsWith("No hay") ||
         evento.getNombre().startsWith("Error")) {
         limpiarYAgregarPlaceholderTipo(); 
         return;
     }

     try {
         DtTipoRegistroArray array = publi.listarTiposRegistro(evento.getNombre(), edicion.getNombre());
         List<DtTipoRegistro> tipos = (array != null && array.getItem() != null)
                 ? array.getItem()
                 : java.util.Collections.emptyList();

         if (tipos.isEmpty()) {
             limpiarYAgregarNoHayTipo();
         } else {
             tipos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
             
             DtTipoRegistro placeholder = new DtTipoRegistro();
             placeholder.setNombre("Seleccione un Tipo de Registro...");
             comboBoxTipos.addItem(placeholder);
             for (DtTipoRegistro tipo : tipos) {
                 comboBoxTipos.addItem(tipo);
             }
         }

     } catch (Exception e) {
         JOptionPane.showMessageDialog(this, "Error al cargar Tipos de Registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         DtTipoRegistro error = new DtTipoRegistro();
         error.setNombre("Error al cargar Tipos de Registro");
         comboBoxTipos.addItem(error);
     }
 }

    private class EventoCellRenderer extends JLabel implements ListCellRenderer<DtEvento> {
        public EventoCellRenderer() { setOpaque(true); }
        public Component getListCellRendererComponent(JList<? extends DtEvento> list, DtEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            return this;
        }
    }

    private class EdicionCellRenderer extends JLabel implements ListCellRenderer<DtEdicionEvento> {
        public EdicionCellRenderer() { setOpaque(true); }
        public Component getListCellRendererComponent(JList<? extends DtEdicionEvento> list, DtEdicionEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            return this;
        }
    }

    private class TipoRegistroCellRenderer extends JLabel implements ListCellRenderer<DtTipoRegistro> {
        public TipoRegistroCellRenderer() { setOpaque(true); }
        public Component getListCellRendererComponent(JList<? extends DtTipoRegistro> list, DtTipoRegistro value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            return this;
        }
    }
}
