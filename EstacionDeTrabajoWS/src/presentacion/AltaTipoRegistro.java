package presentacion;

import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;

import servidor.ExcepcionGeneral_Exception;

import servidor.DtEdicionEvento;
import servidor.DtEvento;
import servidor.Publicador;
import servidor.DtEdicionEventoArray;
import servidor.DtEventoArray;

import javax.swing.JLabel;
import java.awt.Font;

public class AltaTipoRegistro extends JInternalFrame {
	private JComboBox<DtEvento> comboBoxEventos;
	private JComboBox<DtEdicionEvento> comboBoxEdiciones;
	private Publicador publi;
	
	
    public AltaTipoRegistro(Publicador Publi, Principal principal) {
    	publi = Publi;
    	setTitle("Alta de Tipo de Registro");
        getContentPane().setLayout(null);
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        getContentPane().setLayout(null);

        comboBoxEventos = new JComboBox<>();
        comboBoxEventos.setBounds(50, 30, 250, 24);
        getContentPane().add(comboBoxEventos);

        comboBoxEdiciones = new JComboBox<>();
        comboBoxEdiciones.setBounds(50, 85, 250, 24);
        getContentPane().add(comboBoxEdiciones);

        JButton btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(50, 138, 250, 24);
        getContentPane().add(btnConfirmar);
        
        JLabel lblNewLabel = new JLabel("Seleccione un Evento:");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblNewLabel.setBounds(50, 10, 140, 13);
        getContentPane().add(lblNewLabel);
        
        JLabel lblSeleccioneUnaEdicion = new JLabel("Seleccione una Edición del Evento:");
        lblSeleccioneUnaEdicion.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblSeleccioneUnaEdicion.setBounds(50, 64, 200, 13);
        getContentPane().add(lblSeleccioneUnaEdicion);

        comboBoxEventos.addActionListener(e -> {
            DtEvento seleccionado = (DtEvento) comboBoxEventos.getSelectedItem();
            if (seleccionado != null && !"Seleccione un Evento...".equals(seleccionado.getNombre())) {
                cargarEdiciones(seleccionado);
            }
        });
        
        btnConfirmar.addActionListener(e -> {
        	DtEvento eventoSelec = (DtEvento) comboBoxEventos.getSelectedItem();
            DtEdicionEvento edicionSelec = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
            if (edicionSelec != null && !"Seleccione una Edición...".equals(edicionSelec.getNombre())) {
                principal.ingresarTipoRegistro(eventoSelec, edicionSelec);
            }
        });
        
	
    }
    
    public void cargarEventos() {
    	comboBoxEventos.removeAllItems();
        comboBoxEdiciones.removeAllItems();

        try {
            DtEventoArray wrapper = publi.listarEventos();
            
            comboBoxEventos.addItem(null);

            
            if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
                comboBoxEventos.addItem(null);
                JOptionPane.showMessageDialog(this, "No hay eventos disponibles.", "Información", JOptionPane.INFORMATION_MESSAGE);
                comboBoxEventos.setEnabled(false);
                return;
            }

            comboBoxEventos.setEnabled(true);
            for (DtEvento e : wrapper.getItem()) {
                comboBoxEventos.addItem(e);
            }

            // Configurar renderer para mostrar el nombre
            comboBoxEventos.setRenderer(new javax.swing.DefaultListCellRenderer() {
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
            
            comboBoxEventos.setSelectedIndex(0);
            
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
    
    public void cargarEdiciones(DtEvento evento) {
    	comboBoxEdiciones.removeAllItems();
    	
    	if (evento == null) {
    	    comboBoxEdiciones.removeAllItems();
    	    comboBoxEdiciones.setSelectedIndex(0);
    	    comboBoxEdiciones.setEnabled(false);
    	    return;
    	}

        try {
            DtEdicionEventoArray wrapper = publi.listarEdicionesDeEvento(evento.getNombre());
            if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
                comboBoxEdiciones.addItem(null);
                JOptionPane.showMessageDialog(this, "No hay ediciones disponibles.", "Información", JOptionPane.INFORMATION_MESSAGE);
                comboBoxEdiciones.setEnabled(false);
                return;
            }

            comboBoxEdiciones.setEnabled(true);
            for (DtEdicionEvento e : wrapper.getItem()) {
                comboBoxEdiciones.addItem(e);
            }

            // Configurar renderer para mostrar el nombre
            comboBoxEdiciones.setRenderer(new javax.swing.DefaultListCellRenderer() {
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
                        setText("Seleccione un evento...");
                    }
                    return this;
                }
            });
            
            comboBoxEdiciones.setSelectedIndex(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar ediciones: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }    
    }
}