package presentacion;

import java.awt.Component;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.ListCellRenderer;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

import servidor.Publicador;
import servidor.DtEvento;
import servidor.DtEdicionEvento;
import servidor.DtPatrocinio;
import servidor.DtEventoArray;
import servidor.DtEdicionEventoArray;
import servidor.DtPatrocinioArray;


@SuppressWarnings("serial")
public class ConsultaPatrocinio extends JInternalFrame {
	
    private Publicador publi;
	private JComboBox<DtEvento> comboEvento;
	private JComboBox<DtEdicionEvento> comboEdicion;
	private JComboBox<DtPatrocinio> comboPatrocinio;
	private JLabel lblInstitucion;
	private JLabel lblNivelPatrocinio;
	private JLabel lblAporteEconomico;
	private JLabel lblTipoRegistro;
	private JLabel lblCantReg;
	private JLabel lblGratuitos;
	private JLabel lblFecha;
	private JTextField txtAlta;
	private JTextField txtCantReg;
	private JTextField txtNivelPatrocinio;
	private JTextField txtAporteEconomico;
	private JTextField txtTipoRegistro;

	private JTextArea textAreaInstitucion;
	
	public ConsultaPatrocinio(Publicador Publi) {
		publi = Publi;
		
		setTitle("Consulta de Patrocinio");
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setMaximizable(true);
		setIconifiable(true);
		setClosable(true);
		getContentPane().setLayout(null);
		
		JLabel lblEvento = new JLabel("Evento:");
		lblEvento.setBounds(6, 32, 61, 16);
		getContentPane().add(lblEvento);
		
		comboEvento = new JComboBox<>();
		comboEvento.setBounds(105, 28, 229, 27);
		getContentPane().add(comboEvento);
        comboEvento.setRenderer(new EventoCellRenderer());
		
		JLabel lblEdicion = new JLabel("Edición:");
		lblEdicion.setBounds(6, 71, 61, 16);
		getContentPane().add(lblEdicion);
		
		comboEdicion = new JComboBox<>();
		comboEdicion.setBounds(105, 67, 229, 27);
		getContentPane().add(comboEdicion);
        comboEdicion.setRenderer(new EdicionCellRenderer());
		
		JLabel lblPatrocinio = new JLabel("Patrocinio:");
		lblPatrocinio.setBounds(6, 114, 76, 16);
		getContentPane().add(lblPatrocinio);
		
		comboPatrocinio = new JComboBox<>();
		comboPatrocinio.setBounds(105, 110, 229, 27);
		getContentPane().add(comboPatrocinio);
        comboPatrocinio.setRenderer(new PatrocinioCellRenderer());
		
        
		lblInstitucion = new JLabel("Institución:");
		lblInstitucion.setBounds(6, 163, 76, 16);
		getContentPane().add(lblInstitucion);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(105, 158, 209, 37); 
		getContentPane().add(scrollPane);
		
		textAreaInstitucion = new JTextArea();
		textAreaInstitucion.setEditable(false);
		textAreaInstitucion.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textAreaInstitucion.setLineWrap(true);      // Habilita el salto de línea
		textAreaInstitucion.setWrapStyleWord(true);
		scrollPane.setViewportView(textAreaInstitucion);
		
		lblFecha = new JLabel("Fecha de Alta:");
		lblFecha.setBounds(6, 207, 135, 16); 
		getContentPane().add(lblFecha);
		
		txtAlta = new JTextField();
		txtAlta.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtAlta.setColumns(10);
        txtAlta.setEditable(false); 
		txtAlta.setBounds(105, 202, 150, 26); 
		getContentPane().add(txtAlta);
		
		JLabel lblDia = new JLabel("día");
		lblDia.setBounds(73, 219, 30, 16);
        lblDia.setVisible(false); 
		getContentPane().add(lblDia);
		
		JLabel lblMes = new JLabel("mes");
		lblMes.setBounds(157, 219, 36, 16);
        lblMes.setVisible(false); 
		getContentPane().add(lblMes);
		
		JLabel lblAno = new JLabel("año");
		lblAno.setBounds(243, 219, 30, 16);
        lblAno.setVisible(false); 
		getContentPane().add(lblAno);
		
		
		lblNivelPatrocinio = new JLabel("Nivel de Patrocinio:");
		lblNivelPatrocinio.setBounds(6, 240, 130, 16); 
		getContentPane().add(lblNivelPatrocinio);
		
		txtNivelPatrocinio = new JTextField();
		txtNivelPatrocinio.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtNivelPatrocinio.setColumns(10);
        txtNivelPatrocinio.setEditable(false); 
		txtNivelPatrocinio.setBounds(157, 235, 169, 26); 
		getContentPane().add(txtNivelPatrocinio);
		
		
		lblAporteEconomico = new JLabel("Aporte económico:");
		lblAporteEconomico.setBounds(6, 270, 130, 16); 
		getContentPane().add(lblAporteEconomico);
		
		txtAporteEconomico = new JTextField();
		txtAporteEconomico.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtAporteEconomico.setColumns(10);
        txtAporteEconomico.setEditable(false); 
		txtAporteEconomico.setBounds(157, 265, 169, 26); 
		getContentPane().add(txtAporteEconomico);
		
		lblTipoRegistro = new JLabel("Tipo de Registro:");
		lblTipoRegistro.setBounds(6, 300, 130, 16); 
		getContentPane().add(lblTipoRegistro);

		txtTipoRegistro = new JTextField();
		txtTipoRegistro.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtTipoRegistro.setColumns(10);
        txtTipoRegistro.setEditable(false); 
		txtTipoRegistro.setBounds(157, 295, 169, 26); 
		getContentPane().add(txtTipoRegistro);
		
		lblCantReg = new JLabel("Cantidad de registros");
		lblCantReg.setBounds(6, 330, 144, 16); 
		getContentPane().add(lblCantReg);
		
		lblGratuitos = new JLabel("gratuitos:");
		lblGratuitos.setBounds(6, 345, 61, 16); 
		getContentPane().add(lblGratuitos);
		
		txtCantReg = new JTextField();
		txtCantReg.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtCantReg.setColumns(10);
        txtCantReg.setEditable(false); 
		txtCantReg.setBounds(158, 325, 169, 27); 
		getContentPane().add(txtCantReg);
		
		
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(217, 365, 117, 29); 
		getContentPane().add(btnCerrar);
		

		comboEvento.addActionListener(e -> {
			DtEvento evento = (DtEvento) comboEvento.getSelectedItem();
			if (evento != null && evento.getNombre() != null && !"Seleccione un Evento...".equals(evento.getNombre()) && !"No hay Eventos".equals(evento.getNombre())) {
				cargarEdiciones();
                limpiarCamposDeDatos();
			} else {
                cargarEdicionesPlaceholder();
                cargarPatrocinioPlaceholder();
                limpiarCamposDeDatos();
            }
		});
		
		comboEdicion.addActionListener(e -> {
			DtEdicionEvento edicion = (DtEdicionEvento) comboEdicion.getSelectedItem();
			if (edicion != null && edicion.getNombre() != null && !"Seleccione una Edición...".equals(edicion.getNombre()) && !"No hay Ediciones".equals(edicion.getNombre())) {
				cargarPatrocinios();
                limpiarCamposDeDatos();
			} else {
                cargarPatrocinioPlaceholder();
                limpiarCamposDeDatos();
            }
		});
		
		comboPatrocinio.addActionListener(e -> {
			DtEvento evento = (DtEvento) comboEvento.getSelectedItem();
			DtEdicionEvento edicion = (DtEdicionEvento) comboEdicion.getSelectedItem();
			DtPatrocinio patrocinio = (DtPatrocinio) comboPatrocinio.getSelectedItem();
			
			if (patrocinio != null && patrocinio.getCodigo() != null && !"Seleccione un Patrocinio...".equals(patrocinio.getCodigo()) && !"No hay Patrocinios".equals(patrocinio.getCodigo())) {
				cargarDatosPatrocinio(evento, edicion, patrocinio);				
			} else {
                limpiarCamposDeDatos();
            }
		});
		
		btnCerrar.addActionListener(e -> {
			setVisible(false);
			limpiar();
		});
		
		this.addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                limpiar();
            }
        });
		
		setSize(360, 440);
		
	}
	
	private void cargarEventosPlaceholder() {
        comboEvento.removeAllItems();
        DtEvento placeholder = new DtEvento();
        placeholder.setNombre("Seleccione un Evento...");
        comboEvento.addItem(placeholder);
        comboEvento.setSelectedIndex(0);
    }

    private void cargarEdicionesPlaceholder() {
        comboEdicion.removeAllItems();
        DtEdicionEvento placeholder = new DtEdicionEvento();
        placeholder.setNombre("Seleccione una Edición...");
        comboEdicion.addItem(placeholder);
        comboEdicion.setSelectedIndex(0);
    }
    
    private void cargarPatrocinioPlaceholder() {
        comboPatrocinio.removeAllItems();
        DtPatrocinio placeholder = new DtPatrocinio();
        placeholder.setCodigo("Seleccione un Patrocinio...");
        comboPatrocinio.addItem(placeholder);
        comboPatrocinio.setSelectedIndex(0);
    }
    
    public void cargarDatos() {
        limpiar(); 
		cargarEventos();
	}
    

    public void cargarEventos() {
		 comboEvento.removeAllItems();
        
	     try {
            DtEventoArray array = publi.listarEventos2();
            
            List<DtEvento> eventos = (array != null && array.getItem() != null) ? array.getItem()  : java.util.Collections.emptyList();

	         if (!eventos.isEmpty()) {
                eventos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
                
                DtEvento placeholder = new DtEvento();
                placeholder.setNombre("Seleccione un Evento...");
                comboEvento.addItem(placeholder);

                for (DtEvento dtEvento : eventos) {
                    comboEvento.addItem(dtEvento);
                }
	         } else {
                DtEvento sin = new DtEvento();
                sin.setNombre("No hay Eventos");
                comboEvento.addItem(sin);
            }
	     } catch (Exception e) {
	       JOptionPane.showMessageDialog(this, "Error al cargar Eventos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          DtEvento error = new DtEvento();
          error.setNombre("Error al cargar Eventos");
          comboEvento.addItem(error);
	     }	
        comboEvento.setSelectedIndex(0);
        cargarEdicionesPlaceholder(); 
        cargarPatrocinioPlaceholder();
	}
    
    public void cargarEdiciones() {
		comboEdicion.removeAllItems();
        DtEvento seleccionado = (DtEvento) comboEvento.getSelectedItem();
        
        if (seleccionado == null || seleccionado.getNombre() == null || "Seleccione un Evento...".equals(seleccionado.getNombre()) || "No hay Eventos".equals(seleccionado.getNombre())) {
            cargarEdicionesPlaceholder();
            cargarPatrocinioPlaceholder();
            return;
        }

        try {
            DtEdicionEventoArray array = publi.listarEdicionesDeEvento(seleccionado.getNombre());
            
            List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null)
                                            ? array.getItem()
                                            : java.util.Collections.emptyList();
            
            if (!ediciones.isEmpty()) {
                ediciones.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

                DtEdicionEvento placeholder = new DtEdicionEvento();
                placeholder.setNombre("Seleccione una Edición...");
                comboEdicion.addItem(placeholder);
                
            	for (DtEdicionEvento edicion : ediciones) {
            		comboEdicion.addItem(edicion);
            	}
            } else {
                DtEdicionEvento sinEd = new DtEdicionEvento();
                sinEd.setNombre("No hay Ediciones");
                comboEdicion.addItem(sinEd);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar Ediciones: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            DtEdicionEvento error = new DtEdicionEvento();
            error.setNombre("Error al cargar Ediciones");
            comboEdicion.addItem(error);
        }
        comboEdicion.setSelectedIndex(0);
        cargarPatrocinioPlaceholder(); 
	}
	

    public void cargarPatrocinios() {
		comboPatrocinio.removeAllItems();
		DtEvento evento = (DtEvento) comboEvento.getSelectedItem();
		DtEdicionEvento edicion = (DtEdicionEvento) comboEdicion.getSelectedItem();
        
        if (evento == null || edicion == null || 
            evento.getNombre() == null || edicion.getNombre() == null ||
            "Seleccione un Evento...".equals(evento.getNombre()) || "No hay Eventos".equals(evento.getNombre()) ||
            "Seleccione una Edición...".equals(edicion.getNombre()) || "No hay Ediciones".equals(edicion.getNombre())) {
            cargarPatrocinioPlaceholder();
            return;
        }

		try {
            DtPatrocinioArray array = publi.listarPatrocinios(evento.getNombre(), edicion.getNombre());
            List<DtPatrocinio> patrocinios = (array != null && array.getItem() != null) ? array.getItem() : java.util.Collections.emptyList();

			if (patrocinios.isEmpty()) {
                DtPatrocinio sin = new DtPatrocinio();
                sin.setCodigo("No hay Patrocinios");
				comboPatrocinio.addItem(sin);
			} else {
                patrocinios.sort((a, b) -> a.getCodigo().compareToIgnoreCase(b.getCodigo()));

                DtPatrocinio placeholder = new DtPatrocinio();
                placeholder.setCodigo("Seleccione un Patrocinio...");
                comboPatrocinio.addItem(placeholder);

				for (DtPatrocinio p : patrocinios) {
					comboPatrocinio.addItem(p);
				}
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al cargar patrocinios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            DtPatrocinio error = new DtPatrocinio();
            error.setCodigo("Error al cargar Patrocinios");
            comboPatrocinio.addItem(error);
		}
        comboPatrocinio.setSelectedIndex(0);
	}
    
    public void cargarDatosPatrocinio(DtEvento evento, DtEdicionEvento edicion, DtPatrocinio patrocinio) {
        
        cargarEventos(); 
        if (evento != null && evento.getNombre() != null) {
            for (int i = 0; i < comboEvento.getItemCount(); i++) {
                DtEvento ev = comboEvento.getItemAt(i);
                if (ev != null && ev.getNombre() != null && ev.getNombre().equals(evento.getNombre())) {
                    comboEvento.setSelectedItem(ev);
                    break;
                }
            }
        }
        cargarEdiciones(); 
        if (edicion != null && edicion.getNombre() != null) {
            for (int i = 0; i < comboEdicion.getItemCount(); i++) {
                DtEdicionEvento edi = comboEdicion.getItemAt(i);
                if (edi != null && edi.getNombre() != null && edi.getNombre().equals(edicion.getNombre())) {
                    comboEdicion.setSelectedItem(edi);
                    break;
                }
            }
        }

        cargarPatrocinios(); 
        if (patrocinio != null && patrocinio.getCodigo() != null) {
            for (int i = 0; i < comboPatrocinio.getItemCount(); i++) {
                DtPatrocinio p = comboPatrocinio.getItemAt(i);
                if (p != null && p.getCodigo() != null && p.getCodigo().equals(patrocinio.getCodigo())) {
                    comboPatrocinio.setSelectedItem(p);
                    break;
                }
            }
        }

	    textAreaInstitucion.setText(patrocinio.getInstitucionNombre());
	    txtNivelPatrocinio.setText(patrocinio.getNivel() != null ? patrocinio.getNivel().toString() : "");
	    txtAporteEconomico.setText(String.valueOf(patrocinio.getMonto()));
	    txtTipoRegistro.setText(patrocinio.getTipoRegistroNombre());
	    txtCantReg.setText(String.valueOf(patrocinio.getCantidadRegistros()));

	    try {
            String nomEvento = evento.getNombre();
            String nomEdicion = edicion.getNombre();
            String codPatrocinio = patrocinio.getCodigo();
            
            String fechaStr = publi.obtenerFechaPatrocinio(nomEvento, nomEdicion, codPatrocinio);
            
            txtAlta.setText(fechaStr != null ? fechaStr : "No disponible");
	    } catch (Exception e) {
	        txtAlta.setText("Error al obtener fecha");
	    }
	}
    
    
    public void limpiar() {
        cargarEventosPlaceholder(); 
        cargarEdicionesPlaceholder();
        cargarPatrocinioPlaceholder();
    	
    	limpiarCamposDeDatos();
    }
    
    private void limpiarCamposDeDatos() {
    	textAreaInstitucion.setText("");
    	txtNivelPatrocinio.setText("");
    	txtAporteEconomico.setText("");
    	txtTipoRegistro.setText("");
    	txtCantReg.setText("");
    	txtAlta.setText("");
    }

    private class EventoCellRenderer extends JLabel implements ListCellRenderer<DtEvento> {
        public EventoCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtEvento> list, DtEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "Error de datos");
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

    private class EdicionCellRenderer extends JLabel implements ListCellRenderer<DtEdicionEvento> {
        public EdicionCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtEdicionEvento> list, DtEdicionEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "Error de datos");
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

    private class PatrocinioCellRenderer extends JLabel implements ListCellRenderer<DtPatrocinio> {
        public PatrocinioCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtPatrocinio> list, DtPatrocinio value, int index, boolean isSelected, boolean cellHasFocus) {
            String display = (value != null && value.getCodigo() != null) ? value.getCodigo() : "Error de datos";
            setText(display);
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