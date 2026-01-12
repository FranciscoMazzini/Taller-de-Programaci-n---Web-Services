package presentacion;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.util.Set;
import servidor.Publicador;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.ExcepcionGeneral_Exception;

import servidor.ExcepcionGeneral_Exception;

import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class AceptarRechazarEdicion extends JInternalFrame {

    private JComboBox<DtEvento> comboEventos;
    private JComboBox<DtEdicionEvento> comboEdiciones;
    private JButton btnConfirmar;
    private JButton btnRechazar;
    private Publicador publi;

    public AceptarRechazarEdicion(Publicador Publi) {
        setTitle("Aceptar/Rechazar Edición de Evento");
        setBounds(100, 100, 550, 280);
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        getContentPane().setLayout(null); // AbsoluteLayout

        publi = Publi;

        JLabel lblEvento = new JLabel("Evento:");
        lblEvento.setBounds(40, 40, 100, 25);
        getContentPane().add(lblEvento);

        comboEventos = new JComboBox<>();
        comboEventos.setBounds(140, 40, 350, 25);
        getContentPane().add(comboEventos);

        JLabel lblEdicion = new JLabel("Edición:");
        lblEdicion.setBounds(40, 90, 100, 25);
        getContentPane().add(lblEdicion);

        comboEdiciones = new JComboBox<>();
        comboEdiciones.setBounds(140, 90, 350, 25);
        getContentPane().add(comboEdiciones);

        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(130, 160, 120, 35);
        getContentPane().add(btnConfirmar);

        btnRechazar = new JButton("Rechazar");
        btnRechazar.setBounds(300, 160, 120, 35);
        getContentPane().add(btnRechazar);

        // Cuando cambia el evento, cargar sus ediciones ingresadas
        comboEventos.addActionListener(e -> {
            DtEvento eventoSel = (DtEvento) comboEventos.getSelectedItem();
            if (eventoSel != null) cargarEdiciones(eventoSel);
        });

        btnConfirmar.addActionListener(e -> cambiarEstado(true));
        btnRechazar.addActionListener(e -> cambiarEstado(false));

        addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                limpiarVentana();
            }
        });
    }
    public void cargarDatos() {
    	cargarEventos();
    }
    
    public void cargarEventos() {
    	comboEventos.removeAllItems();

        try {
            DtEventoArray wrapper = publi.listarEventos();
            
            comboEventos.addItem(null);

            
            if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
                comboEventos.addItem(null);
                JOptionPane.showMessageDialog(this, "No hay eventos disponibles.", "Información", JOptionPane.INFORMATION_MESSAGE);
                comboEventos.setEnabled(false);
                return;
            }

            comboEventos.setEnabled(true);
            for (DtEvento e : wrapper.getItem()) {
                comboEventos.addItem(e);
            }

            // Configurar renderer para mostrar el nombre
            comboEventos.setRenderer(new javax.swing.DefaultListCellRenderer() {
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
            
            comboEventos.setSelectedIndex(0);
            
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

    private void cargarEdiciones(DtEvento seleccionado) {
    	comboEdiciones.removeAllItems();
		// Si no hay evento seleccionado o es el placeholder
	    if (seleccionado == null) {
	        comboEdiciones.addItem(null);
	        comboEdiciones.setSelectedIndex(0);
	        comboEdiciones.setEnabled(false);
	        return;
	    }

	    try {
	        DtEdicionEventoArray wrapper = publi.listarEdicionesIngresadas(seleccionado.getNombre());

	        comboEdiciones.addItem(null); // placeholder

	        if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                    "No hay ediciones para el evento seleccionado. Pruebe con otro evento.",
	                    "Información", JOptionPane.INFORMATION_MESSAGE);
	            comboEdiciones.setEnabled(false);
	            return;
	        }

	        comboEdiciones.setEnabled(true);
	        for (DtEdicionEvento e : wrapper.getItem()) {
	            comboEdiciones.addItem(e);
	        }

	        // Renderer para mostrar nombre
	        comboEdiciones.setRenderer(new javax.swing.DefaultListCellRenderer() {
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

	        comboEdiciones.setSelectedIndex(0);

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

    private void cambiarEstado(boolean confirmar) {
        DtEvento evento = (DtEvento) comboEventos.getSelectedItem();
        DtEdicionEvento edicion = (DtEdicionEvento) comboEdiciones.getSelectedItem();

        if (evento == null || edicion == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un evento y una edición.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            if (confirmar) {
                publi.cambiarEstadoConfirmada(evento.getNombre(), edicion.getNombre());
                JOptionPane.showMessageDialog(this,
                        "Edición confirmada correctamente.",
                        "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            } else {
                publi.cambiarEstadoRechazada(evento.getNombre(), edicion.getNombre());
                JOptionPane.showMessageDialog(this,
                        "Edición rechazada correctamente.",
                        "Rechazo", JOptionPane.INFORMATION_MESSAGE);
            }
            cargarEventos();
            comboEdiciones.removeAllItems();

        } catch (ExcepcionGeneral_Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error inesperado: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void limpiarVentana() {
        comboEventos.removeAllItems();
        comboEdiciones.removeAllItems();
    }
}
