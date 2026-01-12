package presentacion;

import javax.swing.JInternalFrame;

import servidor.Publicador;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class AltaUsuario extends JInternalFrame {
	public AltaUsuario(Publicador puerto, Principal principal) {
		setTitle("Alta de Usuario");
		getContentPane().setLayout(new GridLayout(1, 2, 0, 0));
		setClosable(true);
		setMaximizable(true);
		setResizable(true);
		setIconifiable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		
		JButton btnNewButton = new JButton("Alta de Asistente");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				principal.mostrarAltaAsistente();
			}
		});
		getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Alta de Organizador");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				principal.mostrarAltaOrganizador();
			}
		});
		getContentPane().add(btnNewButton_1);
	}
}
