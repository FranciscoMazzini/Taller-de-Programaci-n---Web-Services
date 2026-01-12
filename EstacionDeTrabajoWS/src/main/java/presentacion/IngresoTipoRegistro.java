package presentacion;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import servidor.DtEdicionEvento;
import servidor.DtEvento;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import java.awt.Font;


public class IngresoTipoRegistro extends JInternalFrame {
		private Publicador publi;
	    private JTextField textFieldNombre;
	    private JTextArea textAreaDescripcion;
	    private JTextField textFieldCosto;
	    private JTextField textFieldCupo;
	    private DtEvento evento;
	    private DtEdicionEvento edicion;
	    
	    public IngresoTipoRegistro(Publicador Publi) {
	        publi = Publi;
	        setTitle("Alta de Tipo de Registro");
	        getContentPane().setLayout(null);
	        setResizable(true);
	        setIconifiable(true);
	        setMaximizable(true);
	        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
	        setClosable(true);

	        JLabel lblNewLabel = new JLabel("Nombre:");
	        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 10));
	        lblNewLabel.setBounds(12, 10, 84, 17);
	        getContentPane().add(lblNewLabel);

	        textFieldNombre = new JTextField();
	        textFieldNombre.setBounds(92, 10, 263, 19);
	        getContentPane().add(textFieldNombre);
	        textFieldNombre.setColumns(10);

	        JLabel lblNewLabel_1 = new JLabel("Descripción:");
	        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 10));
	        lblNewLabel_1.setBounds(12, 77, 84, 15);
	        getContentPane().add(lblNewLabel_1);
	        
	        this.textAreaDescripcion = new JTextArea();
	        textAreaDescripcion.setBounds(12, 102, 343, 77);
	        getContentPane().add(textAreaDescripcion);

	        JLabel lblNewLabel_3 = new JLabel("Costo:");
	        lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 10));
	        lblNewLabel_3.setBounds(12, 32, 70, 17);
	        getContentPane().add(lblNewLabel_3);

	        textFieldCosto = new JTextField();
	        textFieldCosto.setBounds(92, 32, 263, 19);
	        getContentPane().add(textFieldCosto);
	        textFieldCosto.setColumns(10);

	        JLabel lblNewLabel_2 = new JLabel("Cupo:");
	        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 10));
	        lblNewLabel_2.setBounds(12, 55, 70, 15);
	        getContentPane().add(lblNewLabel_2);
	        
	        textFieldCupo = new JTextField();
	        textFieldCupo.setBounds(92, 54, 263, 19);
	        getContentPane().add(textFieldCupo);
	        textFieldCupo.setColumns(10);
	        
	        JButton btnCancelar = new JButton("Cancelar");
	        btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 10));
	        btnCancelar.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent arg0) {
	                setVisible(false);
	                limpiarFormulario();
	            }
	        });
	        btnCancelar.setBounds(194, 208, 161, 25);
	        getContentPane().add(btnCancelar);

	        JButton btnConfirmar = new JButton("Confirmar");
	        btnConfirmar.setFont(new Font("Tahoma", Font.BOLD, 10));
	        btnConfirmar.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent arg0) {
	                cmdRegistroUsuarioActionPerformed(arg0);
	            }
	        });
	        btnConfirmar.setBounds(12, 208, 161, 25);
	        getContentPane().add(btnConfirmar);
	    }
	    
	  
	    protected void cmdRegistroUsuarioActionPerformed(ActionEvent arg0) {
        try {
            String nombre = this.textFieldNombre.getText();
            String descripcion = this.textAreaDescripcion.getText();
            String costoStr = this.textFieldCosto.getText();
            String cupoStr = this.textFieldCupo.getText();

            if (nombre.isEmpty() || costoStr.isEmpty() || cupoStr.isEmpty()) {
                throw new IllegalArgumentException("Nombre, costo y cupo no pueden ser vacíos.");
            }

            Float costo = Float.parseFloat(costoStr);
            Integer cupo = Integer.parseInt(cupoStr);

            publi.altaTipoDeRegistro(evento.getNombre(), edicion.getNombre(), nombre, descripcion, costo, cupo);

            JOptionPane.showMessageDialog(
                this,
                "El tipo de registro se creó con éxito",
                "Registrar Tipo de Registro",
                JOptionPane.INFORMATION_MESSAGE
            );

            limpiarFormulario();
            setVisible(false);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this,
                "Costo y cupo deben ser números válidos.",
                "Error en el registro",
                JOptionPane.ERROR_MESSAGE
            );
        } catch (ExcepcionGeneral_Exception e) {
            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error en el registro",
                JOptionPane.ERROR_MESSAGE
            );
        }catch (Exception exx) {
        	JOptionPane.showMessageDialog(
                    this,
                    exx.getMessage(),
                    "Error en el registro",
                    JOptionPane.ERROR_MESSAGE
                );
        }
    }
	    
	    public void cargarDatos(DtEvento evento, DtEdicionEvento edicion) {
	    	this.evento = evento;
	    	this.edicion = edicion;
	    }
	    
	    private void limpiarFormulario() {
	        textFieldNombre.setText("");
	        textAreaDescripcion.setText("");
	        textFieldCosto.setText("");
	        textFieldCupo.setText("");
	    }
	
	
	    
}
