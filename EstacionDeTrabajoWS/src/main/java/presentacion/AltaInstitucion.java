package presentacion;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JFrame;

import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;

public class AltaInstitucion extends JInternalFrame {

    private Publicador publi;

    private JTextField textFieldNombre;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldSitioWeb;

    public AltaInstitucion(Publicador Publi) {
        publi = Publi;
        
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Institución");
        getContentPane().setLayout(null);
        
        setBounds(100, 100, 447, 294);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(28, 35, 100, 15);
        getContentPane().add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setBounds(140, 30, 250, 20);
        getContentPane().add(textFieldNombre);
        textFieldNombre.setColumns(10);

        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(30, 70, 100, 15);
        getContentPane().add(lblDescripcion);

        textAreaDescripcion = new JTextArea();
        textAreaDescripcion.setWrapStyleWord(true);
        textAreaDescripcion.setLineWrap(true);
        textAreaDescripcion.setBounds(140, 70, 250, 100);
        getContentPane().add(textAreaDescripcion);

        JLabel lblSitioWeb = new JLabel("Sitio Web:");
        lblSitioWeb.setBounds(30, 193, 100, 15);
        getContentPane().add(lblSitioWeb);

        textFieldSitioWeb = new JTextField();
        textFieldSitioWeb.setBounds(140, 190, 250, 20);
        getContentPane().add(textFieldSitioWeb);
        textFieldSitioWeb.setColumns(10);

        JButton btnAceptar = new JButton("Confirmar");
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cmdAltaInstitucionActionPerformed(e);
            }
        });
        btnAceptar.setBounds(140, 230, 117, 25);
        getContentPane().add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
                setVisible(false);
            }
        });
        btnCancelar.setBounds(270, 230, 117, 25);
        getContentPane().add(btnCancelar);
    }

    protected void cmdAltaInstitucionActionPerformed(ActionEvent e) {
        String nombre = textFieldNombre.getText();
        String descripcion = textAreaDescripcion.getText();
        String sitioWeb = textFieldSitioWeb.getText();

        try {
            publi.altaInstitucion(nombre, descripcion, sitioWeb);
            JOptionPane.showMessageDialog(this, "La institucion se ha creado con exito.", "Alta Institucion", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            setVisible(false);
        } catch (ExcepcionGeneral_Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Alta Institucion", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        textFieldNombre.setText("");
        textAreaDescripcion.setText("");
        textFieldSitioWeb.setText("");
    }
}
