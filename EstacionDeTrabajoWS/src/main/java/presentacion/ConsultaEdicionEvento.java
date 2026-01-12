package presentacion;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import javax.swing.ListCellRenderer;
import javax.swing.JList;

import servidor.Publicador;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtTipoRegistro;
import servidor.DtPatrocinio;
import servidor.DtPatrocinioArray;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Component;
import java.util.List;

@SuppressWarnings("serial")
public class ConsultaEdicionEvento extends JInternalFrame {
    private Publicador publi;
    private JComboBox<DtEvento> comboEventos;
    private JComboBox<DtEdicionEvento> comboEdiciones;
    private JComboBox<DtTipoRegistro> comboTiposRegistro;
    private JComboBox<DtPatrocinio> comboPatrocinio;

    private JTextField txtNombreEdicion, txtSigla, txtCiudad, txtPais, txtOrganizador;
    private JTextField txtAlta;
    private JTextField txtInicio;
    private JTextField txtFin;
    private JTextField txtEstado;

    public ConsultaEdicionEvento(Publicador Publi, Principal principal) {
    	publi = Publi;
        setTitle("Consulta de Edición de Evento");
        getContentPane().setLayout(null);

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);


        JLabel lblEvento = new JLabel("Evento:");
        lblEvento.setBounds(20, 20, 100, 15);
        getContentPane().add(lblEvento);

        this.comboEventos = new JComboBox<DtEvento>();
        comboEventos.setBackground(new Color(212, 212, 212));
        this.comboEventos.setBounds(82, 17, 240, 20);
        getContentPane().add(this.comboEventos);
        comboEventos.addActionListener(e -> {
          DtEvento seleccionado = (DtEvento) comboEventos.getSelectedItem();
          if (seleccionado != null && seleccionado.getNombre() != null && !"Seleccione un Evento...".equals(seleccionado.getNombre())) {
        	  cargarEdiciones(seleccionado);
          } else {
              limpiarCamposDetalles();
          }
        });


        JLabel lblEdicion = new JLabel("Edición:");
        lblEdicion.setBounds(20, 50, 100, 15);
        getContentPane().add(lblEdicion);

