
package servidor;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para dtOrganizador complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="dtOrganizador">
 *   <complexContent>
 *     <extension base="{http://Servidor/}dtUsuario">
 *       <sequence>
 *         <element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="linkWeb" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtOrganizador", propOrder = {
    "descripcion",
    "linkWeb"
})
public class DtOrganizador
    extends DtUsuario
{

    protected String descripcion;
    protected String linkWeb;

    /**
     * Obtiene el valor de la propiedad descripcion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Define el valor de la propiedad descripcion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcion(String value) {
        this.descripcion = value;
    }

    /**
     * Obtiene el valor de la propiedad linkWeb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinkWeb() {
        return linkWeb;
    }

    /**
     * Define el valor de la propiedad linkWeb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinkWeb(String value) {
        this.linkWeb = value;
    }

}
