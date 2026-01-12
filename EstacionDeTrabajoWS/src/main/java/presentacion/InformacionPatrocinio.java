package presentacion;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;

import servidor.DtPatrocinio;
import servidor.Publicador;


public class InformacionPatrocinio extends JInternalFrame{
    private Publicador publi;
	private JTextField textFieldNivelPatrocinio;
	private JTextField textFieldAlta;
	private JTextField textFieldAporteEconomico;
	private JTextField textFieldTipoRegistro;
	private JTextField textFieldCantReg;
	private JTextArea textAreaInstitucion;
	
	public InformacionPatrocinio(Publicador Publi) {
		publi = Publi;
		
		setTitle("Información Patrocinio");
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setMaximizable(true);
		setIconifiable(true);
		getContentPane().setLayout(null);
		
		JLabel lblInstitucion = new JLabel("Institución:");
		lblInstitucion.setBounds(6, 22, 84, 16);
		getContentPane().add(lblInstitucion);
		
		JLabel lblFecha = new JLabel("Fecha de Alta:");
		lblFecha.setBounds(6, 92, 120, 16); 
		getContentPane().add(lblFecha);	
		
		JLabel lblNewLabel_3 = new JLabel("Nivel de Patrocinio:");
		lblNewLabel_3.setBounds(6, 135, 130, 16);
		getContentPane().add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Aporte económico:");
		lblNewLabel_4.setBounds(6, 163, 130, 16);
		getContentPane().add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Tipo de Registro:");
		lblNewLabel_5.setBounds(6, 191, 117, 16);
		getContentPane().add(lblNewLabel_5);
		
		textFieldNivelPatrocinio = new JTextField();
		textFieldNivelPatrocinio.setEditable(false);
		textFieldNivelPatrocinio.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textFieldNivelPatrocinio.setBounds(160, 130, 166, 26);
		getContentPane().add(textFieldNivelPatrocinio);
		textFieldNivelPatrocinio.setColumns(10);
		
		textFieldAlta = new JTextField();
		textFieldAlta.setEditable(false);
		textFieldAlta.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textFieldAlta.setBounds(130, 87, 196, 26);
		getContentPane().add(textFieldAlta);
		textFieldAlta.setColumns(10);
		
		
		textFieldAporteEconomico = new JTextField();
		textFieldAporteEconomico.setEditable(false);
		textFieldAporteEconomico.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textFieldAporteEconomico.setBounds(160, 158, 166, 26);
		getContentPane().add(textFieldAporteEconomico);
		textFieldAporteEconomico.setColumns(10);
		
		textFieldTipoRegistro = new JTextField();
		textFieldTipoRegistro.setEditable(false);
		textFieldTipoRegistro.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textFieldTipoRegistro.setBounds(160, 186, 166, 26);
		getContentPane().add(textFieldTipoRegistro);
		textFieldTipoRegistro.setColumns(10);
		
		JLabel lblNewLabel_6 = new JLabel("Cantidad de registros");
		lblNewLabel_6.setBounds(6, 225, 153, 16);
		getContentPane().add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("gratuitos:");
		lblNewLabel_7.setBounds(6, 241, 61, 16);
		getContentPane().add(lblNewLabel_7);
		
		textFieldCantReg = new JTextField();
		textFieldCantReg.setEditable(false);
		textFieldCantReg.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textFieldCantReg.setBounds(158, 224, 168, 26);
		getContentPane().add(textFieldCantReg);
		textFieldCantReg.setColumns(10);
		
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(209, 278, 117, 29);
		getContentPane().add(btnCerrar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(90, 22, 227, 60); 
		getContentPane().add(scrollPane);
		
		textAreaInstitucion = new JTextArea();
		textAreaInstitucion.setEditable(false);
		scrollPane.setViewportView(textAreaInstitucion);
		textAreaInstitucion.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        textAreaInstitucion.setLineWrap(true); 
        textAreaInstitucion.setWrapStyleWord(true); 
		
		btnCerrar.addActionListener(e -> {
			setVisible(false);
			limpiar();
		});
	}
	public void cargarDatos(String nombreEvento, String nombreEdicion, DtPatrocinio patrocinio) {

		if (patrocinio == null || "Seleccione un Patrocinio...".equals(patrocinio.getCodigo())) {
			limpiar();
			return;
		}	
        
		textAreaInstitucion.setText(patrocinio.getInstitucionNombre());
		textFieldNivelPatrocinio.setText(patrocinio.getNivel().toString());
		textFieldAporteEconomico.setText(String.valueOf(patrocinio.getMonto()));
		textFieldTipoRegistro.setText(patrocinio.getTipoRegistroNombre());
		textFieldCantReg.setText(String.valueOf(patrocinio.getCantidadRegistros()));
		
		try {  
            String fechaStr = publi.obtenerFechaPatrocinio(nombreEvento, nombreEdicion, patrocinio.getCodigo());
            
            textFieldAlta.setText(fechaStr != null && !fechaStr.isEmpty() ? fechaStr : "No disponible");

		} catch (Exception e) {
            textFieldAlta.setText("Error al cargar fecha");
		}
	}
	
	public void limpiar() {
		textFieldNivelPatrocinio.setText("");
		textFieldAporteEconomico.setText("");
		textFieldTipoRegistro.setText("");
		textFieldCantReg.setText("");
		textFieldAlta.setText("");
		textAreaInstitucion.setText("");

	}
}