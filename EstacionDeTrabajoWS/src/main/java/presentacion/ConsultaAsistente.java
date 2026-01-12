package presentacion;

import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Rectangle;
import java.awt.Color;

import servidor.DtAsistente;
import servidor.Publicador;


public class ConsultaAsistente extends JInternalFrame {
    private Publicador publi;
    private JTextField textFieldNombre;
    private JTextField textFieldNickname;
    private JTextField textFieldApellido;
    private JTextField textFieldEmail;
    private JTextField textFieldFechaNac;
    private JTextField textFieldInstitucion;

    public ConsultaAsistente(Publicador Publi) {
    	publi = Publi;
        setNormalBounds(new Rectangle(40, 40, 500, 300));
        setClosable(true);
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        getContentPane().setLayout(null);
        setTitle("Consulta de Asistente");
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        // Nickname
        JLabel lblNickname = new JLabel("Nickname:");
        lblNickname.setBounds(12, 12, 84, 15);
        getContentPane().add(lblNickname);

        textFieldNickname = new JTextField();
        textFieldNickname.setBackground(new Color(212, 212, 212));
        textFieldNickname.setEditable(false);
        textFieldNickname.setBounds(92, 10, 263, 19);
        getContentPane().add(textFieldNickname);

        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(12, 33, 84, 17);
        getContentPane().add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setBackground(new Color(212, 212, 212));
        textFieldNombre.setEditable(false);
        textFieldNombre.setBounds(92, 32, 263, 19);
        getContentPane().add(textFieldNombre);

        // Apellido
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(12, 55, 70, 17);
        getContentPane().add(lblApellido);

        textFieldApellido = new JTextField();
        textFieldApellido.setBackground(new Color(212, 212, 212));
        textFieldApellido.setEditable(false);
        textFieldApellido.setBounds(92, 54, 263, 19);
        getContentPane().add(textFieldApellido);

        //  Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(12, 78, 70, 15);
        getContentPane().add(lblEmail);

        textFieldEmail = new JTextField();
        textFieldEmail.setBackground(new Color(212, 212, 212));
        textFieldEmail.setEditable(false);
        textFieldEmail.setBounds(92, 76, 263, 19);
        getContentPane().add(textFieldEmail);

        //  Fecha de Nacimiento
        JLabel lblFechaNac = new JLabel("Fecha Nacimiento:");
        lblFechaNac.setBounds(12, 105, 155, 17);
        getContentPane().add(lblFechaNac);

        textFieldFechaNac = new JTextField();
        textFieldFechaNac.setBackground(new Color(212, 212, 212));
        textFieldFechaNac.setEditable(false);
        textFieldFechaNac.setBounds(150, 104, 205, 19);
        getContentPane().add(textFieldFechaNac);

        //  Institución
        JLabel lblInstitucion = new JLabel("Institución:");
        lblInstitucion.setBounds(12, 131, 84, 15);
        getContentPane().add(lblInstitucion);

        textFieldInstitucion = new JTextField();
        textFieldInstitucion.setBackground(new Color(212, 212, 212));
        textFieldInstitucion.setEditable(false);
        textFieldInstitucion.setBounds(92, 129, 263, 19);
        getContentPane().add(textFieldInstitucion);
    }

    public void cargarDatosAsis(DtAsistente dt) {
        textFieldNombre.setText(dt.getNombre());
        textFieldNickname.setText(dt.getNickname());
        textFieldApellido.setText(dt.getApellido());
        textFieldEmail.setText(dt.getEmail());

        try {
            String fecha = publi.obtenerFechaNacimiento(dt.getNickname());
            textFieldFechaNac.setText(fecha != null ? fecha : "No disponible");
        } catch (Exception e) {
            textFieldFechaNac.setText("Error al obtener fecha");
        }

        textFieldInstitucion.setText(dt.getInstitucion());
        
    }
}
