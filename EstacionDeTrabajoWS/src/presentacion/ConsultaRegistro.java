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

import servidor.*;

@SuppressWarnings("serial")
public class ConsultaRegistro extends JInternalFrame {
    private JComboBox<DtUsuario> comboBoxUsuarios;
    private JList<DtRegistro> listRegistros;
    private JTextArea textAreaDetalles;
    
    // Almacenar el usuario seleccionado para usar su nickname
    private DtUsuario usuarioActual; 

    public ConsultaRegistro() {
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
        
        // ASIGNAR CELL RENDERER PARA USUARIOS
        comboBoxUsuarios.setRenderer(new UsuarioCellRenderer());

        comboBoxUsuarios.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Al seleccionar un usuario, actualizamos el usuario actual y cargamos sus registros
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
        
        // ASIGNAR CELL RENDERER PARA REGISTROS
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
        
        // Inicializar el usuario actual como null o placeholder
        usuarioActual = null;
    }
    
    /** Carga la lista de usuarios (asistentes) desde el servicio web. */
    public void cargarUsuarios() {
        comboBoxUsuarios.removeAllItems();
        listRegistros.setListData(new DtRegistro[0]);
        textAreaDetalles.setText("Seleccione un usuario y luego un registro para ver los detalles.");
        
        DtUsuario placeholder = new DtUsuario();
        placeholder.setNickname("Seleccione un usuario...");
        comboBoxUsuarios.addItem(placeholder);
        usuarioActual = placeholder;

        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            
            DtUsuarioArray dtUsuarios = port.listarAsistentes();
            
            List<DtUsuario> usuarios = (dtUsuarios != null && dtUsuarios.getItem() != null) 
                                       ? dtUsuarios.getItem() 
                                       : java.util.Collections.emptyList();
            
            if (usuarios.isEmpty()) {
                DtUsuario sinUsuarios = new DtUsuario();
                sinUsuarios.setNickname("No hay Asistentes");
                comboBoxUsuarios.addItem(sinUsuarios);
            } else {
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
    
    /** Carga los registros del usuario seleccionado desde el servicio web. */
    private void cargarRegistrosUsuario() {
        // Usamos usuarioActual que fue actualizado en el ActionListener
        DtUsuario usuarioSeleccionado = usuarioActual;
        
        // Validación de placeholder
        if (usuarioSeleccionado == null || usuarioSeleccionado.getNickname() == null ||
            usuarioSeleccionado.getNickname().startsWith("Seleccione") ||
            usuarioSeleccionado.getNickname().startsWith("No hay") ||
            usuarioSeleccionado.getNickname().startsWith("Error")) {
            
            listRegistros.setListData(new DtRegistro[0]);
            textAreaDetalles.setText("Seleccione un usuario válido para ver sus registros.");
            return;
        }
        
        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            
            DtRegistroArray dtRegistros = port.getRegistrosAsistente(usuarioSeleccionado.getNickname());
            
            List<DtRegistro> registros = (dtRegistros != null && dtRegistros.getItem() != null)
                                       ? dtRegistros.getItem()
                                       : java.util.Collections.emptyList();
            
            if (!registros.isEmpty()) {
                // Convertir List a array para JList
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
    
    /** Muestra los detalles del registro seleccionado, usando port.obtenerFechaRegistro(). */
    /** Muestra los detalles del registro seleccionado, usando port para todas las fechas. */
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
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            
            // 1. Obtener Fecha de Registro (por Usuario y Edición)
            fechaRegistroString = port.obtenerFechaRegistro(nickname, nombreEdicion);

            // 2. Obtener Fecha de Inicio de Edición (por Nombre de Edición)
            fechaInicioEdicion = port.obtenerFechaInicioEdicion(port.obtenerEventoDeEdicion(nombreEdicion), nombreEdicion);

            // 3. Obtener Fecha de Fin de Edición (por Nombre de Edición)
            fechaFinEdicion = port.obtenerFechaFinEdicion(port.obtenerEventoDeEdicion(nombreEdicion), nombreEdicion);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al obtener detalles del registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            // Si hay un error, dejamos las variables como "N/D" o con el valor parcial obtenido
            
            // Si el error ocurrió en la primera llamada (fechaRegistro), notificamos un error más general en la salida
            if (fechaRegistroString.equals("N/D")) {
                 fechaRegistroString = "Error al obtener fecha.";
            }
        }
        
        // Uso de format para JTextArea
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
    
    // --- CELL RENDERERS (Sin cambios) ---
    
    /** Renderer para mostrar el nickname en el JComboBox de DtUsuario. */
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

    /** Renderer para mostrar la Edición del evento en el JList de DtRegistro. */
    private class RegistroCellRenderer extends JLabel implements ListCellRenderer<DtRegistro> {
        public RegistroCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtRegistro> list, DtRegistro value, int index, boolean isSelected, boolean cellHasFocus) {
            String text;
            if (value != null && value.getEdicion() != null && value.getEdicion().getNombre() != null) {
                // Solo mostramos el nombre de la Edición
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