        comboEdiciones = new JComboBox<DtEdicionEvento>();
        comboEdiciones.setBounds(82, 47, 240, 20);
        getContentPane().add(this.comboEdiciones);
        comboEdiciones.addActionListener(e -> {
        	DtEdicionEvento seleccionado = (DtEdicionEvento) comboEdiciones.getSelectedItem();
          if (seleccionado != null && seleccionado.getNombre() != null ) {
        	  cargarDatosEdicion(seleccionado);
          }
        });
        

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 90, 100, 15);
        getContentPane().add(lblNombre);

        txtNombreEdicion = crearCampoBloqueado(200);
        txtNombreEdicion.setBounds(82, 88, 200, 20);
        getContentPane().add(txtNombreEdicion);

        JLabel lblSigla = new JLabel("Sigla:");
        lblSigla.setBounds(20, 120, 100, 15);
        getContentPane().add(lblSigla);

        txtSigla = crearCampoBloqueado(200);
        txtSigla.setBounds(82, 118, 200, 20);
        getContentPane().add(txtSigla);

        JLabel lblCiudad = new JLabel("Ciudad:");
        lblCiudad.setBounds(20, 150, 100, 15);
        getContentPane().add(lblCiudad);

        txtCiudad = crearCampoBloqueado(200);
        txtCiudad.setBounds(82, 148, 200, 20);
        getContentPane().add(txtCiudad);

        JLabel lblPais = new JLabel("País:");
        lblPais.setBounds(20, 180, 100, 15);
        getContentPane().add(lblPais);

        txtPais = crearCampoBloqueado(200);
        txtPais.setBounds(82, 178, 200, 20);
        getContentPane().add(txtPais);


        JLabel lblFechaAlta = new JLabel("Fecha de Alta:");
        lblFechaAlta.setBounds(20, 217, 150, 15);
        getContentPane().add(lblFechaAlta);

        JLabel lblDiaAlta = new JLabel("Fecha:");
        lblDiaAlta.setBounds(40, 242, 40, 15);
        getContentPane().add(lblDiaAlta);
        txtAlta = new JTextField();
        txtAlta.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        txtAlta.setBounds(90, 242, 100, 16);
        getContentPane().add(txtAlta);


        JLabel lblFechaInicio = new JLabel("Fecha de Inicio:");
        lblFechaInicio.setBounds(20, 271, 150, 15);
        getContentPane().add(lblFechaInicio);

        JLabel lblDiaInicio = new JLabel("Fecha:");
        lblDiaInicio.setBounds(40, 296, 40, 15);
        getContentPane().add(lblDiaInicio);
        txtInicio = new JTextField();
        txtInicio.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        txtInicio.setBounds(90, 296, 100, 16);
        getContentPane().add(txtInicio);


        JLabel lblFechaFin = new JLabel("Fecha de Fin:");
        lblFechaFin.setBounds(20, 326, 150, 15);
        getContentPane().add(lblFechaFin);

        JLabel lblDiaFin = new JLabel("Fecha:");
        lblDiaFin.setBounds(40, 350, 40, 15);
        getContentPane().add(lblDiaFin);
        txtFin = new JTextField();
        txtFin.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        txtFin.setBounds(90, 351, 100, 15);
        getContentPane().add(txtFin);


        
        
        JLabel lblOrganizador = new JLabel("Organizador:");
        lblOrganizador.setBounds(20, 389, 100, 15);
        getContentPane().add(lblOrganizador);

        txtOrganizador = crearCampoBloqueado(200);
        txtOrganizador.setBounds(98, 386, 240, 20);
        getContentPane().add(txtOrganizador);


        JLabel lblTipos = new JLabel("Tipo Registro:");
        lblTipos.setBounds(20, 449, 100, 15);
        getContentPane().add(lblTipos);

        comboTiposRegistro = new JComboBox<>();
        comboTiposRegistro.setBounds(118, 447, 220, 20);
        getContentPane().add(comboTiposRegistro);
        
        

        JLabel lblPatrocinio = new JLabel("Patrocinio:");
        lblPatrocinio.setBounds(20, 508, 93, 16);
        getContentPane().add(lblPatrocinio);
        
        comboPatrocinio = new JComboBox<>();
        comboPatrocinio.setBounds(118, 504, 220, 27);
        getContentPane().add(comboPatrocinio);
        
        JButton consultarRegistro = new JButton("Consultar Tipo de Registro");
        consultarRegistro.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent arg0) {
            DtTipoRegistro registroSel = (DtTipoRegistro) comboTiposRegistro.getSelectedItem();
            if (registroSel == null || registroSel.getNombre() == null || "Seleccione un Tipo de Registro...".equals(registroSel.getNombre())) {
              JOptionPane.showMessageDialog(null,
                "Debe seleccionar todos los campos.",
                "Error", JOptionPane.ERROR_MESSAGE);
              return;
            }
             principal.mostrarInformacionTipoRegistro(registroSel);
          }
        });

        consultarRegistro.setBounds(44, 476, 274, 20);

        getContentPane().add(consultarRegistro);

        
        JButton  consultarPatrocinio = new JButton("Consultar Patrocinio");
        consultarPatrocinio.setBounds(40, 536, 274, 20);
        getContentPane().add(consultarPatrocinio);
        consultarPatrocinio.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		
                DtEvento eventoSel = (DtEvento) comboEventos.getSelectedItem();
                DtEdicionEvento edicionSel = (DtEdicionEvento) comboEdiciones.getSelectedItem();
                
        		DtPatrocinio patrocinioSel = (DtPatrocinio) comboPatrocinio.getSelectedItem();
        		
                if (eventoSel == null || eventoSel.getNombre() == null || "Seleccione un Evento...".equals(eventoSel.getNombre()) || "No hay Eventos".equals(eventoSel.getNombre())) {
                    JOptionPane.showMessageDialog(null, 
                            "Debe seleccionar un Evento válido.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (edicionSel == null || edicionSel.getNombre() == null || "Seleccione una Edición...".equals(edicionSel.getNombre()) || "No hay Ediciones".equals(edicionSel.getNombre())) {
                    JOptionPane.showMessageDialog(null, 
                            "Debe seleccionar una Edición válida.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
        		if (patrocinioSel == null || patrocinioSel.getCodigo() == null || "Seleccione un Patrocinio...".equals(patrocinioSel.getCodigo())){
        			JOptionPane.showMessageDialog(null, 
        					"Debe seleccionar un patrocinio.",
        					"Error",
        					JOptionPane.ERROR_MESSAGE);
        			return;
        		}
        		
        		if ("No hay Patrocinios".equals(patrocinioSel.getCodigo()) || "Error al cargar Patrocinios".equals(patrocinioSel.getCodigo())) {
        			JOptionPane.showMessageDialog(null, 
        					"Selección de patrocinio inválida.",
        					"Error",
        					JOptionPane.ERROR_MESSAGE);
        			return;
        		}
        		
        		principal.mostrarInformacionPatrocinio(
                    eventoSel.getNombre(),  // ⬅️ Nombre del evento
                    edicionSel.getNombre(), // ⬅️ Nombre de la edición
                    patrocinioSel
                );
        	}
        });


        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                limpiarFormulario();
            }
        });
        
        this.comboEventos.setRenderer(new EventoCellRenderer()); 
        this.comboEdiciones.setRenderer(new EdicionCellRenderer()); 
        this.comboTiposRegistro.setRenderer(new TipoRegistroCellRenderer()); 
        this.comboPatrocinio.setRenderer(new PatrocinioCellRenderer());
        
        JLabel labelEstado = new JLabel("Estado:");
        labelEstado.setBounds(20, 416, 61, 16);
        getContentPane().add(labelEstado);
        
        txtEstado = new JTextField();
        txtEstado.setEditable(false);
        txtEstado.setBounds(74, 411, 248, 26);
        getContentPane().add(txtEstado);
        txtEstado.setColumns(10);
        
        setSize(400, 610);
        limpiarFormulario(); 
    
 }
    
    
    private JTextField crearCampoBloqueado(int width) {
        JTextField txt = new JTextField();
        txt.setEditable(false);
        txt.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        return txt;
    }

    public void cargarEventos() {
    	 comboEventos.removeAllItems();
    	 comboEdiciones.removeAllItems();
    	 comboTiposRegistro.removeAllItems();
    	 comboPatrocinio.removeAllItems();

    	 try {
             DtEventoArray array = publi.listarEventos2();

             List<DtEvento> eventos = (array != null && array.getItem() != null) ? array.getItem() : java.util.Collections.emptyList();                    

             if (!eventos.isEmpty()) {
                 eventos.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

                 DtEvento placeholder = new DtEvento();
                 placeholder.setNombre("Seleccione un Evento...");
                 comboEventos.addItem(placeholder);

                 for (DtEvento ev : eventos) {
                     comboEventos.addItem(ev);
                 }
             } else {
                 DtEvento sin = new DtEvento();
                 sin.setNombre("No hay Eventos");
                 comboEventos.addItem(sin);
             }

         } catch (Exception e) {
             JOptionPane.showMessageDialog(this,
                     "Error al cargar eventos: " + e.getMessage(),
                     "Error", JOptionPane.ERROR_MESSAGE);
             e.printStackTrace();
             
             DtEvento sin = new DtEvento();
             sin.setNombre("Error al cargar eventos");
             comboEventos.addItem(sin);
         }
         DtEdicionEvento sinEd = new DtEdicionEvento();
         sinEd.setNombre("No hay Ediciones");
         comboEdiciones.addItem(sinEd);

         DtTipoRegistro trPlaceholder = new DtTipoRegistro();
         trPlaceholder.setNombre("No hay Tipos de Registro");
         comboTiposRegistro.addItem(trPlaceholder);

         DtPatrocinio patPlaceholder = new DtPatrocinio();
         patPlaceholder.setCodigo("No hay Patrocinios");
         comboPatrocinio.addItem(patPlaceholder);
         
         limpiarCamposDetalles();
    }

 public void cargarDatos(DtEvento evento, DtEdicionEvento edicion) {
     try {
         cargarEventos(); 
         
         if (evento != null && evento.getNombre() != null) {
             for (int i = 0; i < comboEventos.getItemCount(); i++) {
                 DtEvento item = comboEventos.getItemAt(i);
                 if (item != null && evento.getNombre().equals(item.getNombre())) {
                     comboEventos.setSelectedItem(item);
                     break;
                 }
             }
         }

         cargarEdiciones(evento); 

         if (edicion != null && edicion.getNombre() != null) {
             for (int i = 0; i < comboEdiciones.getItemCount(); i++) {
                 DtEdicionEvento item = comboEdiciones.getItemAt(i);
                 if (item != null && edicion.getNombre().equals(item.getNombre())) {
                     comboEdiciones.setSelectedItem(item);
                     break;
                 }
             }
         }

         cargarDatosEdicion(edicion); 
         
     } catch (Exception ex) {
         JOptionPane.showMessageDialog(this, "Error al cargar datos preseleccionados: " + ex.getMessage(),
                 "Error", JOptionPane.ERROR_MESSAGE);
     }
 }


 private void cargarEdiciones(DtEvento evento) {
     comboEdiciones.removeAllItems();
     limpiarCombosDependientes();
     
     if (evento == null || evento.getNombre() == null || evento.getNombre().startsWith("Seleccione") || evento.getNombre().startsWith("No hay")) {
         limpiarCamposDetalles();
         return;
     }
     
     try {
         DtEdicionEventoArray array = publi.listarTodasEdicionesDeEvento(evento.getNombre());

         java.util.List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null) ? array.getItem()  : java.util.Collections.emptyList();
                                        
         if (!ediciones.isEmpty()) {
             ediciones.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

             DtEdicionEvento placeholder = new DtEdicionEvento();
             placeholder.setNombre("Seleccione una Edición...");
             comboEdiciones.addItem(placeholder);

             for (DtEdicionEvento ed : ediciones) {
                 comboEdiciones.addItem(ed);
             }
         } else {
             DtEdicionEvento sinEd = new DtEdicionEvento();
             sinEd.setNombre("No hay Ediciones");
             comboEdiciones.addItem(sinEd);
         }
     } catch (Exception e) {
         JOptionPane.showMessageDialog(this,
                 "Error al cargar ediciones: " + e.getMessage(),
                 "Error", JOptionPane.ERROR_MESSAGE);
         e.printStackTrace();
         
         DtEdicionEvento sinEd = new DtEdicionEvento();
         sinEd.setNombre("Error al cargar Ediciones");
         comboEdiciones.addItem(sinEd);
     }
     comboEdiciones.setSelectedIndex(0);
     limpiarCamposDetalles();
     cargarPatrocinio(); 
 }

    public void cargarDatosEdicion(DtEdicionEvento edicion) {
    	if (edicion == null || edicion.getNombre() == null || "Seleccione una Edición...".equals(edicion.getNombre()) || "No hay Ediciones".equals(edicion.getNombre()) || "Error al cargar Ediciones".equals(edicion.getNombre())) {
    		limpiarCamposDetalles();
            limpiarCombosDependientes();
            return;
        }
        txtNombreEdicion.setText(edicion.getNombre());
        txtSigla.setText(edicion.getSigla());
        txtCiudad.setText(edicion.getCiudad());
        txtPais.setText(edicion.getPais());
        txtOrganizador.setText(edicion.getOrganizador());
        txtEstado.setText(edicion.getEstado().toString());
        
        DtEvento eventoSel = (DtEvento) comboEventos.getSelectedItem();
        String eventoNombre = (eventoSel != null && eventoSel.getNombre() != null) ? eventoSel.getNombre() : "";
        String edicionNombre = edicion.getNombre();

        try {
            txtAlta.setText(publi.obtenerFechaAltaEdicion(eventoNombre, edicionNombre));
            txtInicio.setText(publi.obtenerFechaInicioEdicion(eventoNombre, edicionNombre));
            txtFin.setText(publi.obtenerFechaFinEdicion(eventoNombre, edicionNombre));
            
        } catch (Exception e) {
        	txtAlta.setText("Error al obtener fecha");
            txtInicio.setText("Error al obtener fecha");
            txtFin.setText("Error al obtener fecha");
            e.printStackTrace();
        }

     // Tipos de registro
        comboTiposRegistro.removeAllItems();
        DtTipoRegistro trPlaceholder = new DtTipoRegistro();
        trPlaceholder.setNombre("Seleccione un Tipo de Registro...");
        comboTiposRegistro.addItem(trPlaceholder); 

        if (edicion.getTiposRegistro() != null && !edicion.getTiposRegistro().isEmpty()) {
            
            List<DtTipoRegistro> tiposRegistro = edicion.getTiposRegistro();
            tiposRegistro.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

            for (DtTipoRegistro tr : tiposRegistro) {
                comboTiposRegistro.addItem(tr);
            }
        }
        comboTiposRegistro.setSelectedIndex(0);

        cargarPatrocinio(); 
    }
    
    public void cargarPatrocinio() {
    	comboPatrocinio.removeAllItems();
        
		DtEvento evento = (DtEvento) comboEventos.getSelectedItem();
		DtEdicionEvento edicion = (DtEdicionEvento) comboEdiciones.getSelectedItem();
		
        if (evento == null || evento.getNombre() == null || evento.getNombre().startsWith("Seleccione") || evento.getNombre().startsWith("No hay")
            || edicion == null || edicion.getNombre() == null || edicion.getNombre().startsWith("Seleccione") || edicion.getNombre().startsWith("No hay")) {
            
            DtPatrocinio placeholder = new DtPatrocinio();
            placeholder.setCodigo("Seleccione un Patrocinio...");
            comboPatrocinio.addItem(placeholder);
            comboPatrocinio.setSelectedIndex(0);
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
	            placeholder.setCodigo("Seleccione un Patrocinio..."); // Usamos Código para mostrar
	            comboPatrocinio.addItem(placeholder);
                
				for (DtPatrocinio p : patrocinios) {
					comboPatrocinio.addItem(p);
				}
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al cargar patrocinios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();            
            DtPatrocinio error = new DtPatrocinio();
            error.setCodigo("Error al cargar Patrocinios");
            comboPatrocinio.addItem(error);
		}
        comboPatrocinio.setSelectedIndex(0);
	}
    
    
    private void limpiarCombosDependientes() {
        comboTiposRegistro.removeAllItems();
        DtTipoRegistro trPlaceholder = new DtTipoRegistro();
        trPlaceholder.setNombre("Seleccione un Tipo de Registro...");
        comboTiposRegistro.addItem(trPlaceholder);
        
        comboPatrocinio.removeAllItems();
        DtPatrocinio patPlaceholder = new DtPatrocinio();
        patPlaceholder.setCodigo("Seleccione un Patrocinio...");
        comboPatrocinio.addItem(patPlaceholder);
    }

    private void limpiarCamposDetalles() {
        txtNombreEdicion.setText("");
        txtSigla.setText("");
        txtCiudad.setText("");
        txtPais.setText("");
        txtOrganizador.setText("");
        txtAlta.setText("");
        txtInicio.setText("");
        txtFin.setText("");
    }

    public void limpiarFormulario() {
        cargarEventos(); 
    }
    
    
    
    private class EventoCellRenderer extends JLabel implements ListCellRenderer<DtEvento> {
        public EventoCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtEvento> list, DtEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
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
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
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

    private class TipoRegistroCellRenderer extends JLabel implements ListCellRenderer<DtTipoRegistro> {
        public TipoRegistroCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtTipoRegistro> list, DtTipoRegistro value, int index, boolean isSelected, boolean cellHasFocus) {
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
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
            String display = (value != null && value.getCodigo() != null) ? value.getCodigo() : "";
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
