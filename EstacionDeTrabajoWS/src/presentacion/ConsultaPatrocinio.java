package presentacion;

import java.awt.Component;
import java.awt.Color;
import java.awt.event.ActionEvent;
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

import servidor.*;

@SuppressWarnings("serial")
public class ConsultaPatrocinio extends JInternalFrame {
	
	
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
	
	public ConsultaPatrocinio() {

		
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
        // ASIGNAR RENDERER
        comboEvento.setRenderer(new EventoCellRenderer());
		
		JLabel lblEdicion = new JLabel("Edición:");
		lblEdicion.setBounds(6, 71, 61, 16);
		getContentPane().add(lblEdicion);
		
		comboEdicion = new JComboBox<>();
		comboEdicion.setBounds(105, 67, 229, 27);
		getContentPane().add(comboEdicion);
        // ASIGNAR RENDERER
        comboEdicion.setRenderer(new EdicionCellRenderer());
		
		JLabel lblPatrocinio = new JLabel("Patrocinio:");
		lblPatrocinio.setBounds(6, 114, 76, 16);
		getContentPane().add(lblPatrocinio);
		
		comboPatrocinio = new JComboBox<>();
		comboPatrocinio.setBounds(105, 110, 229, 27);
		getContentPane().add(comboPatrocinio);
        // ASIGNAR RENDERER
        comboPatrocinio.setRenderer(new PatrocinioCellRenderer());
		
		// --- INICIO DE CORRECCIÓN DE COORDENADAS ---
        
		lblInstitucion = new JLabel("Institución:");
		lblInstitucion.setBounds(6, 163, 76, 16);
		getContentPane().add(lblInstitucion);
		
		JScrollPane scrollPane = new JScrollPane();
		// Coordenada 'y' ajustada para que el cuadro de texto se vea
		scrollPane.setBounds(105, 158, 209, 37); 
		getContentPane().add(scrollPane);
		
		textAreaInstitucion = new JTextArea();
		textAreaInstitucion.setEditable(false);
		textAreaInstitucion.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		textAreaInstitucion.setLineWrap(true);      // Habilita el salto de línea
		textAreaInstitucion.setWrapStyleWord(true);
		scrollPane.setViewportView(textAreaInstitucion);
		
		lblFecha = new JLabel("Fecha de Alta:");
		// Coordenada 'y' ajustada para ir debajo de la Institución
		lblFecha.setBounds(6, 207, 135, 16); 
		getContentPane().add(lblFecha);
		
		txtAlta = new JTextField();
		txtAlta.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtAlta.setColumns(10);
        txtAlta.setEditable(false); 
		// Coordenada 'y' ajustada
		txtAlta.setBounds(105, 202, 150, 26); 
		getContentPane().add(txtAlta);
		
		// Estas etiquetas eran visibles=false en el código previo y se eliminaron de tu envío,
        // pero aseguraremos que si estuvieran, no molesten.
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
		// Coordenada 'y' ajustada para ir debajo de la Fecha
		lblNivelPatrocinio.setBounds(6, 240, 130, 16); 
		getContentPane().add(lblNivelPatrocinio);
		
		txtNivelPatrocinio = new JTextField();
		txtNivelPatrocinio.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtNivelPatrocinio.setColumns(10);
        txtNivelPatrocinio.setEditable(false); 
		// Coordenada 'y' ajustada
		txtNivelPatrocinio.setBounds(157, 235, 169, 26); 
		getContentPane().add(txtNivelPatrocinio);
		
		
		lblAporteEconomico = new JLabel("Aporte económico:");
		// Coordenada 'y' ajustada
		lblAporteEconomico.setBounds(6, 270, 130, 16); 
		getContentPane().add(lblAporteEconomico);
		
		txtAporteEconomico = new JTextField();
		txtAporteEconomico.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtAporteEconomico.setColumns(10);
        txtAporteEconomico.setEditable(false); 
		// Coordenada 'y' ajustada
		txtAporteEconomico.setBounds(157, 265, 169, 26); 
		getContentPane().add(txtAporteEconomico);
		
		lblTipoRegistro = new JLabel("Tipo de Registro:");
		// Coordenada 'y' ajustada
		lblTipoRegistro.setBounds(6, 300, 130, 16); 
		getContentPane().add(lblTipoRegistro);

		txtTipoRegistro = new JTextField();
		txtTipoRegistro.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtTipoRegistro.setColumns(10);
        txtTipoRegistro.setEditable(false); 
		// Coordenada 'y' ajustada
		txtTipoRegistro.setBounds(157, 295, 169, 26); 
		getContentPane().add(txtTipoRegistro);
		
		lblCantReg = new JLabel("Cantidad de registros");
		// Coordenada 'y' ajustada
		lblCantReg.setBounds(6, 330, 144, 16); 
		getContentPane().add(lblCantReg);
		
		lblGratuitos = new JLabel("gratuitos:");
		// Coordenada 'y' ajustada
		lblGratuitos.setBounds(6, 345, 61, 16); 
		getContentPane().add(lblGratuitos);
		
		txtCantReg = new JTextField();
		txtCantReg.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
		txtCantReg.setColumns(10);
        txtCantReg.setEditable(false); 
		// Coordenada 'y' ajustada
		txtCantReg.setBounds(158, 325, 169, 27); 
		getContentPane().add(txtCantReg);
		
		
		JButton btnCerrar = new JButton("Cerrar");
		// Coordenada 'y' ajustada
		btnCerrar.setBounds(217, 365, 117, 29); 
		getContentPane().add(btnCerrar);
		
		// --- FIN DE CORRECCIÓN DE COORDENADAS ---
		
        // --- LISTENERS ---
		comboEvento.addActionListener(e -> {
			DtEvento evento = (DtEvento) comboEvento.getSelectedItem();
			// Controlar si es un placeholder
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
			// Controlar si es un placeholder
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
			
			// Controlar si es un placeholder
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
        limpiar(); // Limpiar todo antes de cargar
		cargarEventos();
	}
    
    // ===========================================
    // 1. CARGA DE EVENTOS (ORDENADO POR NOMBRE)
    // ===========================================
    public void cargarEventos() {
		 comboEvento.removeAllItems();
        
	     try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            DtEventoArray array = port.listarEventos2();
            
            List<DtEvento> eventos = (array != null && array.getItem() != null) 
                                    ? array.getItem() 
                                    : java.util.Collections.emptyList();


	         if (!eventos.isEmpty()) {
                // 🛑 ORDENACIÓN: Eventos por Nombre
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
        cargarEdicionesPlaceholder(); // Asegura el estado inicial
        cargarPatrocinioPlaceholder();
	}
    
    // ===========================================
    // 2. CARGA DE EDICIONES (ORDENADO POR NOMBRE)
    // ===========================================
    public void cargarEdiciones() {
		comboEdicion.removeAllItems();
        DtEvento seleccionado = (DtEvento) comboEvento.getSelectedItem();
        
        if (seleccionado == null || seleccionado.getNombre() == null || "Seleccione un Evento...".equals(seleccionado.getNombre()) || "No hay Eventos".equals(seleccionado.getNombre())) {
            cargarEdicionesPlaceholder();
            cargarPatrocinioPlaceholder();
            return;
        }

        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            DtEdicionEventoArray array = port.listarEdicionesDeEvento(seleccionado.getNombre());
            
            List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null)
                                            ? array.getItem()
                                            : java.util.Collections.emptyList();
            
            if (!ediciones.isEmpty()) {
                // 🛑 ORDENACIÓN: Ediciones por Nombre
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
        cargarPatrocinioPlaceholder(); // Asegura el estado inicial del siguiente combo
	}
	
    // ===========================================
    // 3. CARGA DE PATROCINIOS (ORDENADO POR CÓDIGO)
    // ===========================================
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
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            DtPatrocinioArray array = port.listarPatrocinios(evento.getNombre(), edicion.getNombre());
            List<DtPatrocinio> patrocinios = (array != null && array.getItem() != null) ? array.getItem() : java.util.Collections.emptyList();

			if (patrocinios.isEmpty()) {
                DtPatrocinio sin = new DtPatrocinio();
                sin.setCodigo("No hay Patrocinios");
				comboPatrocinio.addItem(sin);
			} else {
                // 🛑 ORDENACIÓN: Patrocinios por Código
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
    
    // El método cargarDatosPatrocinio no requiere ordenación ya que solo carga detalles y preselecciona.
    // Se deja sin cambios, pero se asegura que la preselección funcione correctamente
    // si se llama externamente (aunque no es el uso principal aquí).
    public void cargarDatosPatrocinio(DtEvento evento, DtEdicionEvento edicion, DtPatrocinio patrocinio) {
        
        // --- 1. CARGAR Y SELECCIONAR EVENTO ---
        // Se llama a cargarEventos() para asegurar que la lista esté completa y ordenada.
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

        // --- 2. CARGAR Y SELECCIONAR EDICIÓN ---
        // Se llama a cargarEdiciones() para asegurar que la lista esté completa y ordenada.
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

        // --- 3. CARGAR Y SELECCIONAR PATROCINIO ---
        // Se llama a cargarPatrocinios() para asegurar que la lista esté completa y ordenada.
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

        // --- 4. CARGAR DATOS DEL PATROCINIO ---
	    textAreaInstitucion.setText(patrocinio.getInstitucionNombre());
	    txtNivelPatrocinio.setText(patrocinio.getNivel() != null ? patrocinio.getNivel().toString() : "");
	    txtAporteEconomico.setText(String.valueOf(patrocinio.getMonto()));
	    txtTipoRegistro.setText(patrocinio.getTipoRegistroNombre());
	    txtCantReg.setText(String.valueOf(patrocinio.getCantidadRegistros()));

	    // Carga de la fecha usando el Web Service 
	    try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            
            String nomEvento = evento.getNombre();
            String nomEdicion = edicion.getNombre();
            String codPatrocinio = patrocinio.getCodigo();
            
            String fechaStr = port.obtenerFechaPatrocinio(nomEvento, nomEdicion, codPatrocinio);
            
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

    // ==========================================================
    // === RENDERERS DE COMBOBOX (Clases internas) ===
    // ==========================================================
    
    private class EventoCellRenderer extends JLabel implements ListCellRenderer<DtEvento> {
        public EventoCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtEvento> list, DtEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            // Asegurar que value no es null antes de llamar a getNombre()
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
            // Asegurar que value no es null antes de llamar a getNombre()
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
            // Usamos el Codigo, que contiene el nombre del patrocinio o el placeholder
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