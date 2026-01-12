
package servidor;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para tipoError.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>{@code
 * <simpleType name="tipoError">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="NICKNAME_EXISTENTE"/>
 *     <enumeration value="EMAIL_EXISTENTE"/>
 *     <enumeration value="EVENTO_REPETIDO"/>
 *     <enumeration value="EDICION_REPETIDA"/>
 *     <enumeration value="TIPO_REGISTRO_REPETIDO"/>
 *     <enumeration value="EVENTO_NO_EXISTE"/>
 *     <enumeration value="EDICION_NO_EXISTE"/>
 *     <enumeration value="TIPO_REGISTRO_NO_EXISTE"/>
 *     <enumeration value="PATROCINIO_REPETIDO"/>
 *     <enumeration value="INSTITUCION_EXISTENTE"/>
 *     <enumeration value="INSTITUCION_NO_EXISTE"/>
 *     <enumeration value="DATOS_INVALIDOS"/>
 *     <enumeration value="TIPO_USUARIO_INCORRECTO"/>
 *     <enumeration value="USUARIO_NO_EXISTE"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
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
    DATOS_INVALIDOS,
    TIPO_USUARIO_INCORRECTO,
    USUARIO_NO_EXISTE;

    public String value() {
        return name();
    }

    public static TipoError fromValue(String v) {
        return valueOf(v);
    }

}
