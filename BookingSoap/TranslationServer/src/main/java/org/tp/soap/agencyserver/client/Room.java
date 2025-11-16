
package org.tp.soap.agencyserver.client;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour room complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>{@code
 * <complexType name="room">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="bookings" type="{http://service.bookingserver.soap.tp.org/}booking" maxOccurs="unbounded" minOccurs="0"/>
 *         <element name="hotel" type="{http://service.bookingserver.soap.tp.org/}hotel" minOccurs="0"/>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="inactive" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         <element name="nbMaxUser" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="number" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="price" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="urlImage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "room", propOrder = {
    "bookings",
    "hotel",
    "id",
    "inactive",
    "nbMaxUser",
    "number",
    "price",
    "urlImage"
})
public class Room {

    @XmlElement(nillable = true)
    protected List<Booking> bookings;
    protected Hotel hotel;
    protected String id;
    protected boolean inactive;
    protected int nbMaxUser;
    protected int number;
    protected double price;
    protected String urlImage;

    /**
     * Gets the value of the bookings property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the bookings property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBookings().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Booking }
     * 
     * 
     * @return
     *     The value of the bookings property.
     */
    public List<Booking> getBookings() {
        if (bookings == null) {
            bookings = new ArrayList<>();
        }
        return this.bookings;
    }

    /**
     * Obtient la valeur de la propriété hotel.
     * 
     * @return
     *     possible object is
     *     {@link Hotel }
     *     
     */
    public Hotel getHotel() {
        return hotel;
    }

    /**
     * Définit la valeur de la propriété hotel.
     * 
     * @param value
     *     allowed object is
     *     {@link Hotel }
     *     
     */
    public void setHotel(Hotel value) {
        this.hotel = value;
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
     * Obtient la valeur de la propriété inactive.
     * 
     */
    public boolean isInactive() {
        return inactive;
    }

    /**
     * Définit la valeur de la propriété inactive.
     * 
     */
    public void setInactive(boolean value) {
        this.inactive = value;
    }

    /**
     * Obtient la valeur de la propriété nbMaxUser.
     * 
     */
    public int getNbMaxUser() {
        return nbMaxUser;
    }

    /**
     * Définit la valeur de la propriété nbMaxUser.
     * 
     */
    public void setNbMaxUser(int value) {
        this.nbMaxUser = value;
    }

    /**
     * Obtient la valeur de la propriété number.
     * 
     */
    public int getNumber() {
        return number;
    }

    /**
     * Définit la valeur de la propriété number.
     * 
     */
    public void setNumber(int value) {
        this.number = value;
    }

    /**
     * Obtient la valeur de la propriété price.
     * 
     */
    public double getPrice() {
        return price;
    }

    /**
     * Définit la valeur de la propriété price.
     * 
     */
    public void setPrice(double value) {
        this.price = value;
    }

    /**
     * Obtient la valeur de la propriété urlImage.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUrlImage() {
        return urlImage;
    }

    /**
     * Définit la valeur de la propriété urlImage.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUrlImage(String value) {
        this.urlImage = value;
    }

}
