package presentacion;

import interfaces.IControladorUsuario;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.Set;
import datatypes.DTUsuario;
import datatypes.DTAsistente;
import datatypes.DTOrganizador;
import excepciones.ExcepcionGeneral;
import java.awt.Color;
import javax.swing.JPasswordField;


public class ModificarDatosUsuario extends JInternalFrame {

    private IControladorUsuario controladorU;
    private JComboBox<DTUsuario> comboBoxUsuarios;
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldEmail;
    private JTextField textFieldNickname;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldLink;
    private JTextField textFieldDia;
    private JTextField textFieldMes;
    private JTextField textFieldAnio;

    private JLabel lblApellido;
    private JLabel lblFechaNac;
    private JLabel lblDescripcion;
    private JLabel lblLink;

    private DTUsuario usuarioSeleccionado;
    private JPasswordField passActual;
    private JPasswordField passNueva;
    private JPasswordField passConf;

    public ModificarDatosUsuario(IControladorUsuario ICU) {
        controladorU = ICU;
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

        // Campos de Asistente
        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(6, 157, 100, 15);
        getContentPane().add(lblApellido);

        textFieldApellido = new JTextField();
        textFieldApellido.setBounds(120, 155, 300, 19);
        getContentPane().add(textFieldApellido);

        lblFechaNac = new JLabel("Fecha Nac.:");
        lblFechaNac.setBounds(12, 180, 100, 15);
        getContentPane().add(lblFechaNac);
        
        textFieldDia = new JTextField();
        textFieldDia.setBounds(120, 180, 40, 19);
        getContentPane().add(textFieldDia);

        textFieldMes = new JTextField();
        textFieldMes.setBounds(170, 180, 40, 19);
        getContentPane().add(textFieldMes);

        textFieldAnio = new JTextField();
        textFieldAnio.setBounds(220, 180, 60, 19);
        getContentPane().add(textFieldAnio);


        // Campos de Organizador
        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(12, 155, 100, 15);
        getContentPane().add(lblDescripcion);

        textAreaDescripcion = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textAreaDescripcion);
        scrollPane.setBounds(120, 155, 300, 60);
        getContentPane().add(scrollPane);

        lblLink = new JLabel("Link Web:");
        lblLink.setBounds(12, 220, 100, 15);
        getContentPane().add(lblLink);

        textFieldLink = new JTextField();
        textFieldLink.setBounds(120, 220, 300, 19);
        getContentPane().add(textFieldLink);

        JButton btnAceptar = new JButton("Confirmar");
        btnAceptar.setBounds(220, 347, 100, 25);
        getContentPane().add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(320, 347, 100, 25);
        getContentPane().add(btnCancelar);
        
        JLabel Nueva = new JLabel("Nueva Contraseña:");
        Nueva.setBounds(12, 283, 148, 16);
        getContentPane().add(Nueva);
        
        JLabel lblNewLabel = new JLabel("Contraseña actual:");
        lblNewLabel.setBounds(12, 255, 126, 16);
        getContentPane().add(lblNewLabel);
        
        passActual = new JPasswordField();
        passActual.setBounds(162, 251, 260, 26);
        getContentPane().add(passActual);
        
        JLabel lblNewLabel_1 = new JLabel("Confrimar Contraseña:");
        lblNewLabel_1.setBounds(12, 307, 142, 16);
        getContentPane().add(lblNewLabel_1);
        
        passNueva = new JPasswordField();
        passNueva.setBounds(160, 278, 260, 26);
        getContentPane().add(passNueva);
        
        passConf = new JPasswordField();
        passConf.setBounds(160, 302, 262, 26);
        getContentPane().add(passConf);
        
        // Ocultar campos específicos al inicio
        setAsistenteFieldsVisible(false);
        setOrganizadorFieldsVisible(false);

        comboBoxUsuarios.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (comboBoxUsuarios.getSelectedItem() != null) {
                    seleccionarUsuario();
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
    }

