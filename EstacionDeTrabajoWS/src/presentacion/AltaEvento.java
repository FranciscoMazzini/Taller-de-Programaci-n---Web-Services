package presentacion;

import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JInternalFrame;
import javax.swing.ListSelectionModel;
import javax.swing.DefaultListModel;

import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import servidor.StringArray;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.List;

public class AltaEvento extends JInternalFrame {
	private Publicador publi;
	private JTextField textFielddia;
	private JTextField textFieldmes;
	private JTextField textFieldanio;
	private JTextField textFieldNombre;
	private JTextField textFieldSigla;
	private DefaultListModel<String> modelo;
	private JList<String> listCategorias;
	private JTextArea textAreaDescripcion;
	
	public AltaEvento(Publicador Publi) {
		publi = Publi;
		setTitle("Alta de Evento");
		getContentPane().setLayout(null);
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 83, 274, 77);
		getContentPane().add(scrollPane);
		
		this.textAreaDescripcion = new JTextArea();
		scrollPane.setViewportView(this.textAreaDescripcion);
		
		JLabel LabelNombre = new JLabel("Nombre:");
		LabelNombre.setBounds(12, 12, 70, 15);
		getContentPane().add(LabelNombre);
		
		JLabel SiglaLabel = new JLabel("Sigla:");
		SiglaLabel.setBounds(12, 35, 70, 15);
		getContentPane().add(SiglaLabel);
		
		JLabel DescripcionLabel = new JLabel("Descripción:");
		DescripcionLabel.setBounds(12, 62, 96, 15);
		getContentPane().add(DescripcionLabel);
		
		JLabel FechaLabel = new JLabel("Fecha de Alta:");
		FechaLabel.setBounds(12, 172, 107, 15);
		getContentPane().add(FechaLabel);
		
		JLabel CategoriasLabel = new JLabel("Categorias:");
		CategoriasLabel.setBounds(12, 227, 96, 15);
		getContentPane().add(CategoriasLabel);
		
		 modelo = new DefaultListModel<>();
		//cargo categorias para test
		
		//for (String cat : controladorE.listarCategorias()) {
		//	modelo.addElement(cat);
		//}
		this.listCategorias = new JList<>(modelo);
		this.listCategorias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		this.listCategorias.setBounds(108, 226, 178, 65);
		
		JScrollPane scrollCategorias = new JScrollPane(listCategorias);
		scrollCategorias.setBounds(100, 220, 190, 201); // ancho y alto visibles

		getContentPane().add(scrollCategorias);
		
