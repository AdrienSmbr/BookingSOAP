
package org.tp.soap.agencyserver.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour booking complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>{@code
 * <complexType name="booking">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="dateMax" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="dateMin" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="nbUser" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="room" type="{http://service.bookingserver.soap.tp.org/}room" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "booking", propOrder = {
    "dateMax",
    "dateMin",
    "nbUser",
    "room"
})
public class Booking {

    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar dateMax;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar dateMin;
    protected int nbUser;
    protected Room room;

    /**
     * Obtient la valeur de la propriété dateMax.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDateMax() {
        return dateMax;
    }

    /**
     * Définit la valeur de la propriété dateMax.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDateMax(XMLGregorianCalendar value) {
        this.dateMax = value;
    }

    /**
     * Obtient la valeur de la propriété dateMin.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDateMin() {
        return dateMin;
    }

    /**
     * Définit la valeur de la propriété dateMin.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDateMin(XMLGregorianCalendar value) {
        this.dateMin = value;
    }

    /**
     * Obtient la valeur de la propriété nbUser.
     * 
     */
    public int getNbUser() {
        return nbUser;
    }

    /**
     * Définit la valeur de la propriété nbUser.
     * 
     */
    public void setNbUser(int value) {
        this.nbUser = value;
    }

    /**
     * Obtient la valeur de la propriété room.
     * 
     * @return
     *     possible object is
     *     {@link Room }
     *     
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Définit la valeur de la propriété room.
     * 
     * @param value
     *     allowed object is
     *     {@link Room }
     *     
     */
    public void setRoom(Room value) {
        this.room = value;
    }

}
