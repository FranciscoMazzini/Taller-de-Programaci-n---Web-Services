package presentacion;

import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import servidor.Publicador;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtEdicionEvento;
import servidor.DtTipoRegistro;
import servidor.DtInstitucion;
import servidor.NivelDePatrocinio;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtEdicionEventoArray;
import servidor.DtTipoRegistroArray;
import servidor.DtInstitucionArray;


public class AltaPatrocinio extends JInternalFrame {

	private Publicador publi;
	
	private JComboBox<DtEvento> comboEvento;
	private JComboBox<DtEdicionEvento> comboEdicion;
	private JComboBox<DtTipoRegistro> comboTipoRegistro;
	private JComboBox<DtInstitucion> comboInstitucion;
	private JComboBox<Object> comboNivelPatrocinio;
	
	private JButton btnConfirmar;
	private JButton btnCancelar;
	
	private JTextField textFieldAporteEconomico;
	private JTextField textFieldCantReg;
	private JTextField textFieldCodPatrocinio;
	
	public AltaPatrocinio(Publicador Publi) {
		
		publi = Publi;
		
		setTitle("Alta de Patrocinio");
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setMaximizable(true);
		setIconifiable(true);
		setResizable(true);
		getContentPane().setLayout(null);
		

        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                limpiar();
            }
        });
		
		JLabel lblNewLabel = new JLabel("Evento:");
		lblNewLabel.setBounds(6, 19, 59, 22);
		getContentPane().add(lblNewLabel);
		
		this.comboEvento = new JComboBox<DtEvento>();
		comboEvento.setBounds(161, 18, 287, 27);
		getContentPane().add(comboEvento);
		
		JLabel lblNewLabel_1 = new JLabel("Edición:");
		lblNewLabel_1.setBounds(6, 62, 59, 16);
		getContentPane().add(lblNewLabel_1);
		
		this.comboEdicion = new JComboBox<DtEdicionEvento>();
		comboEdicion.setBounds(161, 58, 287, 27);
		getContentPane().add(comboEdicion);
		
		JLabel lblNewLabel_2 = new JLabel("Tipo de Registro:");
		lblNewLabel_2.setBounds(6, 104, 128, 16);
		getContentPane().add(lblNewLabel_2);
		
		this.comboTipoRegistro = new JComboBox<DtTipoRegistro>();
		comboTipoRegistro.setBounds(161, 100, 287, 27);
		getContentPane().add(comboTipoRegistro);
		
		JLabel lblNewLabel_3 = new JLabel("Institución:");
		lblNewLabel_3.setBounds(6, 154, 82, 16);
		getContentPane().add(lblNewLabel_3);
		
		this.comboInstitucion = new JComboBox<DtInstitucion>();
		comboInstitucion.setBounds(161, 150, 287, 27);
		getContentPane().add(comboInstitucion);
		
		JLabel lblNewLabel_4 = new JLabel("Nivel de Patrocinio:");
		lblNewLabel_4.setBounds(6, 204, 130, 16);
		getContentPane().add(lblNewLabel_4);
		
		this.comboNivelPatrocinio = new JComboBox<Object>();
		comboNivelPatrocinio.setBounds(161, 200, 287, 27);
		getContentPane().add(comboNivelPatrocinio);
		
		JLabel lblNewLabel_5 = new JLabel("Aporte económico:         $");
		lblNewLabel_5.setBounds(6, 246, 169, 16);
		getContentPane().add(lblNewLabel_5);
		
		textFieldAporteEconomico = new JTextField();
		textFieldAporteEconomico.setBounds(171, 241, 130, 26);
		getContentPane().add(textFieldAporteEconomico);
		textFieldAporteEconomico.setColumns(10);
	
		JLabel lblNewLabel_6 = new JLabel("Cantidad de Registros Gratuitos:");
		lblNewLabel_6.setBounds(6, 286, 213, 16);
		getContentPane().add(lblNewLabel_6);
		
		textFieldCantReg = new JTextField();
		textFieldCantReg.setBounds(227, 279, 130, 26);
		getContentPane().add(textFieldCantReg);
		textFieldCantReg.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Código de Patrocinio:");
		lblNewLabel_7.setBounds(6, 314, 158, 16);
		getContentPane().add(lblNewLabel_7);	
		
		textFieldCodPatrocinio = new JTextField();
		textFieldCodPatrocinio.setBounds(227, 309, 130, 26);
		getContentPane().add(textFieldCodPatrocinio);
		textFieldCodPatrocinio.setColumns(10);
		
		this.btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(331, 379, 117, 29);
		getContentPane().add(btnCancelar);
		
		this.btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setBounds(207, 379, 117, 29);
		getContentPane().add(btnConfirmar);
		
		comboEvento.addActionListener(e -> {
			DtEvento eventoSeleccionado = (DtEvento) comboEvento.getSelectedItem();
			if (eventoSeleccionado != null && !"Seleccione un Evento...".equals(eventoSeleccionado.getNombre())){
				cargarEdiciones();	
			}
		});
		
		comboEdicion.addActionListener(e -> {
			DtEdicionEvento edicionSel = (DtEdicionEvento) comboEdicion.getSelectedItem();
			if (edicionSel != null && !"Seleccione una Edición...".equals(edicionSel.getNombre())) {
				cargarTipoRegistros();
			}
		});
		
		btnConfirmar.addActionListener(e -> {
			confirmar();
		});
		
		btnCancelar.addActionListener(e -> {
			limpiar();
			setVisible(false);
		});
}
	public void cargarDatos() {
		cargarEventos();
		cargarInstituciones();
		cargarNivelPatrocinio();
	}
	
	public void cargarEventos() {
		comboEvento.removeAllItems();
        comboEdicion.removeAllItems();

        try {
            DtEventoArray wrapper = publi.listarEventos();
            
            comboEvento.addItem(null);

            
            if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
                comboEvento.addItem(null);
                JOptionPane.showMessageDialog(this, "No hay eventos disponibles.", "Información", JOptionPane.INFORMATION_MESSAGE);
                comboEvento.setEnabled(false);
                return;
            }

            comboEvento.setEnabled(true);
            for (DtEvento e : wrapper.getItem()) {
                comboEvento.addItem(e);
            }

            // Configurar renderer para mostrar el nombre
            comboEvento.setRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override
                public java.awt.Component getListCellRendererComponent(
                        javax.swing.JList<?> list,
                        Object value,
                        int index,
                        boolean isSelected,
                        boolean cellHasFocus) {
                    super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    if (value instanceof DtEvento) {
                        setText(((DtEvento) value).getNombre());
                    } else {
                        setText("Seleccione un evento...");
                    }
                    return this;
                }
            });
            
            comboEvento.setSelectedIndex(0);
            
        } catch (ExcepcionGeneral_Exception exx) {
            JOptionPane.showMessageDialog(this, "Error al cargar eventos: " + exx.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            exx.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar eventos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }	
	}
	
	public void cargarEdiciones() {	
		comboEdicion.removeAllItems();
		// Si no hay evento seleccionado o es el placeholder
	    DtEvento seleccionado = (DtEvento) comboEvento.getSelectedItem();
	    if (seleccionado == null) {
	        comboEdicion.addItem(null);
	        comboEdicion.setSelectedIndex(0);
	        comboEdicion.setEnabled(false);
	        return;
	    }

	    try {
	        DtEdicionEventoArray wrapper = publi.listarEdicionesDeEvento(seleccionado.getNombre());

	        comboEdicion.addItem(null); // placeholder

	        if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                    "No hay ediciones para el evento seleccionado. Pruebe con otro evento.",
	                    "Información", JOptionPane.INFORMATION_MESSAGE);
	            comboEdicion.setEnabled(false);
	            return;
	        }

	        comboEdicion.setEnabled(true);
	        for (DtEdicionEvento e : wrapper.getItem()) {
	            comboEdicion.addItem(e);
	        }

	        // Renderer para mostrar nombre
	        comboEdicion.setRenderer(new javax.swing.DefaultListCellRenderer() {
	            @Override
	            public java.awt.Component getListCellRendererComponent(
	                    javax.swing.JList<?> list,
	                    Object value,
	                    int index,
	                    boolean isSelected,
	                    boolean cellHasFocus) {
	                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
	                if (value instanceof DtEdicionEvento) {
	                    setText(((DtEdicionEvento) value).getNombre());
	                } else {
	                    setText("Seleccione una edición...");
	                }
	                return this;
	            }
	        });

	        comboEdicion.setSelectedIndex(0);

	    } catch (ExcepcionGeneral_Exception exx) {
	        JOptionPane.showMessageDialog(this, "Error al cargar ediciones: " + exx.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        exx.printStackTrace();
	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(this, "Error al cargar ediciones: " + ex.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        ex.printStackTrace();
	    }
	}
	
	public void cargarTipoRegistros() {
		comboTipoRegistro.removeAllItems();

	    DtEvento eventoSeleccionado = (DtEvento) comboEvento.getSelectedItem();
	    DtEdicionEvento edicionSeleccionada = (DtEdicionEvento) comboEdicion.getSelectedItem();

	    // Validación de selección
	    if (eventoSeleccionado == null || edicionSeleccionada == null) {
	        comboTipoRegistro.addItem(null);
	        comboTipoRegistro.setSelectedIndex(0);
	        comboTipoRegistro.setEnabled(false);
	        return;
	    }

	    try {
	        DtTipoRegistroArray wrapper = publi.listarTiposRegistro(
	                eventoSeleccionado.getNombre(),
	                edicionSeleccionada.getNombre()
	        );

	        comboTipoRegistro.addItem(null); // placeholder

	        if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                    "No hay tipos de registro para esta edición.",
	                    "Información", JOptionPane.INFORMATION_MESSAGE);
	            comboTipoRegistro.setEnabled(false);
	            return;
	        }

	        comboTipoRegistro.setEnabled(true);
	        for (DtTipoRegistro tipo : wrapper.getItem()) {
	            comboTipoRegistro.addItem(tipo);
	        }

	        // Renderer para mostrar nombre
	        comboTipoRegistro.setRenderer(new javax.swing.DefaultListCellRenderer() {
	            @Override
	            public java.awt.Component getListCellRendererComponent(
	                    javax.swing.JList<?> list,
	                    Object value,
	                    int index,
	                    boolean isSelected,
	                    boolean cellHasFocus) {
	                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
	                if (value instanceof DtTipoRegistro) {
	                    setText(((DtTipoRegistro) value).getNombre());
	                } else {
	                    setText("Seleccione un tipo de registro...");
	                }
	                return this;
	            }
	        });

	        comboTipoRegistro.setSelectedIndex(0);

	    } catch (ExcepcionGeneral_Exception exx) {
	        JOptionPane.showMessageDialog(this,
	                "Error al cargar tipos de registro: " + exx.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        exx.printStackTrace();
	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(this,
	                "Error inesperado: " + ex.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        ex.printStackTrace();
	    }
	}
	
	public void cargarInstituciones() {
		comboInstitucion.removeAllItems();

	    try {
	        DtInstitucionArray wrapper = publi.listarInstituciones();

	        comboInstitucion.addItem(null); // placeholder

	        if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                    "No hay instituciones registradas.",
	                    "Información", JOptionPane.INFORMATION_MESSAGE);
	            comboInstitucion.setEnabled(false);
	            return;
	        }

	        comboInstitucion.setEnabled(true);
	        for (DtInstitucion insti : wrapper.getItem()) {
	            comboInstitucion.addItem(insti);
	        }

	        // Renderer para mostrar nombre
	        comboInstitucion.setRenderer(new javax.swing.DefaultListCellRenderer() {
	            @Override
	            public java.awt.Component getListCellRendererComponent(
	                    javax.swing.JList<?> list,
	                    Object value,
	                    int index,
	                    boolean isSelected,
	                    boolean cellHasFocus) {
	                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
	                if (value instanceof DtInstitucion) {
	                    setText(((DtInstitucion) value).getNombre());
	                } else {
	                    setText("Seleccione una institución...");
	                }
	                return this;
	            }
	        });

	        comboInstitucion.setSelectedIndex(0);

	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(this,
	                "Error inesperado: " + ex.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        ex.printStackTrace();
	    }    	
	}
	
	public void cargarNivelPatrocinio() {
		comboNivelPatrocinio.removeAllItems();

	    // Placeholder
	    comboNivelPatrocinio.addItem("Seleccione un Nivel de Patrocinio...");

	    // Agregar los valores reales
	    for (NivelDePatrocinio nivel : NivelDePatrocinio.values()) {
	        comboNivelPatrocinio.addItem(nivel);
	    }

	    // Renderer para mostrar el nombre correcto (value) en lugar del name()
	    comboNivelPatrocinio.setRenderer(new javax.swing.DefaultListCellRenderer() {
	        @Override
	        public java.awt.Component getListCellRendererComponent(
	                javax.swing.JList<?> list,
	                Object value,
	                int index,
	                boolean isSelected,
	                boolean cellHasFocus) {

	            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

	            if (value instanceof NivelDePatrocinio) {
	                setText(((NivelDePatrocinio) value).value()); // usa el valor XML, e.g. "Platino"
	            } else if (value instanceof String) {
	                setText((String) value); // el placeholder
	            }

	            return this;
	        }
	    });

	    comboNivelPatrocinio.setSelectedIndex(0);
	}
		
		
	public void confirmar() {
		DtEvento evento = (DtEvento) comboEvento.getSelectedItem();
	    DtEdicionEvento edicion = (DtEdicionEvento) comboEdicion.getSelectedItem();
	    DtTipoRegistro tipoRegistro = (DtTipoRegistro) comboTipoRegistro.getSelectedItem();
	    DtInstitucion institucion = (DtInstitucion) comboInstitucion.getSelectedItem();
	    Object nivelSeleccionado = comboNivelPatrocinio.getSelectedItem();
	    String aporteEconomicoStr = textFieldAporteEconomico.getText();
	    String cantRegStr = textFieldCantReg.getText();
	    String codPatr = textFieldCodPatrocinio.getText();

	    // Validación general de campos vacíos
	    if (evento == null || "Seleccione un evento...".equalsIgnoreCase(evento.getNombre()) ||
	        edicion == null || "Seleccione una edición...".equalsIgnoreCase(edicion.getNombre()) ||
	        tipoRegistro == null || "Seleccione un tipo de registro...".equalsIgnoreCase(tipoRegistro.getNombre()) ||
	        institucion == null || "Seleccione una institución...".equalsIgnoreCase(institucion.getNombre()) ||
	        nivelSeleccionado == null || aporteEconomicoStr.isEmpty() ||
	        cantRegStr.isEmpty() || codPatr.isEmpty()) {

	        JOptionPane.showMessageDialog(this,
	                "No puede haber campos vacíos o sin seleccionar.",
	                "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    try {
	        float aporteEconomico = Float.parseFloat(aporteEconomicoStr);
	        int cantReg = Integer.parseInt(cantRegStr);
	        String nivelPatrocinio = ((NivelDePatrocinio) nivelSeleccionado).value();// Convertir enum a String

	        publi.altaPatrocinio(
	                evento.getNombre(),
	                edicion.getNombre(),
	                institucion.getNombre(),
	                nivelPatrocinio,
	                aporteEconomico,
	                tipoRegistro.getNombre(),
	                cantReg,
	                codPatr
	        );

	        JOptionPane.showMessageDialog(this,
	                "Patrocinio dado de alta exitosamente.",
	                "Éxito", JOptionPane.INFORMATION_MESSAGE);

	        limpiar();
	        setVisible(false);

	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(this,
	                "El aporte económico y la cantidad de registros deben ser números válidos.",
	                "Error de Formato", JOptionPane.ERROR_MESSAGE);
	    } catch (servidor.ExcepcionGeneral_Exception e) {
	        JOptionPane.showMessageDialog(this,
	                e.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        e.printStackTrace();
	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(this,
	                "Error inesperado: " + ex.getMessage(),
	                "Error", JOptionPane.ERROR_MESSAGE);
	        ex.printStackTrace();
	    }
	}
	
	public void limpiar() {
		// Limpiar combos de selección
	    comboEvento.removeAllItems();
	    comboEvento.addItem(null);
	    comboEvento.setSelectedIndex(0);
	    comboEvento.setEnabled(true);

	    comboEdicion.removeAllItems();
	    comboEdicion.addItem(null);
	    comboEdicion.setSelectedIndex(0);
	    comboEdicion.setEnabled(true);

	    comboTipoRegistro.removeAllItems();
	    comboTipoRegistro.addItem(null);
	    comboTipoRegistro.setSelectedIndex(0);
	    comboTipoRegistro.setEnabled(true);

	    comboInstitucion.removeAllItems();
	    comboInstitucion.addItem(null);
	    comboInstitucion.setSelectedIndex(0);
	    comboInstitucion.setEnabled(true);

	    comboNivelPatrocinio.removeAllItems();
	    comboNivelPatrocinio.addItem("Seleccione un nivel de patrocinio...");
	    comboNivelPatrocinio.setSelectedIndex(0);

	    // Limpiar campos de texto
	    textFieldAporteEconomico.setText("");
	    textFieldCantReg.setText("");
	    textFieldCodPatrocinio.setText("");
			
	}
}
