package presentacion;

import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;

import servidor.DtOrganizador;
import servidor.Publicador;
import servidor.PublicadorService;
import java.awt.Color;


public class ConsultaOrganizador extends JInternalFrame {
    private JTextField textFieldNombre;
    private JTextField textFieldNickname;
    private JTextField textFieldEmail;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldLink;
    
    public ConsultaOrganizador() {
        setTitle("Consulta de Organizador");
        getContentPane().setLayout(null);
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);

        JLabel lblNewLabel = new JLabel("Nombre:");
        lblNewLabel.setBounds(12, 33, 84, 17);
        getContentPane().add(lblNewLabel);

        textFieldNombre = new JTextField();
        textFieldNombre.setBackground(new Color(212, 212, 212));
        textFieldNombre.setEditable(false);
        textFieldNombre.setBounds(92, 32, 263, 19);
        getContentPane().add(textFieldNombre);
        textFieldNombre.setColumns(10);

        JLabel lblNewLabel_1 = new JLabel("NickName:");
        lblNewLabel_1.setBounds(12, 12, 84, 15);
        getContentPane().add(lblNewLabel_1);

        textFieldNickname = new JTextField();
        textFieldNickname.setBackground(new Color(212, 212, 212));
        textFieldNickname.setEditable(false);
        textFieldNickname.setBounds(92, 10, 263, 19);
        getContentPane().add(textFieldNickname);
        textFieldNickname.setColumns(10);

        JLabel lblNewLabel_2 = new JLabel("Email:");
        lblNewLabel_2.setBounds(12, 58, 70, 15);
        getContentPane().add(lblNewLabel_2);

        textFieldEmail = new JTextField();
        textFieldEmail.setBackground(new Color(212, 212, 212));
        textFieldEmail.setEditable(false);
        textFieldEmail.setBounds(92, 56, 263, 20);
        getContentPane().add(textFieldEmail);
        textFieldEmail.setColumns(10);

        JLabel lblNewLabel_5 = new JLabel("Descripción:");
        lblNewLabel_5.setBounds(12, 112, 99, 15);
        getContentPane().add(lblNewLabel_5);

        textAreaDescripcion = new JTextArea();
        textAreaDescripcion.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        textAreaDescripcion.setEditable(false);
        textAreaDescripcion.setBounds(12, 139, 343, 77);
        getContentPane().add(textAreaDescripcion);

        JLabel lblNewLabel_3 = new JLabel("Link Web:");
        lblNewLabel_3.setBounds(12, 85, 70, 15);
        getContentPane().add(lblNewLabel_3);

        textFieldLink = new JTextField();
        textFieldLink.setBackground(new Color(212, 212, 212));
        textFieldLink.setEditable(false);
        textFieldLink.setBounds(92, 83, 263, 19);
        getContentPane().add(textFieldLink);
        textFieldLink.setColumns(10);

    }
    
    public void cargarDatosOrg(DtOrganizador dt) {
        textFieldNombre.setText(dt.getNombre());
        textFieldNickname.setText(dt.getNickname());
        textFieldEmail.setText(dt.getEmail());
        textFieldLink.setText(dt.getLinkWeb());
        textAreaDescripcion.setText(dt.getDescripcion());
    }	
}