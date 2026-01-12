
package servidor;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the servidor package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ExcepcionGeneral_QNAME = new QName("http://Servidor/", "ExcepcionGeneral");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: servidor
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link DtUsuario }
     * 
     * @return
     *     the new instance of {@link DtUsuario }
     */
    public DtUsuario createDtUsuario() {
        return new DtUsuario();
    }

    /**
     * Create an instance of {@link DtUsuario.Seguidos }
     * 
     * @return
     *     the new instance of {@link DtUsuario.Seguidos }
     */
    public DtUsuario.Seguidos createDtUsuarioSeguidos() {
        return new DtUsuario.Seguidos();
    }

    /**
     * Create an instance of {@link DtUsuario.Seguidores }
     * 
     * @return
     *     the new instance of {@link DtUsuario.Seguidores }
     */
    public DtUsuario.Seguidores createDtUsuarioSeguidores() {
        return new DtUsuario.Seguidores();
    }

    /**
     * Create an instance of {@link StringArray }
     * 
     * @return
     *     the new instance of {@link StringArray }
     */
    public StringArray createStringArray() {
        return new StringArray();
    }

    /**
     * Create an instance of {@link ExcepcionGeneral }
     * 
     * @return
     *     the new instance of {@link ExcepcionGeneral }
     */
    public ExcepcionGeneral createExcepcionGeneral() {
        return new ExcepcionGeneral();
    }

    /**
     * Create an instance of {@link DtEvento }
     * 
     * @return
     *     the new instance of {@link DtEvento }
     */
    public DtEvento createDtEvento() {
        return new DtEvento();
    }

    /**
     * Create an instance of {@link LocalDate }
     * 
     * @return
     *     the new instance of {@link LocalDate }
     */
    public LocalDate createLocalDate() {
        return new LocalDate();
    }

    /**
     * Create an instance of {@link DtCategoria }
     * 
     * @return
     *     the new instance of {@link DtCategoria }
     */
    public DtCategoria createDtCategoria() {
        return new DtCategoria();
    }

    /**
     * Create an instance of {@link DtRegistro }
     * 
     * @return
     *     the new instance of {@link DtRegistro }
     */
    public DtRegistro createDtRegistro() {
        return new DtRegistro();
    }

    /**
     * Create an instance of {@link DtEdicionEvento }
     * 
     * @return
     *     the new instance of {@link DtEdicionEvento }
     */
    public DtEdicionEvento createDtEdicionEvento() {
        return new DtEdicionEvento();
    }

    /**
     * Create an instance of {@link DtTipoRegistro }
     * 
     * @return
     *     the new instance of {@link DtTipoRegistro }
     */
    public DtTipoRegistro createDtTipoRegistro() {
        return new DtTipoRegistro();
    }

    /**
     * Create an instance of {@link DtPatrocinio }
     * 
     * @return
     *     the new instance of {@link DtPatrocinio }
     */
    public DtPatrocinio createDtPatrocinio() {
        return new DtPatrocinio();
    }

    /**
     * Create an instance of {@link DtAsistente }
     * 
     * @return
     *     the new instance of {@link DtAsistente }
     */
    public DtAsistente createDtAsistente() {
        return new DtAsistente();
    }

    /**
     * Create an instance of {@link DtOrganizador }
     * 
     * @return
     *     the new instance of {@link DtOrganizador }
     */
    public DtOrganizador createDtOrganizador() {
        return new DtOrganizador();
    }

    /**
     * Create an instance of {@link DtItemBusqueda }
     * 
     * @return
     *     the new instance of {@link DtItemBusqueda }
     */
    public DtItemBusqueda createDtItemBusqueda() {
        return new DtItemBusqueda();
    }

    /**
     * Create an instance of {@link DtInstitucion }
     * 
     * @return
     *     the new instance of {@link DtInstitucion }
     */
    public DtInstitucion createDtInstitucion() {
        return new DtInstitucion();
    }

    /**
     * Create an instance of {@link DtEventoArray }
     * 
     * @return
     *     the new instance of {@link DtEventoArray }
     */
    public DtEventoArray createDtEventoArray() {
        return new DtEventoArray();
    }

    /**
     * Create an instance of {@link DtRegistroArray }
     * 
     * @return
     *     the new instance of {@link DtRegistroArray }
     */
    public DtRegistroArray createDtRegistroArray() {
        return new DtRegistroArray();
    }

    /**
     * Create an instance of {@link DtEdicionEventoArray }
     * 
     * @return
     *     the new instance of {@link DtEdicionEventoArray }
     */
    public DtEdicionEventoArray createDtEdicionEventoArray() {
        return new DtEdicionEventoArray();
    }

    /**
     * Create an instance of {@link DtItemBusquedaArray }
     * 
     * @return
     *     the new instance of {@link DtItemBusquedaArray }
     */
    public DtItemBusquedaArray createDtItemBusquedaArray() {
        return new DtItemBusquedaArray();
    }

    /**
     * Create an instance of {@link DtPatrocinioArray }
     * 
     * @return
     *     the new instance of {@link DtPatrocinioArray }
     */
    public DtPatrocinioArray createDtPatrocinioArray() {
        return new DtPatrocinioArray();
    }

    /**
     * Create an instance of {@link DtInstitucionArray }
     * 
     * @return
     *     the new instance of {@link DtInstitucionArray }
     */
    public DtInstitucionArray createDtInstitucionArray() {
        return new DtInstitucionArray();
    }

    /**
     * Create an instance of {@link DtTipoRegistroArray }
     * 
     * @return
     *     the new instance of {@link DtTipoRegistroArray }
     */
    public DtTipoRegistroArray createDtTipoRegistroArray() {
        return new DtTipoRegistroArray();
    }

    /**
     * Create an instance of {@link DtUsuarioArray }
     * 
     * @return
     *     the new instance of {@link DtUsuarioArray }
     */
    public DtUsuarioArray createDtUsuarioArray() {
        return new DtUsuarioArray();
    }

    /**
     * Create an instance of {@link DtUsuario.Seguidos.Entry }
     * 
     * @return
     *     the new instance of {@link DtUsuario.Seguidos.Entry }
     */
    public DtUsuario.Seguidos.Entry createDtUsuarioSeguidosEntry() {
        return new DtUsuario.Seguidos.Entry();
    }

    /**
     * Create an instance of {@link DtUsuario.Seguidores.Entry }
     * 
     * @return
     *     the new instance of {@link DtUsuario.Seguidores.Entry }
     */
    public DtUsuario.Seguidores.Entry createDtUsuarioSeguidoresEntry() {
        return new DtUsuario.Seguidores.Entry();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ExcepcionGeneral }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ExcepcionGeneral }{@code >}
     */
    @XmlElementDecl(namespace = "http://Servidor/", name = "ExcepcionGeneral")
    public JAXBElement<ExcepcionGeneral> createExcepcionGeneral(ExcepcionGeneral value) {
        return new JAXBElement<>(_ExcepcionGeneral_QNAME, ExcepcionGeneral.class, null, value);
    }

}