		JButton btnConfirmar = new JButton("Confirmar");
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cmdRegistroEventoActionPerformed(arg0);
			}
		});
		btnConfirmar.setBounds(12, 433, 133, 25);
		getContentPane().add(btnConfirmar);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
                limpiarFormulario();
			}
		});
		btnCancelar.setBounds(157, 433, 129, 25);
		getContentPane().add(btnCancelar);
		
		JLabel diaLabel = new JLabel("día:");
		diaLabel.setBounds(12, 200, 33, 15);
		getContentPane().add(diaLabel);
		
		JLabel mesLabel = new JLabel("mes:");
		mesLabel.setBounds(84, 200, 39, 15);
		getContentPane().add(mesLabel);
		
		JLabel anioLabel = new JLabel("año:");
		anioLabel.setBounds(169, 199, 39, 15);
		getContentPane().add(anioLabel);
		
		textFielddia = new JTextField();
		textFielddia.setBounds(46, 199, 33, 16);
		getContentPane().add(textFielddia);
		textFielddia.setColumns(10);
		
		textFieldmes = new JTextField();
		textFieldmes.setBounds(125, 199, 33, 16);
		getContentPane().add(textFieldmes);
		textFieldmes.setColumns(10);
		
		textFieldanio = new JTextField();
		textFieldanio.setBounds(207, 199, 51, 17);
		getContentPane().add(textFieldanio);
		textFieldanio.setColumns(10);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(84, 10, 202, 19);
		getContentPane().add(textFieldNombre);
		textFieldNombre.setColumns(10);
		
		textFieldSigla = new JTextField();
		textFieldSigla.setBounds(84, 33, 202, 19);
		getContentPane().add(textFieldSigla);
		textFieldSigla.setColumns(10);
		
		
	}
	
	//evento de darle a confirmar
	 protected void cmdRegistroEventoActionPerformed(ActionEvent arg0) {
	        try {
	            // Obtengo datos de los controles Swing
	            String nombre = this.textFieldNombre.getText();
	            String sigla = this.textFieldSigla.getText();
	            String descripcion = this.textAreaDescripcion.getText();
	            String dia = this.textFielddia.getText();
	            String mes = this.textFieldmes.getText();
	            String anio = this.textFieldanio.getText();
	            
	            List<String> seleccionadas = listCategorias.getSelectedValuesList();
	            
	            checkFormulario(nombre, sigla, descripcion, dia, mes, anio, seleccionadas);
	            
	            int dia2 = Integer.parseInt(dia);
	            int mes2 = Integer.parseInt(mes);
	            int anio2 = Integer.parseInt(anio);
	            LocalDate fecha = LocalDate.of(anio2, mes2, dia2); 
	                        	          
	            StringArray categoriasWrapper = new StringArray();
	            categoriasWrapper.getItem().addAll(seleccionadas);
	            
	            String fechaAlta = fecha.toString();
	            
	             publi.altaEvento(nombre, sigla, descripcion, fechaAlta, "img/default.jpg", categoriasWrapper); //agregar categorias del JList como coleccion de categorias;
	            // Muestro éxito de la operación
	            JOptionPane.showMessageDialog(this, "El Evento se ha creado con éxito", "Alta de Evento", JOptionPane.INFORMATION_MESSAGE);
	            
	            limpiarFormulario();
	            setVisible(false);

	        } catch (ExcepcionGeneral_Exception e) {
	            JOptionPane.showMessageDialog(this, e.getMessage(), "Error en el registro", JOptionPane.ERROR_MESSAGE);
	        }catch (Exception ex) {
	        	JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en el registro", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	
	 private void checkFormulario(String nombre, String sigla, String descripcion, String dia, String mes, String anio, List<String> seleccionadas){
	        if (nombre.isEmpty() || sigla.isEmpty() || descripcion.isEmpty() || dia.isEmpty() || mes.isEmpty() || anio.isEmpty())
	            throw new IllegalArgumentException ("No puede haber campos vacíos");
	        if (seleccionadas == null || seleccionadas.isEmpty()) {
	        	throw new IllegalArgumentException ("Debe seleccionar al menos una categoria");
	        }

	        try {
	            int diaNum = Integer.parseInt(dia);
	            int mesNum = Integer.parseInt(mes);
	            int anioNum = Integer.parseInt(anio);
	            LocalDate.of(anioNum, mesNum, diaNum);
	        } catch (NumberFormatException e) {
	            throw new IllegalArgumentException ("La fecha debe ser numerica");
	        } catch (java.time.DateTimeException e) {
	            throw new IllegalArgumentException ("La fecha ingresada no es valida");
	        }
	    }
	 
	 public void cargarCategorias() {
		 try {
		        modelo.clear();

		        // Llamada al WS
		        servidor.StringArray wrapper = publi.listarCategorias();

		        // Aseguramos que no sea nulo
		        if (wrapper != null && wrapper.getItem() != null) {
		            for (String cat : wrapper.getItem()) {
		                modelo.addElement(cat);
		            }
		        }

		    } catch (Exception e) {
		        JOptionPane.showMessageDialog(this,
		                "Error al cargar categorías desde el servidor.",
		                "Error", JOptionPane.ERROR_MESSAGE);
		        e.printStackTrace();
		    }
			
	 }
	
	private void limpiarFormulario() {
       textFieldNombre.setText("");
       textFieldSigla.setText("");
       textAreaDescripcion.setText("");
       textFielddia.setText("");
       textFieldmes.setText("");
       textFieldanio.setText("");
       listCategorias.clearSelection();
   }
}