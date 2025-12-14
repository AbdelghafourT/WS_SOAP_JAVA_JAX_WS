
package proxy;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour getAccountNumber complex type.</p>
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.</p>
 * 
 * <pre>{@code
 * <complexType name="getAccountNumber">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="NumeroCompte" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getAccountNumber", propOrder = {
    "numeroCompte"
})
public class GetAccountNumber {

    @XmlElement(name = "NumeroCompte")
    protected int numeroCompte;

    /**
     * Obtient la valeur de la propriété numeroCompte.
     * 
     */
    public int getNumeroCompte() {
        return numeroCompte;
    }

    /**
     * Définit la valeur de la propriété numeroCompte.
     * 
     */
    public void setNumeroCompte(int value) {
        this.numeroCompte = value;
    }

}
