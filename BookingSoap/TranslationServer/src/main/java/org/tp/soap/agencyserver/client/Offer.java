
package org.tp.soap.agencyserver.client;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour offer complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>{@code
 * <complexType name="offer">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="availableDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="hotelAddress" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="hotelCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="hotelName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="imageUrl" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nbBeds" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="price" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="roomNumber" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="stars" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "offer", propOrder = {
    "availableDate",
    "hotelAddress",
    "hotelCountry",
    "hotelName",
    "id",
    "imageUrl",
    "nbBeds",
    "price",
    "roomNumber",
    "stars"
})
public class Offer {

    protected String availableDate;
    protected String hotelAddress;
    protected String hotelCountry;
    protected String hotelName;
    protected String id;
    protected String imageUrl;
    protected int nbBeds;
    protected double price;
    protected int roomNumber;
    protected int stars;

    /**
     * Obtient la valeur de la propriété availableDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAvailableDate() {
        return availableDate;
    }

    /**
     * Définit la valeur de la propriété availableDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAvailableDate(String value) {
        this.availableDate = value;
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
     * Obtient la valeur de la propriété hotelCountry.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHotelCountry() {
        return hotelCountry;
    }

    /**
     * Définit la valeur de la propriété hotelCountry.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHotelCountry(String value) {
        this.hotelCountry = value;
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
     * Obtient la valeur de la propriété imageUrl.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImageUrl() {
        return imageUrl;
    }

    /**
     * Définit la valeur de la propriété imageUrl.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImageUrl(String value) {
        this.imageUrl = value;
    }

    /**
     * Obtient la valeur de la propriété nbBeds.
     * 
     */
    public int getNbBeds() {
        return nbBeds;
    }

    /**
     * Définit la valeur de la propriété nbBeds.
     * 
     */
    public void setNbBeds(int value) {
        this.nbBeds = value;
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

    /**
     * Obtient la valeur de la propriété stars.
     * 
     */
    public int getStars() {
        return stars;
    }

    /**
     * Définit la valeur de la propriété stars.
     * 
     */
    public void setStars(int value) {
        this.stars = value;
    }

}
