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

import servidor.*;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator; // Necesario para la ordenación
import java.util.List;
import java.awt.Color;
import java.awt.Component;

@SuppressWarnings("serial")
public class ConsultaEdicionEvento extends JInternalFrame {

    private JComboBox<DtEvento> comboEventos;
    private JComboBox<DtEdicionEvento> comboEdiciones;
    private JComboBox<DtTipoRegistro> comboTiposRegistro;
    private JComboBox<DtPatrocinio> comboPatrocinio;

    private JTextField txtNombreEdicion, txtSigla, txtCiudad, txtPais, txtOrganizador;
    private JTextField txtAlta;
    private JTextField txtInicio;
    private JTextField txtFin;

    public ConsultaEdicionEvento( Principal principal) {
        setTitle("Consulta de Edición de Evento");
        getContentPane().setLayout(null);

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);


        // ----------- Evento -----------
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


        // ----------- Edición -----------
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
        

        // ----------- Nombre, Sigla, Ciudad, País, Fechas y Organizador... (sin cambios) -----------
        // [CÓDIGO DE ELEMENTOS VISUALES]
        
        // ... (Tu código de labels y text fields intermedios)
        
        // ----------- Nombre -----------
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 90, 100, 15);
        getContentPane().add(lblNombre);

        txtNombreEdicion = crearCampoBloqueado(200);
        txtNombreEdicion.setBounds(82, 88, 200, 20);
        getContentPane().add(txtNombreEdicion);

        // ----------- Sigla -----------
        JLabel lblSigla = new JLabel("Sigla:");
        lblSigla.setBounds(20, 120, 100, 15);
        getContentPane().add(lblSigla);

        txtSigla = crearCampoBloqueado(200);
        txtSigla.setBounds(82, 118, 200, 20);
        getContentPane().add(txtSigla);

        // ----------- Ciudad -----------
        JLabel lblCiudad = new JLabel("Ciudad:");
        lblCiudad.setBounds(20, 150, 100, 15);
        getContentPane().add(lblCiudad);

        txtCiudad = crearCampoBloqueado(200);
        txtCiudad.setBounds(82, 148, 200, 20);
        getContentPane().add(txtCiudad);

        // ----------- País -----------
        JLabel lblPais = new JLabel("País:");
        lblPais.setBounds(20, 180, 100, 15);
        getContentPane().add(lblPais);

        txtPais = crearCampoBloqueado(200);
        txtPais.setBounds(82, 178, 200, 20);
        getContentPane().add(txtPais);

        // ----------- Fechas -----------
        // --- Fecha Alta ---
        JLabel lblFechaAlta = new JLabel("Fecha de Alta:");
        lblFechaAlta.setBounds(20, 217, 150, 15);
        getContentPane().add(lblFechaAlta);

        JLabel lblDiaAlta = new JLabel("Fecha:");
        lblDiaAlta.setBounds(40, 242, 40, 15);
        getContentPane().add(lblDiaAlta);
        txtAlta = new JTextField();
        txtAlta.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        txtAlta.setBounds(90, 242, 80, 16);
        getContentPane().add(txtAlta);


        // --- Fecha Inicio ---
        JLabel lblFechaInicio = new JLabel("Fecha de Inicio:");
        lblFechaInicio.setBounds(20, 271, 150, 15);
        getContentPane().add(lblFechaInicio);

        JLabel lblDiaInicio = new JLabel("Fecha:");
        lblDiaInicio.setBounds(40, 296, 40, 15);
        getContentPane().add(lblDiaInicio);
        txtInicio = new JTextField();
        txtInicio.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        txtInicio.setBounds(90, 296, 80, 16);
        getContentPane().add(txtInicio);


        // --- Fecha Fin ---
        JLabel lblFechaFin = new JLabel("Fecha de Fin:");
        lblFechaFin.setBounds(20, 326, 150, 15);
        getContentPane().add(lblFechaFin);

        JLabel lblDiaFin = new JLabel("Fecha:");
        lblDiaFin.setBounds(40, 350, 40, 15);
        getContentPane().add(lblDiaFin);
        txtFin = new JTextField();
        txtFin.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        txtFin.setBounds(90, 350, 80, 16);
        getContentPane().add(txtFin);


        
        
     // ----------- Organizador -----------
        JLabel lblOrganizador = new JLabel("Organizador:");
        lblOrganizador.setBounds(6, 389, 100, 15);
        getContentPane().add(lblOrganizador);

        txtOrganizador = crearCampoBloqueado(200);
        txtOrganizador.setBounds(98, 386, 240, 20);
        getContentPane().add(txtOrganizador);


        // ----------- Tipos de Registro -----------
        JLabel lblTipos = new JLabel("Tipo Registro:");
        lblTipos.setBounds(10, 419, 100, 15);
        getContentPane().add(lblTipos);

        comboTiposRegistro = new JComboBox<>();
        comboTiposRegistro.setBounds(98, 416, 220, 20);
        getContentPane().add(comboTiposRegistro);
        
        

        JLabel lblPatrocinio = new JLabel("Patrocinio:");
        lblPatrocinio.setBounds(10, 481, 93, 16);
        getContentPane().add(lblPatrocinio);
        
        comboPatrocinio = new JComboBox<>();
        comboPatrocinio.setBounds(98, 477, 220, 27);
        getContentPane().add(comboPatrocinio);
        
        //Busqueda de Registro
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
              // Llamo al principal para mostrar la ventana ya creada
             principal.mostrarInformacionTipoRegistro(registroSel);
          }
        });

        consultarRegistro.setBounds(35, 444, 274, 20);

        getContentPane().add(consultarRegistro);

        
        JButton  consultarPatrocinio = new JButton("Consultar Patrocinio");
        consultarPatrocinio.setBounds(35, 516, 274, 20);
        getContentPane().add(consultarPatrocinio);
        consultarPatrocinio.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		
                // 1. Obtener la SELECCIÓN ACTUAL de los JComboBox maestros
                DtEvento eventoSel = (DtEvento) comboEventos.getSelectedItem();
                DtEdicionEvento edicionSel = (DtEdicionEvento) comboEdiciones.getSelectedItem();
                
                // 2. Obtener el Patrocinio seleccionado
        		DtPatrocinio patrocinioSel = (DtPatrocinio) comboPatrocinio.getSelectedItem();
        		
        		// 3. Validar las selecciones maestras (Evento y Edición)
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
                
                // 4. Validar el Patrocinio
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
        		
                // 5. Llamar a mostrarInformacionPatrocinio usando los nombres extraídos
        		principal.mostrarInformacionPatrocinio(
                    eventoSel.getNombre(),  // ⬅️ Nombre del evento
                    edicionSel.getNombre(), // ⬅️ Nombre de la edición
                    patrocinioSel
                );
        	}
        });

        // ----------- Limpiar al cerrar con x -----------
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
        
        setSize(380, 580);
        limpiarFormulario(); // Inicializar con campos vacíos
    
 }
    
    

    private JTextField crearCampoBloqueado(int width) {
        JTextField txt = new JTextField();
        txt.setEditable(false);
        txt.setBackground(UIManager.getColor("Tree.selectionInactiveBackground"));
        return txt;
    }

    // ===========================================
    // 1. CARGA DE EVENTOS (ORDENADO POR NOMBRE)
    // ===========================================
    public void cargarEventos() {
    	 comboEventos.removeAllItems();
    	 comboEdiciones.removeAllItems();
    	 comboTiposRegistro.removeAllItems();
    	 comboPatrocinio.removeAllItems();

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

                 // Placeholder inicial
                 DtEvento placeholder = new DtEvento();
                 placeholder.setNombre("Seleccione un Evento...");
                 comboEventos.addItem(placeholder);

                 for (DtEvento ev : eventos) {
                     comboEventos.addItem(ev);
                 }
             } else {
                 // No hay eventos → mostrar mensaje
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
         // Asegurar placeholders iniciales si hubo error o no hay eventos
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

    // Métodos para cargar datos al inicializar con un evento/edición preseleccionados
 // ===========================================
 // 1. CARGA DE DATOS INICIALES (Mantiene combos abiertos y ordenados)
 // ===========================================
 public void cargarDatos(DtEvento evento, DtEdicionEvento edicion) {
     try {
         // 1. Cargar todos los eventos (ya incluye ordenación)
         cargarEventos(); 
         
         // 2. Preseleccionar el Evento pasado por parámetro
         if (evento != null && evento.getNombre() != null) {
             // Buscamos el objeto DtEvento equivalente dentro del JComboBox
             for (int i = 0; i < comboEventos.getItemCount(); i++) {
                 DtEvento item = comboEventos.getItemAt(i);
                 if (item != null && evento.getNombre().equals(item.getNombre())) {
                     comboEventos.setSelectedItem(item);
                     break;
                 }
             }
         }

         // 3. Forzar la carga de todas las ediciones del evento (ya incluye ordenación)
         cargarEdiciones(evento); 

         // 4. Preseleccionar la Edición pasada por parámetro
         if (edicion != null && edicion.getNombre() != null) {
             // Buscamos el objeto DtEdicionEvento equivalente
             for (int i = 0; i < comboEdiciones.getItemCount(); i++) {
                 DtEdicionEvento item = comboEdiciones.getItemAt(i);
                 if (item != null && edicion.getNombre().equals(item.getNombre())) {
                     comboEdiciones.setSelectedItem(item);
                     break;
                 }
             }
         }

         // 5. Forzar la carga de los detalles de la edición seleccionada
         // Esto también cargará y ordenará los Tipos de Registro y los Patrocinios.
         cargarDatosEdicion(edicion); 
         
     } catch (Exception ex) {
         JOptionPane.showMessageDialog(this, "Error al cargar datos preseleccionados: " + ex.getMessage(),
                 "Error", JOptionPane.ERROR_MESSAGE);
     }
 }


 // ===========================================
 // 2. CARGA DE EDICIONES (ORDENADO POR NOMBRE)
 // Se mantiene la ordenación y se limpia lo dependiente.
 // ===========================================
 private void cargarEdiciones(DtEvento evento) {
     comboEdiciones.removeAllItems();
     limpiarCombosDependientes(); // Limpia registros/patrocinios
     
     // Si el evento es nulo o placeholder, limpiamos y salimos
     if (evento == null || evento.getNombre() == null || evento.getNombre().startsWith("Seleccione") || evento.getNombre().startsWith("No hay")) {
         limpiarCamposDetalles();
         return;
     }
     
     try {
         PublicadorService service = new PublicadorService();
         Publicador port = service.getPublicadorPort();
         DtEdicionEventoArray array = port.listarEdicionesDeEvento(evento.getNombre());

         java.util.List<DtEdicionEvento> ediciones = (array != null && array.getItem() != null) 
                                         ? array.getItem() 
                                         : java.util.Collections.emptyList();

         if (!ediciones.isEmpty()) {
             // 🛑 ORDENACIÓN: Ediciones por Nombre
             ediciones.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

             // Agregar placeholder
             DtEdicionEvento placeholder = new DtEdicionEvento();
             placeholder.setNombre("Seleccione una Edición...");
             comboEdiciones.addItem(placeholder);

             for (DtEdicionEvento ed : ediciones) {
                 comboEdiciones.addItem(ed);
             }
         } else {
             // Mostrar mensaje si no hay ediciones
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
     cargarPatrocinio(); // Recarga patrocinios (que ahora estará en placeholder)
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
        
        // Obtener nombres para los métodos de fecha
        DtEvento eventoSel = (DtEvento) comboEventos.getSelectedItem();
        String eventoNombre = (eventoSel != null && eventoSel.getNombre() != null) ? eventoSel.getNombre() : "";
        String edicionNombre = edicion.getNombre();

        try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            
            txtAlta.setText(port.obtenerFechaAltaEdicion(eventoNombre, edicionNombre));
            txtInicio.setText(port.obtenerFechaInicioEdicion(eventoNombre, edicionNombre));
            txtFin.setText(port.obtenerFechaFinEdicion(eventoNombre, edicionNombre));
            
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
            
            // 🛑 ORDENACIÓN: Tipos de Registro por Nombre
            List<DtTipoRegistro> tiposRegistro = edicion.getTiposRegistro();
            tiposRegistro.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));

            for (DtTipoRegistro tr : tiposRegistro) {
                comboTiposRegistro.addItem(tr);
            }
        }
        comboTiposRegistro.setSelectedIndex(0);

        cargarPatrocinio(); // Carga patrocinios
    }
    
    // ===========================================
    // 3. CARGA DE PATROCINIOS (ORDENADO POR CÓDIGO)
    // ===========================================
    public void cargarPatrocinio() {
    	comboPatrocinio.removeAllItems();
        
		DtEvento evento = (DtEvento) comboEventos.getSelectedItem();
		DtEdicionEvento edicion = (DtEdicionEvento) comboEdiciones.getSelectedItem();
		
        // 1. Manejo de casos nulos o placeholders en los combos maestros
        if (evento == null || evento.getNombre() == null || evento.getNombre().startsWith("Seleccione") || evento.getNombre().startsWith("No hay")
            || edicion == null || edicion.getNombre() == null || edicion.getNombre().startsWith("Seleccione") || edicion.getNombre().startsWith("No hay")) {
            
            // Si no hay selección válida, solo ponemos el placeholder
            DtPatrocinio placeholder = new DtPatrocinio();
            placeholder.setCodigo("Seleccione un Patrocinio...");
            comboPatrocinio.addItem(placeholder);
            comboPatrocinio.setSelectedIndex(0);
            return;
        }

		try {
            PublicadorService service = new PublicadorService();
            Publicador port = service.getPublicadorPort();
            
            // 2. Llamada al Web Service usando el 'port'
			DtPatrocinioArray array = port.listarPatrocinios(evento.getNombre(), edicion.getNombre());
            
            List<DtPatrocinio> patrocinios = (array != null && array.getItem() != null) 
                                                      ? array.getItem() 
                                                      : java.util.Collections.emptyList();
            

			if (patrocinios.isEmpty()) {
                // Caso: No hay patrocinios
                DtPatrocinio sin = new DtPatrocinio();
                sin.setCodigo("No hay Patrocinios");
				comboPatrocinio.addItem(sin);
                
			} else {
				
				// 🛑 ORDENACIÓN: Patrocinios por Código
                patrocinios.sort((a, b) -> a.getCodigo().compareToIgnoreCase(b.getCodigo()));
                
				// 3. Agregar el Placeholder "Seleccione un Patrocinio..."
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
            
            // Caso: Error en el WS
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
        // Limpia combos maestros (eventos/ediciones)
        cargarEventos(); 
        // El resto ya se limpió dentro de cargarEventos() y cargarDatosEdicion()
    }
    
    
    
    private class EventoCellRenderer extends JLabel implements ListCellRenderer<DtEvento> {
        public EventoCellRenderer() { setOpaque(true); }
        @Override
        public Component getListCellRendererComponent(JList<? extends DtEvento> list, DtEvento value, int index, boolean isSelected, boolean cellHasFocus) {
            // Asegura que no sea null antes de llamar a getNombre()
            setText(value != null && value.getNombre() != null ? value.getNombre() : "");
            // Lógica de colores simple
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
            // Usamos el Codigo (que seteamos con el nombre/placeholder) para mostrarlo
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
