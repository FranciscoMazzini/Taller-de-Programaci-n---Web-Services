
package servidor;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para tipoError.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>
 * &lt;simpleType name="tipoError"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="NICKNAME_EXISTENTE"/&gt;
 *     &lt;enumeration value="EMAIL_EXISTENTE"/&gt;
 *     &lt;enumeration value="EVENTO_REPETIDO"/&gt;
 *     &lt;enumeration value="EDICION_REPETIDA"/&gt;
 *     &lt;enumeration value="TIPO_REGISTRO_REPETIDO"/&gt;
 *     &lt;enumeration value="EVENTO_NO_EXISTE"/&gt;
 *     &lt;enumeration value="EDICION_NO_EXISTE"/&gt;
 *     &lt;enumeration value="TIPO_REGISTRO_NO_EXISTE"/&gt;
 *     &lt;enumeration value="PATROCINIO_REPETIDO"/&gt;
 *     &lt;enumeration value="INSTITUCION_EXISTENTE"/&gt;
 *     &lt;enumeration value="INSTITUCION_NO_EXISTE"/&gt;
 *     &lt;enumeration value="DATOS_INVALIDOS"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "tipoError")
@XmlEnum
public enum TipoError {

    NICKNAME_EXISTENTE,
    EMAIL_EXISTENTE,
    EVENTO_REPETIDO,
    EDICION_REPETIDA,
    TIPO_REGISTRO_REPETIDO,
    EVENTO_NO_EXISTE,
    EDICION_NO_EXISTE,
    TIPO_REGISTRO_NO_EXISTE,
    PATROCINIO_REPETIDO,
    INSTITUCION_EXISTENTE,
    INSTITUCION_NO_EXISTE,
    DATOS_INVALIDOS;

    public String value() {
        return name();
    }

    public static TipoError fromValue(String v) {
        return valueOf(v);
    }

}
