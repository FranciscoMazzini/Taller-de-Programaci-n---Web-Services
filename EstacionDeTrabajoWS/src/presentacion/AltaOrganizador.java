package presentacion;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import javax.swing.JTextArea;
import javax.swing.JPasswordField;

public class AltaOrganizador extends JInternalFrame {
  private JTextField textFieldNombre;
  private JTextField textFieldNickname;
  private JTextField textFieldEmail;
  private JTextField textFieldLink;
  private JTextArea textAreaDescripcion;
  private Publicador publi;
  private JPasswordField confPasswordField;
  private JPasswordField passwordField;

  public AltaOrganizador(Publicador Publi) {
    publi = Publi;
    setTitle("Registro de Organizador");
    getContentPane().setLayout(null);
    setResizable(true);
    setIconifiable(true);
    setMaximizable(true);
    setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    setClosable(true);
    
    // Se limpia al cerrar.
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
    textFieldNombre.setBounds(123, 31, 263, 19);
    getContentPane().add(textFieldNombre);
    textFieldNombre.setColumns(10);

    JLabel lblNewLabel_1 = new JLabel("NickName:");
    lblNewLabel_1.setBounds(12, 12, 84, 15);
    getContentPane().add(lblNewLabel_1);

    textFieldNickname = new JTextField();
    textFieldNickname.setBounds(123, 9, 263, 19);
    getContentPane().add(textFieldNickname);
    textFieldNickname.setColumns(10);

    JLabel lblNewLabel_2 = new JLabel("Email:");
    lblNewLabel_2.setBounds(12, 58, 70, 15);
    getContentPane().add(lblNewLabel_2);

    textFieldEmail = new JTextField();
    textFieldEmail.setBounds(123, 55, 263, 20);
    getContentPane().add(textFieldEmail);
    textFieldEmail.setColumns(10);

    JButton btnNewButton = new JButton("Confirmar");
    btnNewButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        cmdRegistroUsuarioActionPerformed(arg0);
      }
    });
    btnNewButton.setBounds(65, 286, 161, 25);
    getContentPane().add(btnNewButton);

    JLabel lblNewLabel_5 = new JLabel("Descripción:");
    lblNewLabel_5.setBounds(12, 168, 99, 15);
    getContentPane().add(lblNewLabel_5);

    JButton btnNewButton_1 = new JButton("Cancelar");
    btnNewButton_1.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent arg0) {
        setVisible(false);
        limpiarFormulario();
      }
    });
    btnNewButton_1.setBounds(225, 286, 161, 25);
    getContentPane().add(btnNewButton_1);

    this.textAreaDescripcion = new JTextArea();
    textAreaDescripcion.setBounds(12, 187, 374, 77);
    getContentPane().add(textAreaDescripcion);

    JLabel lblNewLabel_3 = new JLabel("Link Web:");
    lblNewLabel_3.setBounds(12, 85, 70, 15);
    getContentPane().add(lblNewLabel_3);

    textFieldLink = new JTextField();
    textFieldLink.setBounds(123, 82, 263, 19);
    getContentPane().add(textFieldLink);
    textFieldLink.setColumns(10);
    
    JLabel password = new JLabel("Contraseña:");
    password.setBounds(12, 112, 84, 16);
    getContentPane().add(password);
    
    JLabel confPassword = new JLabel("Confirmación:");
    confPassword.setBounds(12, 140, 99, 16);
    getContentPane().add(confPassword);
    
    confPasswordField = new JPasswordField();
    confPasswordField.setBounds(123, 135, 263, 26);
    getContentPane().add(confPasswordField);
    
    passwordField = new JPasswordField();
    passwordField.setBounds(123, 107, 263, 26);
    getContentPane().add(passwordField);
  }

  //evento de darle a confirmar
  protected void cmdRegistroUsuarioActionPerformed(ActionEvent arg0) {
    try {
        // Obtengo datos de los controles Swing
        String nickname = this.textFieldNickname.getText();
        String nombre = this.textFieldNombre.getText();
        String email = this.textFieldEmail.getText();
        String link = this.textFieldLink.getText();
        //como poner link es opcional, para poder dar de alta aunque no ponga nada en link
       
        String descripcion = this.textAreaDescripcion.getText();
        String password = new String(this.passwordField.getPassword());
        String confPassword = new String(this.confPasswordField.getPassword());
        
        if (confPassword.equals(password)) {
        	publi.altaOrganizador(nickname, nombre, email, password, "img/dafault-user.png", link, descripcion);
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
    }
  }

  private void limpiarFormulario() {
    textFieldNombre.setText("");
    textFieldNickname.setText("");
    textFieldEmail.setText("");
    textFieldLink.setText(" ");
    textAreaDescripcion.setText("");
    passwordField.setText("");
    confPasswordField.setText("");
  }
}
