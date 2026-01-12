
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
     * Create an instance of {@link StringArray }
     * 
     */
    public StringArray createStringArray() {
        return new StringArray();
    }

    /**
     * Create an instance of {@link ExcepcionGeneral }
     * 
     */
    public ExcepcionGeneral createExcepcionGeneral() {
        return new ExcepcionGeneral();
    }

    /**
     * Create an instance of {@link DtRegistro }
     * 
     */
    public DtRegistro createDtRegistro() {
        return new DtRegistro();
    }

    /**
     * Create an instance of {@link LocalDate }
     * 
     */
    public LocalDate createLocalDate() {
        return new LocalDate();
    }

    /**
     * Create an instance of {@link DtEdicionEvento }
     * 
     */
    public DtEdicionEvento createDtEdicionEvento() {
        return new DtEdicionEvento();
    }

    /**
     * Create an instance of {@link DtTipoRegistro }
     * 
     */
    public DtTipoRegistro createDtTipoRegistro() {
        return new DtTipoRegistro();
    }

    /**
     * Create an instance of {@link DtPatrocinio }
     * 
     */
    public DtPatrocinio createDtPatrocinio() {
        return new DtPatrocinio();
    }

    /**
     * Create an instance of {@link DtEvento }
     * 
     */
    public DtEvento createDtEvento() {
        return new DtEvento();
    }

    /**
     * Create an instance of {@link DtCategoria }
     * 
     */
    public DtCategoria createDtCategoria() {
        return new DtCategoria();
    }

    /**
     * Create an instance of {@link DtAsistente }
     * 
     */
    public DtAsistente createDtAsistente() {
        return new DtAsistente();
    }

    /**
     * Create an instance of {@link DtUsuario }
     * 
     */
    public DtUsuario createDtUsuario() {
        return new DtUsuario();
    }

    /**
     * Create an instance of {@link DtOrganizador }
     * 
     */
    public DtOrganizador createDtOrganizador() {
        return new DtOrganizador();
    }

    /**
     * Create an instance of {@link DtInstitucion }
     * 
     */
    public DtInstitucion createDtInstitucion() {
        return new DtInstitucion();
    }

    /**
     * Create an instance of {@link DtRegistroArray }
     * 
     */
    public DtRegistroArray createDtRegistroArray() {
        return new DtRegistroArray();
    }

    /**
     * Create an instance of {@link DtEventoArray }
     * 
     */
    public DtEventoArray createDtEventoArray() {
        return new DtEventoArray();
    }

    /**
     * Create an instance of {@link DtInstitucionArray }
     * 
     */
    public DtInstitucionArray createDtInstitucionArray() {
        return new DtInstitucionArray();
    }

    /**
     * Create an instance of {@link DtTipoRegistroArray }
     * 
     */
    public DtTipoRegistroArray createDtTipoRegistroArray() {
        return new DtTipoRegistroArray();
    }

    /**
     * Create an instance of {@link DtEdicionEventoArray }
     * 
     */
    public DtEdicionEventoArray createDtEdicionEventoArray() {
        return new DtEdicionEventoArray();
    }

    /**
     * Create an instance of {@link DtUsuarioArray }
     * 
     */
    public DtUsuarioArray createDtUsuarioArray() {
        return new DtUsuarioArray();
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
        return new JAXBElement<ExcepcionGeneral>(_ExcepcionGeneral_QNAME, ExcepcionGeneral.class, null, value);
    }

}
