package presentacion;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.time.LocalDate;

import servidor.Publicador;
import servidor.DtUsuario;
import servidor.DtEvento;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtEventoArray;
import servidor.DtUsuarioArray;

@SuppressWarnings("serial")
public class AltaEdicionEvento extends JInternalFrame {

    private Publicador publi;

    private JComboBox<DtEvento> comboEventos;
    private JTextField txtNombre;
    private JTextField txtSigla;
    private JTextField txtCiudad;
    private JTextField txtPais;

    // Campos para fechas
    private JTextField txtDiaAlta, txtMesAlta, txtAnioAlta;
    private JTextField txtDiaInicio, txtMesInicio, txtAnioInicio;
    private JTextField txtDiaFin, txtMesFin, txtAnioFin;
    // Organizador
    private JComboBox<DtUsuario> comboOrganizadores;

    private JButton btnAceptar;
    private JButton btnCancelar;

    public AltaEdicionEvento(Publicador Publi) {
        publi = Publi;

        setTitle("Alta de Edición de Evento");
        getContentPane().setLayout(null);

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        
        // --- Evento ---
        JLabel lblEvento = new JLabel("Evento:");
        lblEvento.setBounds(20, 20, 100, 15);
        getContentPane().add(lblEvento);

        comboEventos = new JComboBox<>();
        comboEventos.setBounds(82, 20, 200, 20);
        getContentPane().add(comboEventos);

        // --- Nombre ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 100, 15);
        getContentPane().add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(82, 58, 200, 20);
        getContentPane().add(txtNombre);
        // --- Sigla ---
        JLabel lblSigla = new JLabel("Sigla:");
        lblSigla.setBounds(20, 90, 100, 15);
        getContentPane().add(lblSigla);

        txtSigla = new JTextField();
        txtSigla.setBounds(82, 88, 200, 20);
        getContentPane().add(txtSigla);

        // --- Ciudad ---
        JLabel lblCiudad = new JLabel("Ciudad:");
        lblCiudad.setBounds(20, 120, 100, 15);
        getContentPane().add(lblCiudad);

        txtCiudad = new JTextField();
        txtCiudad.setBounds(82, 118, 200, 20);
        getContentPane().add(txtCiudad);

        // --- País ---
        JLabel lblPais = new JLabel("País:");
        lblPais.setBounds(20, 150, 100, 15);
        getContentPane().add(lblPais);

        txtPais = new JTextField();
        txtPais.setBounds(82, 148, 200, 20);
        getContentPane().add(txtPais);

        // --- Fecha Alta ---
        JLabel lblFechaAlta = new JLabel("Fecha de Alta:");
        lblFechaAlta.setBounds(20, 187, 150, 15);
        getContentPane().add(lblFechaAlta);

        JLabel lblDiaAlta = new JLabel("día:");
        lblDiaAlta.setBounds(40, 212, 25, 15);
        getContentPane().add(lblDiaAlta);
        txtDiaAlta = new JTextField();
        txtDiaAlta.setBounds(70, 212, 33, 16);
        getContentPane().add(txtDiaAlta);

        JLabel lblMesAlta = new JLabel("mes:");
        lblMesAlta.setBounds(120, 212, 30, 15);
        getContentPane().add(lblMesAlta);
        txtMesAlta = new JTextField();
        txtMesAlta.setBounds(150, 212, 33, 16);
        getContentPane().add(txtMesAlta);

        JLabel lblAnioAlta = new JLabel("año:");
        lblAnioAlta.setBounds(200, 212, 30, 15);
        getContentPane().add(lblAnioAlta);
        txtAnioAlta = new JTextField();
        txtAnioAlta.setBounds(230, 212, 51, 16);
        getContentPane().add(txtAnioAlta);

        // --- Fecha Inicio ---
        JLabel lblFechaInicio = new JLabel("Fecha de Inicio:");
        lblFechaInicio.setBounds(20, 241, 150, 15);
        getContentPane().add(lblFechaInicio);

        JLabel lblDiaInicio = new JLabel("día:");
        lblDiaInicio.setBounds(40, 266, 25, 15);
        getContentPane().add(lblDiaInicio);
        txtDiaInicio = new JTextField();
        txtDiaInicio.setBounds(70, 266, 33, 16);
        getContentPane().add(txtDiaInicio);

        JLabel lblMesInicio = new JLabel("mes:");
        lblMesInicio.setBounds(120, 266, 30, 15);
        getContentPane().add(lblMesInicio);
        txtMesInicio = new JTextField();
        txtMesInicio.setBounds(150, 266, 33, 16);
        getContentPane().add(txtMesInicio);

        JLabel lblAnioInicio = new JLabel("año:");
        lblAnioInicio.setBounds(200, 266, 30, 15);
        getContentPane().add(lblAnioInicio);
        txtAnioInicio = new JTextField();
        txtAnioInicio.setBounds(230, 266, 51, 16);
        getContentPane().add(txtAnioInicio);

        // --- Fecha Fin ---
        JLabel lblFechaFin = new JLabel("Fecha de Fin:");
        lblFechaFin.setBounds(20, 296, 150, 15);
        getContentPane().add(lblFechaFin);

        JLabel lblDiaFin = new JLabel("día:");
        lblDiaFin.setBounds(40, 320, 25, 15);
        getContentPane().add(lblDiaFin);
        txtDiaFin = new JTextField();
        txtDiaFin.setBounds(70, 320, 33, 16);
        getContentPane().add(txtDiaFin);

        JLabel lblMesFin = new JLabel("mes:");
        lblMesFin.setBounds(120, 320, 30, 15);
        getContentPane().add(lblMesFin);
        txtMesFin = new JTextField();
        txtMesFin.setBounds(150, 320, 33, 16);
        getContentPane().add(txtMesFin);

        JLabel lblAnioFin = new JLabel("año:");
        lblAnioFin.setBounds(200, 320, 30, 15);
        getContentPane().add(lblAnioFin);
        txtAnioFin = new JTextField();
        txtAnioFin.setBounds(230, 320, 51, 16);
        getContentPane().add(txtAnioFin);

        // --- Organizador ---
        JLabel lblOrganizador = new JLabel("Organizador:");
        lblOrganizador.setBounds(20, 359, 100, 15);
        getContentPane().add(lblOrganizador);

        comboOrganizadores = new JComboBox<>();
        comboOrganizadores.setBounds(98, 356, 200, 20);
        getContentPane().add(comboOrganizadores);

        // --- Botones ---
        btnAceptar = new JButton("Confirmar");
        btnAceptar.setBounds(30, 400, 140, 30);
        getContentPane().add(btnAceptar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(190, 400, 140, 30);
        getContentPane().add(btnCancelar);

        // --- Eventos de botones ---
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	
                altaEdicionEvento();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
                setVisible(false);
            }
        });

        // --- Cuando se cierra con la X ---
        addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                limpiarFormulario();
            }
        });
    }

    private void altaEdicionEvento() {
        
        try {
            DtEvento evento = (DtEvento) comboEventos.getSelectedItem();
            DtUsuario organizador = (DtUsuario) comboOrganizadores.getSelectedItem();

            if (evento == null || organizador == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un evento y un organizador.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String nombreEvento = evento.getNombre();
            String nombreEdicion = txtNombre.getText().trim();
            String sigla = txtSigla.getText().trim();
            String ciudad = txtCiudad.getText().trim();
            String pais = txtPais.getText().trim();
            String nicknameOrganizador = organizador.getNickname();
            
          //agrego checkeos por si dan a confirmar con campos vacios
            if (("Seleccione un Evento...".equals(nombreEvento)) || nombreEvento.isEmpty()) {
            	JOptionPane.showMessageDialog(this, "Debe seleccionar un Evento.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (nombreEdicion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo Nombre de Edición no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (sigla.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo Sigla no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (ciudad.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo Ciudad no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (pais.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo País no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (nicknameOrganizador == null || nicknameOrganizador.isEmpty() || "Seleccione un Organizador...".equals(nicknameOrganizador)) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un Organizador.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate fechaAlta = validarYParsearFecha(txtDiaAlta.getText(), txtMesAlta.getText(), txtAnioAlta.getText());
            LocalDate fechaInicio = validarYParsearFecha(txtDiaInicio.getText(), txtMesInicio.getText(), txtAnioInicio.getText());
            LocalDate fechaFin = validarYParsearFecha(txtDiaFin.getText(), txtMesFin.getText(), txtAnioFin.getText());

            publi.altaEdicionEvento(nombreEvento, nombreEdicion, sigla,
                    fechaAlta.toString(), fechaInicio.toString(), fechaFin.toString(),
                    ciudad, pais, nicknameOrganizador, "img/default.jpg");

            JOptionPane.showMessageDialog(this, "Edición creada con éxito", "Alta de Edición", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            setVisible(false);

        } catch (ExcepcionGeneral_Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
        	JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LocalDate validarYParsearFecha(String diaStr, String mesStr, String anioStr) {
        if (diaStr.isEmpty() || mesStr.isEmpty() || anioStr.isEmpty())
            throw new IllegalArgumentException("La fecha no puede tener campos vacíos");
        try {
            int dia = Integer.parseInt(diaStr);
            int mes = Integer.parseInt(mesStr);
            int anio = Integer.parseInt(anioStr);
            return LocalDate.of(anio, mes, dia);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La fecha debe ser numérica");
        } catch (java.time.DateTimeException e) {
            throw new IllegalArgumentException("La fecha ingresada no es válida");
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtSigla.setText("");
        txtCiudad.setText("");
        txtPais.setText("");
        txtDiaAlta.setText(""); txtMesAlta.setText(""); txtAnioAlta.setText("");
        txtDiaInicio.setText(""); txtMesInicio.setText(""); txtAnioInicio.setText("");
        txtDiaFin.setText(""); txtMesFin.setText(""); txtAnioFin.setText("");
        comboEventos.setSelectedIndex(-1);
        comboOrganizadores.setSelectedIndex(-1);
    }

    public void cargarEventos() {
    	comboEventos.removeAllItems();

        try {
            DtEventoArray wrapper = publi.listarEventos();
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

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar eventos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public void cargarOrganizadores() {
    	comboOrganizadores.removeAllItems();

        try {
            DtUsuarioArray wrapper = publi.listarOrganizadores();

            if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
                comboOrganizadores.addItem(null);
                JOptionPane.showMessageDialog(this, "No hay organizadores disponibles.",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                comboOrganizadores.setEnabled(false);
                return;
            }

            comboOrganizadores.setEnabled(true);
            for (DtUsuario o : wrapper.getItem()) {
                comboOrganizadores.addItem(o);
            }

            comboOrganizadores.setRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override
                public java.awt.Component getListCellRendererComponent(
                        javax.swing.JList<?> list,
                        Object value,
                        int index,
                        boolean isSelected,
                        boolean cellHasFocus) {
                    super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    if (value instanceof DtUsuario) {
                        setText(((DtUsuario) value).getNickname());
                    } else {
                        setText("Seleccione un organizador...");
                    }
                    return this;
                }
            });

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar organizadores: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}


