package presentacion;

import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import java.awt.Rectangle;
import servidor.DtTipoRegistro;

import java.awt.Font;
import java.awt.Color;

public class InformacionTipoRegistro extends JInternalFrame {
    private JTextField textFieldNombre;
    private JTextArea textAreaDescripcion;
    private JTextField textFieldCosto;
    private JTextField textFieldCupo;
    private JTextField textFielddisponibles;
	
	public InformacionTipoRegistro() {
		setNormalBounds(new Rectangle(40, 40, 500, 300));
		setClosable(true);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		getContentPane().setLayout(null);
        setTitle("Consulta de Tipo de Registro");
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);

        JLabel lblNewLabel = new JLabel("Nombre:");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 10));
        lblNewLabel.setBounds(10, 10, 84, 17);
        getContentPane().add(lblNewLabel);

        textFieldNombre = new JTextField();
        textFieldNombre.setEditable(false);
        textFieldNombre.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        textFieldNombre.setBounds(92, 10, 375, 19);
        getContentPane().add(textFieldNombre);
        textFieldNombre.setColumns(10);

        JLabel lblNewLabel_1 = new JLabel("Descripción:");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 10));
        lblNewLabel_1.setBounds(10, 126, 84, 15);
        getContentPane().add(lblNewLabel_1);

        textAreaDescripcion = new JTextArea();
        textAreaDescripcion.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        textAreaDescripcion.setEditable(false);
        textAreaDescripcion.setBounds(92, 124, 375, 62);
        getContentPane().add(textAreaDescripcion);
        textAreaDescripcion.setColumns(10);

        JLabel lblNewLabel_3 = new JLabel("Costo:");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 10));
        lblNewLabel_3.setBounds(10, 32, 70, 17);
        getContentPane().add(lblNewLabel_3);

        textFieldCosto = new JTextField();
        textFieldCosto.setBackground(new Color(212, 212, 212));
        textFieldCosto.setEditable(false);
        textFieldCosto.setBounds(92, 32, 375, 19);
        getContentPane().add(textFieldCosto);
        textFieldCosto.setColumns(10);

        JLabel lblNewLabel_2 = new JLabel("Cupo:");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 10));
        lblNewLabel_2.setBounds(10, 55, 70, 15);
        getContentPane().add(lblNewLabel_2);

        textFieldCupo= new JTextField();
        textFieldCupo.setBackground(new Color(212, 212, 212));
        textFieldCupo.setEditable(false);
        textFieldCupo.setBounds(92, 54, 375, 19);
        getContentPane().add(textFieldCupo);
        textFieldCupo.setColumns(10);
        
        JLabel lblDisponibles = new JLabel("Disponibles:");
        lblDisponibles.setBounds(10, 82, 84, 17);
        getContentPane().add(lblDisponibles);
        
        textFielddisponibles = new JTextField();
        textFielddisponibles.setEditable(false);
        textFielddisponibles.setBackground(new Color(212, 212, 212));
        textFielddisponibles.setBounds(92, 80, 375, 21);
        getContentPane().add(textFielddisponibles);
        textFielddisponibles.setColumns(10);

	}
	
	public void cargarDatos(DtTipoRegistro dt) {
		textFieldNombre.setText(dt.getNombre());
        textFieldCosto.setText(String.valueOf(dt.getCosto()));
        textFieldCupo.setText(String.valueOf(dt.getCupo()));
        textAreaDescripcion.setText(dt.getDescripcion());
        textFielddisponibles.setText(String.valueOf(dt.getCupo() - dt.getRegistrosOcupados()));
    }	
}