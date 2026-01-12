package logica;

import interfaces.IControladorUsuario;
import interfaces.IControladorEvento;

public class Fabrica {

    private static Fabrica instancia;
    private IControladorUsuario ctrlUsuario;
    private IControladorEvento ctrlEvento;

    private Fabrica() {}

    public static Fabrica getInstance() {
        if (instancia == null)
            instancia = new Fabrica();
        return instancia;
    }

    public IControladorUsuario getIControladorUsuario() {
        if (ctrlUsuario == null)
        	ctrlUsuario = new ControladorUsuario();
        return ctrlUsuario;
    }
    
    public IControladorEvento getIControladorEvento() {
    	if (ctrlEvento == null)
        	ctrlEvento = new ControladorEvento();
        return ctrlEvento;
    }

}
