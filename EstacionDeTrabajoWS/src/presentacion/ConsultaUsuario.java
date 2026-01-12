package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.ListCellRenderer;
import javax.swing.JLabel;
import java.awt.Component;
import java.awt.Rectangle;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import java.util.List;
import java.util.Comparator;
import javax.swing.JOptionPane;

import servidor.*;

public class ConsultaUsuario extends JInternalFrame {

    private JComboBox<DtUsuario> comboBoxUsuarios;
    // Referencia al frame principal, aunque no se usa en el constructor en este ejemplo
    // private Principal principal; 

    public ConsultaUsuario(Principal Principal) {
        // this.principal = Principal; // Descomentar si usas la referencia principal
        
        getContentPane().setLayout(null);
        comboBoxUsuarios = new JComboBox<DtUsuario>();
        comboBoxUsuarios.setBounds(40, 43, 263, 24);

        // RENDERIZADOR PERSONALIZADO
        comboBoxUsuarios.setRenderer(new UsuarioCellRenderer());
        getContentPane().add(comboBoxUsuarios);

        setNormalBounds(new Rectangle(40, 40, 500, 120));
        setResizable(true);
        setClosable(true);
        setMaximizable(true);
        setTitle("Consulta de Usuario");
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        JButton btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(81, 79, 175, 24);
        getContentPane().add(btnConfirmar);

        btnConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DtUsuario seleccionado = (DtUsuario) comboBoxUsuarios.getSelectedItem();
                
                // Si la selección no es válida (null o placeholder), salimos.
                if (seleccionado == null || seleccionado.getNickname() == null) {
                    return; 
                }

                String nickname = seleccionado.getNickname();

                if ("Seleccione un Usuario...".equals(nickname) || 
                    "No hay ningún Usuario".equals(nickname) ||
                    "Error al cargar usuarios".equals(nickname)) {
                    
                    JOptionPane.showMessageDialog(ConsultaUsuario.this, "Debe seleccionar un usuario válido.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return; 
                }

                // Llamar a la función de la Principal correspondiente
                if (seleccionado instanceof DtAsistente) {
                    Principal.mostrarInformacionAsistente((DtAsistente) seleccionado);
                } else if (seleccionado instanceof DtOrganizador) {
                    Principal.mostrarInformacionOrganizador((DtOrganizador) seleccionado);
                }
            }
        });
    }

    // ===============================
    // Método para cargar los usuarios
    // ===============================
    public void cargarUsuarios() {
        comboBoxUsuarios.removeAllItems();

        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();

            DtUsuarioArray usuariosArray = port.listarUsuarios();
            
            // Si la lista de items es nula o vacía
            List<DtUsuario> usuarios = (usuariosArray != null && usuariosArray.getItem() != null)
                ? usuariosArray.getItem()
                : java.util.Collections.emptyList();

            if (usuarios.isEmpty()) {
                DtUsuario noUser = new DtUsuario();
                noUser.setNickname("No hay ningún Usuario");
                comboBoxUsuarios.addItem(noUser);
                comboBoxUsuarios.setEnabled(false);
                return;
            }

            // ----------------------------------------------------
            // APLICACIÓN DE LA ORDENACIÓN (A-Z, ignorando case)
            // ----------------------------------------------------
            usuarios.sort(new Comparator<DtUsuario>() {
                @Override
                public int compare(DtUsuario u1, DtUsuario u2) {
                    // Manejo de nulos seguro, aunque DtUsuario no debería ser nulo aquí
                    if (u1 == null || u1.getNickname() == null) return (u2 == null || u2.getNickname() == null) ? 0 : 1;
                    if (u2 == null || u2.getNickname() == null) return -1;
                    
                    // Ordena por nickname sin distinguir mayúsculas/minúsculas
                    return u1.getNickname().compareToIgnoreCase(u2.getNickname());
                }
            });
            // ----------------------------------------------------
            
            // Si hay usuarios
            comboBoxUsuarios.setEnabled(true);
            DtUsuario placeholder = new DtUsuario();
            placeholder.setNickname("Seleccione un Usuario...");
            comboBoxUsuarios.addItem(placeholder);

            for (DtUsuario u : usuarios) {
                comboBoxUsuarios.addItem(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
            comboBoxUsuarios.removeAllItems();
            DtUsuario errorUser = new DtUsuario();
            errorUser.setNickname("Error al cargar usuarios");
            comboBoxUsuarios.addItem(errorUser);
            comboBoxUsuarios.setEnabled(false);
            JOptionPane.showMessageDialog(this, "Hubo un error al conectar con el servicio: " + e.getMessage(), "Error de Servicio", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ======================================
    // Renderizador de elementos del JComboBox
    // ======================================
    private class UsuarioCellRenderer extends JLabel implements ListCellRenderer<DtUsuario> {
        public UsuarioCellRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getListCellRendererComponent(
                javax.swing.JList<? extends DtUsuario> list,
                DtUsuario value,
                int index,
                boolean isSelected,
                boolean cellHasFocus) {

            if (value != null) {
                setText(value.getNickname());
            } else {
                setText("");
            }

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