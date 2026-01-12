package presentacion;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.awt.Color;
import javax.swing.JPasswordField;

import servidor.Publicador;
import servidor.DtAsistente;
import servidor.DtOrganizador;
import servidor.DtUsuario;
import servidor.DtUsuarioArray;
import servidor.ExcepcionGeneral_Exception;


@SuppressWarnings("serial")
public class ModificarDatosUsuario extends JInternalFrame {

    private JComboBox<DtUsuario> comboBoxUsuarios;
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldEmail;
    private JTextField textFieldNickname;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldLink;
    private JTextField textFieldDia;
    private JTextField textFieldMes;
    private JTextField textFieldAnio;

    private JLabel lblDia, lblMes, lblAnio; 
    private JScrollPane scrollPaneDescripcion; 

    private JLabel lblApellido;
    private JLabel lblFechaNac;
    private JLabel lblDescripcion;
    private JLabel lblLink;

    private DtUsuario usuarioSeleccionado;
    private JPasswordField passActual;
    private JPasswordField passNueva;
    private JPasswordField passConf;
    
    private Publicador publicador; 

    private class UsuarioCellRenderer extends JLabel implements ListCellRenderer<DtUsuario> {
        public UsuarioCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtUsuario> list, DtUsuario value, int index, boolean isSelected, boolean cellHasFocus) {
            String text = (value != null && value.getNickname() != null) ? value.getNickname() : "Seleccione un usuario...";
            setText(text);
            
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            return this;
        }
    }


    public ModificarDatosUsuario(Publicador Publi) { 
        this.publicador = Publi;
        
        setTitle("Modificar Datos de Usuario");
        setClosable(true);
        setMaximizable(true);
        setIconifiable(true);
        setResizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        getContentPane().setLayout(null);
        setSize(452, 503); 

        JLabel lblSeleccioneUsuario = new JLabel("Seleccione un usuario:");
        lblSeleccioneUsuario.setBounds(12, 12, 150, 15);
        getContentPane().add(lblSeleccioneUsuario);

        comboBoxUsuarios = new JComboBox<>();
        comboBoxUsuarios.setBounds(170, 7, 250, 24);
        getContentPane().add(comboBoxUsuarios);
        
        comboBoxUsuarios.setRenderer(new UsuarioCellRenderer());

        JSeparator separator = new JSeparator();
        separator.setBounds(12, 70, 408, 2);
        getContentPane().add(separator);

        JLabel lblNickname = new JLabel("NickName:");
        lblNickname.setBounds(12, 80, 100, 15);
        getContentPane().add(lblNickname);

        textFieldNickname = new JTextField();
        textFieldNickname.setBackground(new Color(212, 212, 212));
        textFieldNickname.setEditable(false);
        textFieldNickname.setBounds(120, 80, 300, 19);
        getContentPane().add(textFieldNickname);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(12, 105, 100, 15);
        getContentPane().add(lblEmail);

        textFieldEmail = new JTextField();
        textFieldEmail.setBackground(new Color(212, 212, 212));
        textFieldEmail.setEditable(false);
        textFieldEmail.setBounds(120, 105, 300, 19);
        getContentPane().add(textFieldEmail);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(12, 130, 100, 15);
        getContentPane().add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setBounds(120, 130, 300, 19);
        getContentPane().add(textFieldNombre);

        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(12, 155, 100, 19); 
        getContentPane().add(lblApellido);

        textFieldApellido = new JTextField();
        textFieldApellido.setBounds(120, 155, 300, 19);
        getContentPane().add(textFieldApellido);

        lblFechaNac = new JLabel("Fecha Nac.:");
        lblFechaNac.setBounds(12, 180, 100, 19); 
        getContentPane().add(lblFechaNac);
        
        lblDia = new JLabel("día:");
        lblDia.setBounds(100, 180, 25, 19); 
        getContentPane().add(lblDia);
        textFieldDia = new JTextField();
        textFieldDia.setBounds(125, 180, 30, 19); 
        getContentPane().add(textFieldDia);

        lblMes = new JLabel("mes:");
        lblMes.setBounds(165, 180, 30, 19); 
        getContentPane().add(lblMes);
        textFieldMes = new JTextField();
        textFieldMes.setBounds(195, 180, 30, 19); 
        getContentPane().add(textFieldMes);

        lblAnio = new JLabel("año:");
        lblAnio.setBounds(235, 180, 30, 19); 
        getContentPane().add(lblAnio);
        textFieldAnio = new JTextField();
        textFieldAnio.setBounds(265, 180, 45, 19); 
        getContentPane().add(textFieldAnio);


        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(12, 155, 100, 15);
        getContentPane().add(lblDescripcion);

        textAreaDescripcion = new JTextArea();
        scrollPaneDescripcion = new JScrollPane(textAreaDescripcion); 
        scrollPaneDescripcion.setBounds(120, 155, 300, 60);
        getContentPane().add(scrollPaneDescripcion); 

        lblLink = new JLabel("Link Web:");
        lblLink.setBounds(12, 220, 100, 15);
        getContentPane().add(lblLink);

        textFieldLink = new JTextField();
        textFieldLink.setBounds(120, 220, 300, 19);
        getContentPane().add(textFieldLink);
        
        JLabel lblContrasenaActual = new JLabel("Contraseña actual:");
        lblContrasenaActual.setBounds(12, 255, 148, 26); 
        getContentPane().add(lblContrasenaActual);
        
        passActual = new JPasswordField();
        passActual.setBounds(160, 251, 260, 26); 
        getContentPane().add(passActual);

        JLabel lblNueva = new JLabel("Nueva Contraseña:");
        lblNueva.setBounds(12, 283, 148, 26); 
        getContentPane().add(lblNueva);
        
        passNueva = new JPasswordField();
        passNueva.setBounds(160, 278, 260, 26); 
        getContentPane().add(passNueva);

        JLabel lblConfirmar = new JLabel("Confrimar Contraseña:");
        lblConfirmar.setBounds(12, 307, 142, 26); 
        getContentPane().add(lblConfirmar);
        
        passConf = new JPasswordField();
        passConf.setBounds(160, 302, 260, 26); 
        getContentPane().add(passConf);
        
        JButton btnAceptar = new JButton("Confirmar");
        btnAceptar.setBounds(220, 347, 100, 25);
        getContentPane().add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(320, 347, 100, 25);
        getContentPane().add(btnCancelar);
        
        setAsistenteFieldsVisible(false);
        setOrganizadorFieldsVisible(false);

        comboBoxUsuarios.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DtUsuario seleccionado = (DtUsuario) comboBoxUsuarios.getSelectedItem();
                
                if (seleccionado != null && seleccionado.getNickname() != null &&
                    !"Seleccione un usuario...".equals(seleccionado.getNickname()) &&
                    !"No hay usuarios".equals(seleccionado.getNickname())) {
                    seleccionarUsuario(seleccionado.getNickname());
                } else {
                    limpiarFormulario();
                    usuarioSeleccionado = null;
                }
            }
        });

        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                aceptarCambios();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarFormularioCompleto();
                setVisible(false);
            }
        });
        
        addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                limpiarFormularioCompleto();
            }
        });
    }

    public void cargarUsuarios() {
        comboBoxUsuarios.removeAllItems();
        
        try {
            DtUsuarioArray wrapper = publicador.listarUsuarios();
            List<DtUsuario> usuariosList = (wrapper != null && wrapper.getItem() != null)
                ? wrapper.getItem().stream()
                                    .filter(u -> u.getNickname() != null)
                                    .collect(Collectors.toList())
                : Collections.emptyList();
            
            if (usuariosList.isEmpty()) {
                DtUsuario noUsuarios = new DtUsuario();
                noUsuarios.setNickname("No hay usuarios");
                comboBoxUsuarios.addItem(noUsuarios);
            } else {
                DtUsuario placeholder = new DtUsuario();
                placeholder.setNickname("Seleccione un usuario...");
                comboBoxUsuarios.addItem(placeholder);
                
                Collections.sort(usuariosList, (u1, u2) -> u1.getNickname().compareToIgnoreCase(u2.getNickname()));
                
                for (DtUsuario u : usuariosList) {
                    comboBoxUsuarios.addItem(u);
                }
            }
            
            comboBoxUsuarios.setSelectedIndex(0);
            limpiarFormulario();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            
            DtUsuario errorUsuario = new DtUsuario();
            errorUsuario.setNickname("Error al cargar usuarios");
            comboBoxUsuarios.addItem(errorUsuario);
        }
    }

    private void seleccionarUsuario(String nickname) {
        try {
            usuarioSeleccionado = publicador.consultarUsuario(nickname);
            if (usuarioSeleccionado != null) {
                llenarDatosUsuario();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el usuario: " + nickname, "Error", JOptionPane.ERROR_MESSAGE);
                limpiarFormularioCompleto();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al consultar usuario: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            limpiarFormularioCompleto();
        }
    }

    private void llenarDatosUsuario() {
        limpiarFormulario();
        textFieldNickname.setText(usuarioSeleccionado.getNickname());
        textFieldEmail.setText(usuarioSeleccionado.getEmail());
        textFieldNombre.setText(usuarioSeleccionado.getNombre());

        if (usuarioSeleccionado instanceof DtAsistente) {
            DtAsistente asistente = (DtAsistente) usuarioSeleccionado;
            setAsistenteFieldsVisible(true);
            setOrganizadorFieldsVisible(false); 
            
            textFieldApellido.setText(asistente.getApellido());
            
            try {
                String fechaNacStr = publicador.obtenerFechaNacimiento(asistente.getNickname());
                
                if (fechaNacStr != null && !fechaNacStr.isEmpty()) {
                    String[] partes = fechaNacStr.split("-");
                    if (partes.length == 3) {
                        textFieldAnio.setText(partes[0]);
                        textFieldMes.setText(partes[1]);
                        textFieldDia.setText(partes[2]);
                    } 
                }
            } catch (Exception e) {
                System.err.println("Error al obtener fecha de nacimiento del WS: " + e.getMessage());
            }

        } else if (usuarioSeleccionado instanceof DtOrganizador) {
            DtOrganizador organizador = (DtOrganizador) usuarioSeleccionado;
            setAsistenteFieldsVisible(false); 
            setOrganizadorFieldsVisible(true);
            
            textAreaDescripcion.setText(organizador.getDescripcion());
            textFieldLink.setText(organizador.getLinkWeb());
        }
    }

    private void aceptarCambios() {
        if (usuarioSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String nickname = usuarioSeleccionado.getNickname();
            
            publicador.modificarNombre(nickname, textFieldNombre.getText());
            
            if (passActual.getText().isEmpty() && (!passNueva.getText().isEmpty() || !passConf.getText().isEmpty())){
                JOptionPane.showMessageDialog(this, "Debe ingresar la contraseña actual para poder modificar la contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!passActual.getText().isEmpty() && (passNueva.getText().isEmpty() || passConf.getText().isEmpty())){
                JOptionPane.showMessageDialog(this, "Debe ingresar una nueva contraseña y su confirmación para poder modificar la contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!passActual.getText().isEmpty() && !passNueva.getText().isEmpty() && !passConf.getText().isEmpty()){
                publicador.modificarPassword(nickname, passActual.getText(), passNueva.getText(), passConf.getText());
            }
            
            if (usuarioSeleccionado instanceof DtAsistente) {
                publicador.modificarApellido(nickname, textFieldApellido.getText());
                
                LocalDate fechaNac = validarYParsearFecha(textFieldDia.getText(), textFieldMes.getText(), textFieldAnio.getText());
                String fechaNacStr = fechaNac.toString();
                
                publicador.modificarFechaNac(nickname, fechaNacStr);

            } else if (usuarioSeleccionado instanceof DtOrganizador) {
                publicador.modificarDescripcion(nickname, textAreaDescripcion.getText());
                publicador.modificarLinkWeb(nickname, textFieldLink.getText());
            }

            JOptionPane.showMessageDialog(this, "Usuario modificado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormularioCompleto();
            setVisible(false);

        } catch (ExcepcionGeneral_Exception e) { 
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private LocalDate validarYParsearFecha(String diaStr, String mesStr, String anioStr) throws Exception {
        if (diaStr.isEmpty() || mesStr.isEmpty() || anioStr.isEmpty())
            throw new IllegalArgumentException("La fecha de nacimiento no puede tener campos vacíos."); 

        try {
            int dia = Integer.parseInt(diaStr);
            int mes = Integer.parseInt(mesStr);
            int anio = Integer.parseInt(anioStr);
            return LocalDate.of(anio, mes, dia);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La fecha debe ser numérica.");
        } catch (java.time.DateTimeException e) {
            throw new IllegalArgumentException("La fecha ingresada no es válida.");
        }
    }

    private void limpiarFormulario() {
        textFieldNickname.setText("");
        textFieldEmail.setText("");
        textFieldNombre.setText("");
        textFieldApellido.setText("");
        textFieldDia.setText("");
        textFieldMes.setText("");
        textFieldAnio.setText("");
        textAreaDescripcion.setText("");
        textFieldLink.setText("");
        passActual.setText("");
        passNueva.setText("");
        passConf.setText("");
        setAsistenteFieldsVisible(false);
        setOrganizadorFieldsVisible(false);
    }

    private void limpiarFormularioCompleto() {
        limpiarFormulario();
        usuarioSeleccionado = null;
        if (comboBoxUsuarios.getItemCount() > 0) {
            comboBoxUsuarios.setSelectedIndex(0);
        }
    }

    private void setAsistenteFieldsVisible(boolean visible) {
        lblApellido.setVisible(visible);
        textFieldApellido.setVisible(visible);
        lblFechaNac.setVisible(visible);
        
        if (lblDia != null) lblDia.setVisible(visible);
        if (lblMes != null) lblMes.setVisible(visible);
        if (lblAnio != null) lblAnio.setVisible(visible);
        
        textFieldDia.setVisible(visible);
        textFieldMes.setVisible(visible);
        textFieldAnio.setVisible(visible);
    }

    private void setOrganizadorFieldsVisible(boolean visible) {
        lblDescripcion.setVisible(visible);
        
        if (scrollPaneDescripcion != null) {
            scrollPaneDescripcion.setVisible(visible);
        }
        
        lblLink.setVisible(visible);
        textFieldLink.setVisible(visible);
    }
}