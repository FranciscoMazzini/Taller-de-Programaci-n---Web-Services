package presentacion;

import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtTipoRegistro;
import servidor.DtTipoRegistroArray;
import servidor.DtUsuario;
import servidor.DtUsuarioArray;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import java.time.LocalDate;
import java.util.Set;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * JInternalFrame para registrar un asistente a una edición de evento.
 */
public class RegistroEdicionEvento extends JInternalFrame {

  private Publicador publi;

  private JComboBox<DtEvento> comboBoxEventos;
  private JComboBox<DtEdicionEvento> comboBoxEdiciones;
  private JComboBox<DtTipoRegistro> comboBoxTipoRegistro;
  private JComboBox<DtUsuario> comboBoxAsistentes;

  private JButton btnConfirmar;
  private JButton btnCancelar;

  /**
   * Crea el frame.
   *
   * @param ice La interfaz del controlador de eventos.
   * @param icu La interfaz del controlador de usuarios.
   */
  public RegistroEdicionEvento(Publicador Publi) {

	publi = Publi;

    setTitle("Registro a Edición de Evento");
    getContentPane().setLayout(null);
    setResizable(true);
    setIconifiable(true);
    setMaximizable(true);
    setClosable(true);
    setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);

    this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
      @Override
      public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
        limpiar();
      }
    });

    JLabel lblNewLabel = new JLabel("Evento:");
    lblNewLabel.setBounds(6, 22, 63, 16);
    getContentPane().add(lblNewLabel);

    this.comboBoxEventos = new JComboBox<DtEvento>();
    comboBoxEventos.setBounds(156, 18, 264, 27);
    getContentPane().add(comboBoxEventos);

    JLabel lblNewLabel1 = new JLabel("Edición:");
    lblNewLabel1.setBounds(8, 68, 61, 16);
    getContentPane().add(lblNewLabel1);

    comboBoxEdiciones = new JComboBox<DtEdicionEvento>();
    comboBoxEdiciones.setBounds(156, 57, 264, 27);
    getContentPane().add(comboBoxEdiciones);

    JLabel lblNewLabel2 = new JLabel("Tipo de Registro:");
    lblNewLabel2.setBounds(6, 108, 117, 16);
    getContentPane().add(lblNewLabel2);

    comboBoxTipoRegistro = new JComboBox<DtTipoRegistro>();
    comboBoxTipoRegistro.setBounds(156, 96, 264, 27);
    getContentPane().add(comboBoxTipoRegistro);

    JLabel lblNewLabel3 = new JLabel("Asistente:");
    lblNewLabel3.setBounds(6, 146, 83, 16);
    getContentPane().add(lblNewLabel3);

    comboBoxAsistentes = new JComboBox<DtUsuario>();
    comboBoxAsistentes.setBounds(156, 142, 264, 27);
    getContentPane().add(comboBoxAsistentes);

    btnConfirmar = new JButton("Confirmar");
    btnConfirmar.setBounds(179, 181, 117, 29);
    getContentPane().add(btnConfirmar);

    btnCancelar = new JButton("Cancelar");
    btnCancelar.setBounds(303, 181, 117, 29);
    getContentPane().add(btnCancelar);

    comboBoxEventos.addActionListener(e -> {
        DtEvento evento = (DtEvento) comboBoxEventos.getSelectedItem();
        if (evento != null) cargarEdiciones(evento);
    });

    comboBoxEdiciones.addActionListener(e -> {
        DtEdicionEvento edicion = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
        DtEvento evento = (DtEvento) comboBoxEventos.getSelectedItem();
        if (evento != null && edicion != null) cargarTiposRegistros(evento, edicion);
    });

    btnConfirmar.addActionListener(e -> confirmar());
    btnCancelar.addActionListener(e -> {
        limpiar();
        setVisible(false);
    });
  }

  /**
   * Carga los datos iniciales en el frame.
   */
  public void cargarDatos() {
    cargarEventos();
    cargarAsistentes();
  }

  /**
   * Carga los eventos en el combo box.
   */
  public void cargarEventos() {
	  comboBoxEventos.removeAllItems();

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

  /**
   * Carga las ediciones para el evento seleccionado.
   */
  public void cargarEdiciones(DtEvento seleccionado) {
	  comboBoxEdiciones.removeAllItems();
		// Si no hay evento seleccionado o es el placeholder
	    if (seleccionado == null) {
	        comboBoxEdiciones.addItem(null);
	        comboBoxEdiciones.setSelectedIndex(0);
	        comboBoxEdiciones.setEnabled(false);
	        return;
	    }

	    try {
	        DtEdicionEventoArray wrapper = publi.listarEdicionesDeEvento(seleccionado.getNombre());

	        comboBoxEdiciones.addItem(null); // placeholder

	        if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                    "No hay ediciones para el evento seleccionado. Pruebe con otro evento.",
	                    "Información", JOptionPane.INFORMATION_MESSAGE);
	            comboBoxEdiciones.setEnabled(false);
	            return;
	        }

	        comboBoxEdiciones.setEnabled(true);
	        for (DtEdicionEvento e : wrapper.getItem()) {
	            comboBoxEdiciones.addItem(e);
	        }

	        // Renderer para mostrar nombre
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
	                    setText("Seleccione una edición...");
	                }
	                return this;
	            }
	        });

	        comboBoxEdiciones.setSelectedIndex(0);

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

  /**
   * Carga los tipos de registro para la edición seleccionada.
   */
  public void cargarTiposRegistros(DtEvento evento, DtEdicionEvento edicion) {
	  comboBoxTipoRegistro.removeAllItems();
      try {
          DtTipoRegistroArray wrapper = publi.listarTiposRegistro(evento.getNombre(), edicion.getNombre());
          comboBoxTipoRegistro.addItem(null);

          if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
              JOptionPane.showMessageDialog(this, "No hay tipos de registro para esta edición.", "Información", JOptionPane.INFORMATION_MESSAGE);
              return;
          }

          for (DtTipoRegistro t : wrapper.getItem()) comboBoxTipoRegistro.addItem(t);

          comboBoxTipoRegistro.setRenderer(new javax.swing.DefaultListCellRenderer() {
              @Override
              public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                  super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                  if (value instanceof DtTipoRegistro) setText(((DtTipoRegistro) value).getNombre());
                  else setText("Seleccione un tipo de registro...");
                  return this;
              }
          });
          comboBoxTipoRegistro.setSelectedIndex(0);
      } catch (ExcepcionGeneral_Exception ex) {
    	  JOptionPane.showMessageDialog(this, "Error al cargar tipos de registro: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

      } catch (Exception e) {
          JOptionPane.showMessageDialog(this, "Error al cargar tipos de registro: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
      }
  }

  /**
   * Carga los asistentes en el combo box.
   */
  public void cargarAsistentes() {
	  comboBoxAsistentes.removeAllItems();
      try {
          DtUsuarioArray wrapper = publi.listarAsistentes();
          comboBoxAsistentes.addItem(null);

          if (wrapper == null || wrapper.getItem() == null || wrapper.getItem().isEmpty()) {
              JOptionPane.showMessageDialog(this, "No hay asistentes registrados.", "Información", JOptionPane.INFORMATION_MESSAGE);
              return;
          }

          for (DtUsuario u : wrapper.getItem()) comboBoxAsistentes.addItem(u);

          comboBoxAsistentes.setRenderer(new javax.swing.DefaultListCellRenderer() {
              @Override
              public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                  super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                  if (value instanceof DtUsuario) setText(((DtUsuario) value).getNickname());
                  else setText("Seleccione un asistente...");
                  return this;
              }
          });
          comboBoxAsistentes.setSelectedIndex(0);

      } catch (Exception e) {
          JOptionPane.showMessageDialog(this, "Error al cargar asistentes: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
      }
  }

  /**
   * Limpia todos los campos del frame.
   */
  public void limpiar() {
	  comboBoxEventos.removeAllItems();
      comboBoxEdiciones.removeAllItems();
      comboBoxTipoRegistro.removeAllItems();
      comboBoxAsistentes.removeAllItems();
  }

  /**
   * Confirma el registro.
   */
  public void confirmar() {
	  DtEvento evento = (DtEvento) comboBoxEventos.getSelectedItem();
      DtEdicionEvento edicion = (DtEdicionEvento) comboBoxEdiciones.getSelectedItem();
      DtTipoRegistro tipo = (DtTipoRegistro) comboBoxTipoRegistro.getSelectedItem();
      DtUsuario asistente = (DtUsuario) comboBoxAsistentes.getSelectedItem();

      if (evento == null || edicion == null || tipo == null || asistente == null) {
          JOptionPane.showMessageDialog(this, "Debe completar todas las selecciones.", "Error", JOptionPane.ERROR_MESSAGE);
          return;
      }

      try {
          boolean exito = publi.registrarAsistente(asistente.getNickname(), evento.getNombre(), edicion.getNombre(), tipo.getNombre(), null);
          if (exito) {
              JOptionPane.showMessageDialog(this, "Registro exitoso", "Éxito", JOptionPane.INFORMATION_MESSAGE);
              limpiar();
              setVisible(false);
          } else {
              JOptionPane.showMessageDialog(this, "Cupo lleno o asistente ya registrado.", "Advertencia", JOptionPane.WARNING_MESSAGE);
          }
      } catch (Exception e) {
          JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
      }
  }
}