
package org.tp.soap.agencyserver.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour bookingModel complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>{@code
 * <complexType name="bookingModel">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="dateMax" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="dateMin" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="hotelAddress" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="hotelName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nbUser" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="roomId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="roomNumber" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "bookingModel", propOrder = {
    "dateMax",
    "dateMin",
    "hotelAddress",
    "hotelName",
    "id",
    "nbUser",
    "roomId",
    "roomNumber"
})
public class BookingModel {

    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar dateMax;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar dateMin;
    protected String hotelAddress;
    protected String hotelName;
    protected String id;
    protected int nbUser;
    protected String roomId;
    protected int roomNumber;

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
     * Obtient la valeur de la propriété hotelAddress.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHotelAddress() {
        return hotelAddress;
    }

    /**
     * Définit la valeur de la propriété hotelAddress.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHotelAddress(String value) {
        this.hotelAddress = value;
    }

    /**
     * Obtient la valeur de la propriété hotelName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHotelName() {
        return hotelName;
    }

    /**
     * Définit la valeur de la propriété hotelName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHotelName(String value) {
        this.hotelName = value;
    }

    /**
     * Obtient la valeur de la propriété id.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getId() {
        return id;
    }

    /**
     * Définit la valeur de la propriété id.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setId(String value) {
        this.id = value;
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
     * Obtient la valeur de la propriété roomId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRoomId() {
        return roomId;
    }

    /**
     * Définit la valeur de la propriété roomId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRoomId(String value) {
        this.roomId = value;
    }

    /**
     * Obtient la valeur de la propriété roomNumber.
     * 
     */
    public int getRoomNumber() {
        return roomNumber;
    }

    /**
     * Définit la valeur de la propriété roomNumber.
     * 
     */
    public void setRoomNumber(int value) {
        this.roomNumber = value;
    }

}