    public void cargarUsuarios() {
        comboBoxUsuarios.removeAllItems();
        comboBoxUsuarios.addItem(DTUsuario.getNullInstance());
        try {
            Set<DTUsuario> usuarios = controladorU.listarUsuarios();
            for (DTUsuario u : usuarios) {
                comboBoxUsuarios.addItem(u);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void seleccionarUsuario() {
        String nickname = (String) comboBoxUsuarios.getSelectedItem().toString();
        if (nickname == null) {
            return;
        }
        usuarioSeleccionado = controladorU.consultarUsuario(nickname);
        if (usuarioSeleccionado != null) {
            llenarDatosUsuario();
        }
    }

    private void llenarDatosUsuario() {
        limpiarFormulario();
        textFieldNickname.setText(usuarioSeleccionado.getNickname());
        textFieldEmail.setText(usuarioSeleccionado.getEmail());
        textFieldNombre.setText(usuarioSeleccionado.getNombre());

        if (usuarioSeleccionado instanceof DTAsistente) {
            DTAsistente asistente = (DTAsistente) usuarioSeleccionado;
            setAsistenteFieldsVisible(true);
            setOrganizadorFieldsVisible(false);
            textFieldApellido.setText(asistente.getApellido());
            LocalDate fechaNac = asistente.getFechaNac();
            if (fechaNac != null) {
                textFieldDia.setText(String.valueOf(fechaNac.getDayOfMonth()));
                textFieldMes.setText(String.valueOf(fechaNac.getMonthValue()));
                textFieldAnio.setText(String.valueOf(fechaNac.getYear()));
            }
        } else if (usuarioSeleccionado instanceof DTOrganizador) {
            DTOrganizador organizador = (DTOrganizador) usuarioSeleccionado;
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
            controladorU.modificarNombre(nickname, textFieldNombre.getText());
            
            if (passActual.getText().equals("") && (!passNueva.getText().equals("") || !passConf.getText().equals(""))){
            	JOptionPane.showMessageDialog(this, "Debe ingresar la contraseña actual para poder modificar la contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
            	return;
            }
            if (!passActual.getText().equals("") && (!passNueva.getText().equals("") && !passConf.getText().equals(""))){
            	controladorU.modificarPassword(nickname, passActual.getText(), passNueva.getText(), passConf.getText());
            }
            if (!passActual.getText().equals("") && (passNueva.getText().equals("") || passConf.getText().equals(""))){
            	JOptionPane.showMessageDialog(this, "Debe ingresar una nueva contraseña y su confirmación para poder modificar la contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
            	return;
            }
            
            if (usuarioSeleccionado instanceof DTAsistente) {
                controladorU.modificarApellido(nickname, textFieldApellido.getText());
                LocalDate fechaNac = validarYParsearFecha(textFieldDia.getText(), textFieldMes.getText(), textFieldAnio.getText());
                controladorU.modificarFechaNac(nickname, fechaNac);
            } else if (usuarioSeleccionado instanceof DTOrganizador) {
                controladorU.modificarDescripcion(nickname, textAreaDescripcion.getText());
                controladorU.modificarLinkWeb(nickname, textFieldLink.getText());
            }

            JOptionPane.showMessageDialog(this, "Usuario modificado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormularioCompleto();
            setVisible(false);

        } catch (ExcepcionGeneral e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private LocalDate validarYParsearFecha(String diaStr, String mesStr, String anioStr) throws ExcepcionGeneral {
        if (diaStr.isEmpty() || mesStr.isEmpty() || anioStr.isEmpty())
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, "La fecha no puede tener campos vacios");

        try {
            int dia = Integer.parseInt(diaStr);
            int mes = Integer.parseInt(mesStr);
            int anio = Integer.parseInt(anioStr);
            return LocalDate.of(anio, mes, dia);
        } catch (NumberFormatException e) {
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, "La fecha debe ser numerica");
        } catch (java.time.DateTimeException e) {
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, "La fecha ingresada no es valida");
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
    }

    private void setAsistenteFieldsVisible(boolean visible) {
        lblApellido.setVisible(visible);
        textFieldApellido.setVisible(visible);
        lblFechaNac.setVisible(visible);
        textFieldDia.setVisible(visible);
        textFieldMes.setVisible(visible);
        textFieldAnio.setVisible(visible);
    }

    private void setOrganizadorFieldsVisible(boolean visible) {
        lblDescripcion.setVisible(visible);
        textAreaDescripcion.setVisible(visible);
        textAreaDescripcion.getParent().setVisible(visible); // JScrollPane
        lblLink.setVisible(visible);
        textFieldLink.setVisible(visible);
    }
}
