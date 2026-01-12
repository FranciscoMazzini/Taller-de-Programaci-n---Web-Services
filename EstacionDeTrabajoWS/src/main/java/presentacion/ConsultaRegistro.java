package presentacion;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ListCellRenderer;
import javax.swing.UIManager;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import servidor.Publicador;
import servidor.DtAsistente;
import servidor.DtRegistro;
import servidor.DtRegistroArray;
import servidor.DtUsuario;
import servidor.DtUsuarioArray;

@SuppressWarnings("serial")
public class ConsultaRegistro extends JInternalFrame {
    private Publicador publi;
    private JComboBox<DtUsuario> comboBoxUsuarios;
    private JList<DtRegistro> listRegistros;
    private JTextArea textAreaDetalles;
    
    private DtUsuario usuarioActual; 

    public ConsultaRegistro(Publicador Publi) {
    	publi = Publi;
        setTitle("Consulta de Registro");
        setClosable(true);
        setMaximizable(true);
        setIconifiable(true);
        setBounds(100, 100, 600, 400);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel lblSeleccioneUsuario = new JLabel("Seleccione un usuario:");
        lblSeleccioneUsuario.setBounds(10, 10, 150, 25);
        getContentPane().add(lblSeleccioneUsuario);

        comboBoxUsuarios = new JComboBox<>();
        comboBoxUsuarios.setBounds(170, 10, 400, 25);
        getContentPane().add(comboBoxUsuarios);
        
        comboBoxUsuarios.setRenderer(new UsuarioCellRenderer());

        comboBoxUsuarios.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                usuarioActual = (DtUsuario) comboBoxUsuarios.getSelectedItem();
                cargarRegistrosUsuario();
            }
        });

        JLabel lblRegistros = new JLabel("Registros del usuario:");
        lblRegistros.setBounds(10, 50, 150, 25);
        getContentPane().add(lblRegistros);

        JScrollPane scrollPaneRegistros = new JScrollPane();
        scrollPaneRegistros.setBounds(10, 80, 560, 100);
        getContentPane().add(scrollPaneRegistros);

        listRegistros = new JList<>();
        listRegistros.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        scrollPaneRegistros.setViewportView(listRegistros);
        
        listRegistros.setCellRenderer(new RegistroCellRenderer());

        listRegistros.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                mostrarDetallesRegistro();
            }
        });

        JLabel lblDetalles = new JLabel("Detalles del registro seleccionado:");
        lblDetalles.setBounds(10, 190, 250, 25);
        getContentPane().add(lblDetalles);

        JScrollPane scrollPaneDetalles = new JScrollPane();
        scrollPaneDetalles.setBounds(10, 220, 560, 120);
        getContentPane().add(scrollPaneDetalles);

        textAreaDetalles = new JTextArea();
        textAreaDetalles.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        textAreaDetalles.setEditable(false);
        textAreaDetalles.setLineWrap(true);
        textAreaDetalles.setWrapStyleWord(true);
        scrollPaneDetalles.setViewportView(textAreaDetalles);
        textAreaDetalles.setText("Seleccione un usuario y luego un registro para ver los detalles.");
        
        usuarioActual = null;
    }
    
    public void cargarUsuarios() {
        comboBoxUsuarios.removeAllItems();
        listRegistros.setListData(new DtRegistro[0]);
        textAreaDetalles.setText("Seleccione un usuario y luego un registro para ver los detalles.");
        
        

        try {
    
            DtUsuarioArray dtUsuarios = publi.listarAsistentes();
            
            List<DtUsuario> usuarios = (dtUsuarios != null && dtUsuarios.getItem() != null) ? dtUsuarios.getItem()  : java.util.Collections.emptyList();                  
            
            if (usuarios.isEmpty()) {
                DtUsuario sinUsuarios = new DtUsuario();
                sinUsuarios.setNickname("No hay Asistentes");
                comboBoxUsuarios.addItem(sinUsuarios);
            } else {
            	
            	DtUsuario placeholder = new DtUsuario();
                placeholder.setNickname("Seleccione un usuario...");
                comboBoxUsuarios.addItem(placeholder);
                usuarioActual = placeholder;
                
                usuarios.sort((a, b) -> a.getNickname().compareToIgnoreCase(b.getNickname()));
                for (DtUsuario usuario : usuarios) {
                    comboBoxUsuarios.addItem(usuario);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            DtUsuario error = new DtUsuario();
            error.setNickname("Error al cargar Asistentes");
            comboBoxUsuarios.addItem(error);
        }
    }
    
    private void cargarRegistrosUsuario() {
        DtUsuario usuarioSeleccionado = usuarioActual;
        
        if (usuarioSeleccionado == null || usuarioSeleccionado.getNickname() == null ||
            usuarioSeleccionado.getNickname().startsWith("Seleccione") ||
            usuarioSeleccionado.getNickname().startsWith("No hay") ||
            usuarioSeleccionado.getNickname().startsWith("Error")) {
            
            listRegistros.setListData(new DtRegistro[0]);
            textAreaDetalles.setText("Seleccione un usuario válido para ver sus registros.");
            return;
        }
        
        try {

            DtRegistroArray dtRegistros = publi.getRegistrosAsistente(usuarioSeleccionado.getNickname());
            
            List<DtRegistro> registros = (dtRegistros != null && dtRegistros.getItem() != null) ? dtRegistros.getItem() : java.util.Collections.emptyList();               
            
            if (!registros.isEmpty()) {
                DtRegistro[] arrayRegistros = registros.toArray(new DtRegistro[0]);
            	listRegistros.setListData(arrayRegistros);
            	listRegistros.setSelectedIndex(0); // Seleccionar el primero para mostrar detalles
            } else {
                listRegistros.setListData(new DtRegistro[0]);
                textAreaDetalles.setText("El usuario " + usuarioSeleccionado.getNickname() + " no tiene registros.");
                listRegistros.clearSelection();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            listRegistros.setListData(new DtRegistro[0]);
            textAreaDetalles.setText("Error al cargar registros para el usuario seleccionado.");
        }
    }
    
    private void mostrarDetallesRegistro() {
        DtRegistro registroSeleccionado = listRegistros.getSelectedValue();
        
        if (registroSeleccionado == null || usuarioActual == null || usuarioActual.getNickname() == null) {
            textAreaDetalles.setText("Seleccione un registro para ver sus detalles.");
            return;
        }

        String fechaRegistroString = "N/D";
        String fechaInicioEdicion = "N/D";
        String fechaFinEdicion = "N/D";
        
        String nickname = usuarioActual.getNickname();
        String nombreEdicion = registroSeleccionado.getEdicion().getNombre();

        try {

            fechaRegistroString = publi.obtenerFechaRegistro(nickname, nombreEdicion);

            fechaInicioEdicion = publi.obtenerFechaInicioEdicion(publi.obtenerEventoDeEdicion(nombreEdicion), nombreEdicion);

            fechaFinEdicion = publi.obtenerFechaFinEdicion(publi.obtenerEventoDeEdicion(nombreEdicion), nombreEdicion);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al obtener detalles del registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            
            if (fechaRegistroString.equals("N/D")) {
                 fechaRegistroString = "Error al obtener fecha.";
            }
        }
        
        String detalles = String.format(
            "Fecha de registro: %s\n" +
            "Costo: $%.2f\n" +
            "Edición del evento: %s\n" +
            "Período de la Edición: %s - %s",
            fechaRegistroString,
            registroSeleccionado.getCosto(),
            nombreEdicion,
            fechaInicioEdicion,
            fechaFinEdicion
        );
        
        textAreaDetalles.setText(detalles);
    }
    
    
    private class UsuarioCellRenderer extends JLabel implements ListCellRenderer<DtUsuario> {
        public UsuarioCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtUsuario> list, DtUsuario value, int index, boolean isSelected, boolean cellHasFocus) {
            String text = (value != null && value.getNickname() != null) ? value.getNickname() : "";
            setText(text);
            
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            return this;
        }
    }

    private class RegistroCellRenderer extends JLabel implements ListCellRenderer<DtRegistro> {
        public RegistroCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtRegistro> list, DtRegistro value, int index, boolean isSelected, boolean cellHasFocus) {
            String text;
            if (value != null && value.getEdicion() != null && value.getEdicion().getNombre() != null) {
                text = value.getEdicion().getNombre();
            } else {
                text = "Registro sin detalles";
            }
            setText(text);
            
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            return this;
        }
    }
}
