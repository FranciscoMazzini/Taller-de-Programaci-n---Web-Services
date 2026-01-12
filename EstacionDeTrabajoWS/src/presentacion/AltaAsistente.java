package presentacion;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;

import servidor.DtInstitucion;
import servidor.Publicador;
import servidor.DtInstitucionArray;
import servidor.ExcepcionGeneral_Exception;
import javax.swing.JPasswordField;

public class AltaAsistente extends JInternalFrame {
    private Publicador publi;
    private JTextField textFieldNombre;
    private JTextField textFieldNickname;
    private JTextField textFieldApellido;
    private JTextField textFieldEmail;
    private JTextField textFieldDia;
    private JTextField textFieldMes;
    private JTextField textFieldAnio;
    private JComboBox<DtInstitucion> comboBoxInstituciones;
    private JPasswordField passwordField;
    private JPasswordField confPasswordField;

    public AltaAsistente(Publicador Publi) {
        publi = Publi;
        setTitle("Registro de Asistente");
        getContentPane().setLayout(null);
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        
        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
              limpiarFormulario();
            }
          });
        
        JLabel lblNewLabel = new JLabel("Nombre:");
        lblNewLabel.setBounds(12, 33, 84, 17);
        getContentPane().add(lblNewLabel);

        textFieldNombre = new JTextField();
        textFieldNombre.setBounds(108, 31, 263, 19);
        getContentPane().add(textFieldNombre);
        textFieldNombre.setColumns(10);

        JLabel lblNewLabel_1 = new JLabel("NickName:");
        lblNewLabel_1.setBounds(12, 12, 84, 15);
        getContentPane().add(lblNewLabel_1);

        textFieldNickname = new JTextField();
        textFieldNickname.setBounds(107, 9, 263, 19);
        getContentPane().add(textFieldNickname);
        textFieldNickname.setColumns(10);

        JLabel lblNewLabel_3 = new JLabel("Apellido:");
        lblNewLabel_3.setBounds(12, 55, 70, 17);
        getContentPane().add(lblNewLabel_3);

        textFieldApellido = new JTextField();
        textFieldApellido.setBounds(107, 53, 263, 19);
        getContentPane().add(textFieldApellido);
        textFieldApellido.setColumns(10);

        JLabel lblNewLabel_2 = new JLabel("Email:");
        lblNewLabel_2.setBounds(12, 78, 70, 15);
        getContentPane().add(lblNewLabel_2);

        textFieldEmail = new JTextField();
        textFieldEmail.setBounds(107, 75, 263, 19);
        getContentPane().add(textFieldEmail);
        textFieldEmail.setColumns(10);

        JLabel lblNewLabel_4 = new JLabel("Fecha Nacimiento:");
        lblNewLabel_4.setBounds(12, 151, 155, 17);
        getContentPane().add(lblNewLabel_4);

        JLabel lblNewLabel_5 = new JLabel("Institución:");
        lblNewLabel_5.setBounds(12, 180, 84, 15);
        getContentPane().add(lblNewLabel_5);

        JLabel lblNewLabel_6 = new JLabel("día");
        lblNewLabel_6.setBounds(153, 152, 32, 15);
        getContentPane().add(lblNewLabel_6);

        textFieldDia = new JTextField();
        textFieldDia.setBounds(179, 149, 32, 19);
        getContentPane().add(textFieldDia);
        textFieldDia.setColumns(10);

        JLabel lblNewLabel_7 = new JLabel("mes");
        lblNewLabel_7.setBounds(214, 152, 40, 15);
        getContentPane().add(lblNewLabel_7);

        textFieldMes = new JTextField();
        textFieldMes.setBounds(250, 149, 32, 19);
        getContentPane().add(textFieldMes);
        textFieldMes.setColumns(10);

        JLabel lblNewLabel_8 = new JLabel("año");
        lblNewLabel_8.setBounds(288, 152, 32, 15);
        getContentPane().add(lblNewLabel_8);

        textFieldAnio = new JTextField();
        textFieldAnio.setBounds(324, 149, 47, 19);
        getContentPane().add(textFieldAnio);
        textFieldAnio.setColumns(10);

        comboBoxInstituciones = new JComboBox<DtInstitucion>();
        comboBoxInstituciones.setBounds(108, 176, 263, 24);
        getContentPane().add(comboBoxInstituciones);
        cargarInstituciones();
        
        JLabel password = new JLabel("Contraseña:");
        password.setBounds(12, 101, 84, 16);
        getContentPane().add(password);
        
        JLabel confPassword = new JLabel("Confirmación:");
        confPassword.setBounds(12, 129, 96, 16);
        getContentPane().add(confPassword);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(108, 96, 263, 26);
        getContentPane().add(passwordField);
        
        confPasswordField = new JPasswordField();
        confPasswordField.setBounds(108, 124, 263, 26);
        getContentPane().add(confPasswordField);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                setVisible(false);
                limpiarFormulario();
                comboBoxInstituciones.removeAllItems();
            }
        });
        btnCancelar.setBounds(194, 212, 161, 25);
        getContentPane().add(btnCancelar);

        JButton btnConfirmar = new JButton("Confirmar");
        btnConfirmar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                cmdRegistroUsuarioActionPerformed(arg0);
            }
        });
        btnConfirmar.setBounds(24, 212, 161, 25);
        getContentPane().add(btnConfirmar);
        
    }

    //evento de darle a confirmar
    protected void cmdRegistroUsuarioActionPerformed(ActionEvent arg0) {
        try {
            // Obtengo datos de los controles Swing
            String nombreU = this.textFieldNombre.getText();
            String apellidoU = this.textFieldApellido.getText();
            String email = this.textFieldEmail.getText();
            String nicknameU = this.textFieldNickname.getText();
            String diaStr = this.textFieldDia.getText();
            String mesStr = this.textFieldMes.getText();
            String anioStr = this.textFieldAnio.getText();

            LocalDate fnac = validarYParsearFecha(diaStr, mesStr, anioStr);

            DtInstitucion institucionSeleccionada = (DtInstitucion) comboBoxInstituciones.getSelectedItem();
            String nombreInstitucion = null;
            if (institucionSeleccionada != null && !"Ninguna".equals(institucionSeleccionada.getNombre()))
                nombreInstitucion = institucionSeleccionada.getNombre();
            
            String password = new String(this.passwordField.getPassword());
            String confPassword = new String(this.confPasswordField.getPassword());
            
        
            if (confPassword.equals(password)) {
            	String fecha = fnac.toString();
            	publi.altaAsistente(nicknameU, nombreU, email, password, "img/dafault-user.png", apellidoU, fecha, nombreInstitucion);
            	JOptionPane.showMessageDialog(this, "El usuario se creo con exito", "Registrar Usuario", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
                setVisible(false);
            }else {
            	JOptionPane.showMessageDialog(this,
            			"Las contraseñas no coinciden.", null,
            			JOptionPane.ERROR_MESSAGE);
            			confPasswordField.setText("");
            }
            
        } catch (ExcepcionGeneral_Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error en el registro", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
        	JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en el registro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LocalDate validarYParsearFecha(String diaStr, String mesStr, String anioStr) {
        if (diaStr.isEmpty() || mesStr.isEmpty() || anioStr.isEmpty())
            throw new IllegalArgumentException("La fecha no puede tener campos vacíos.");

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
        textFieldNombre.setText("");
        textFieldNickname.setText("");
        textFieldApellido.setText("");
        textFieldEmail.setText("");
        textFieldDia.setText("");
        textFieldMes.setText("");
        textFieldAnio.setText("");
        passwordField.setText("");
        confPasswordField.setText("");
        comboBoxInstituciones.setSelectedIndex(0);
    }

    public void cargarInstituciones() {
        comboBoxInstituciones.removeAllItems();
        try {
            DtInstitucionArray wrapper = publi.listarInstituciones();
            DtInstitucion[] instituciones = (wrapper != null && wrapper.getItem() != null)
                    ? wrapper.getItem().toArray(new DtInstitucion[0])
                    : new DtInstitucion[0];
            if (instituciones != null) {
                for (DtInstitucion inst : instituciones) {
                    comboBoxInstituciones.addItem(inst);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar instituciones desde el servidor.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    
        comboBoxInstituciones.addItem(null); // placeholder
        comboBoxInstituciones.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(
                    javax.swing.JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    setText("Seleccionar institución...");
                } else if (value instanceof DtInstitucion) {
                    setText(((DtInstitucion) value).getNombre());
                }
                return this;
            }
        });
    }


}