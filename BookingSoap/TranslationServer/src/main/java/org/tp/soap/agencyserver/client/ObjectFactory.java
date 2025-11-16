
package org.tp.soap.agencyserver.client;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the org.tp.soap.agencyserver.client package. 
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

    private static final QName _CreateCustomer_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "createCustomer");
    private static final QName _CreateCustomerResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "createCustomerResponse");
    private static final QName _DeleteBooking_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "deleteBooking");
    private static final QName _DeleteBookingResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "deleteBookingResponse");
    private static final QName _GetAgency_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getAgency");
    private static final QName _GetAgencyResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getAgencyResponse");
    private static final QName _GetCustomer_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getCustomer");
    private static final QName _GetCustomerResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getCustomerResponse");
    private static final QName _GetMyBookings_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getMyBookings");
    private static final QName _GetMyBookingsResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getMyBookingsResponse");
    private static final QName _GetOffers_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getOffers");
    private static final QName _GetOffersResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "getOffersResponse");
    private static final QName _MakeBooking_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "makeBooking");
    private static final QName _MakeBookingResponse_QNAME = new QName("http://service.bookingserver.soap.tp.org/", "makeBookingResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: org.tp.soap.agencyserver.client
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CreateCustomer }
     * 
     * @return
     *     the new instance of {@link CreateCustomer }
     */
    public CreateCustomer createCreateCustomer() {
        return new CreateCustomer();
    }

    /**
     * Create an instance of {@link CreateCustomerResponse }
     * 
     * @return
     *     the new instance of {@link CreateCustomerResponse }
     */
    public CreateCustomerResponse createCreateCustomerResponse() {
        return new CreateCustomerResponse();
    }

    /**
     * Create an instance of {@link DeleteBooking }
     * 
     * @return
     *     the new instance of {@link DeleteBooking }
     */
    public DeleteBooking createDeleteBooking() {
        return new DeleteBooking();
    }

    /**
     * Create an instance of {@link DeleteBookingResponse }
     * 
     * @return
     *     the new instance of {@link DeleteBookingResponse }
     */
    public DeleteBookingResponse createDeleteBookingResponse() {
        return new DeleteBookingResponse();
    }

    /**
     * Create an instance of {@link GetAgency }
     * 
     * @return
     *     the new instance of {@link GetAgency }
     */
    public GetAgency createGetAgency() {
        return new GetAgency();
    }

    /**
     * Create an instance of {@link GetAgencyResponse }
     * 
     * @return
     *     the new instance of {@link GetAgencyResponse }
     */
    public GetAgencyResponse createGetAgencyResponse() {
        return new GetAgencyResponse();
    }

    /**
     * Create an instance of {@link GetCustomer }
     * 
     * @return
     *     the new instance of {@link GetCustomer }
     */
    public GetCustomer createGetCustomer() {
        return new GetCustomer();
    }

    /**
     * Create an instance of {@link GetCustomerResponse }
     * 
     * @return
     *     the new instance of {@link GetCustomerResponse }
     */
    public GetCustomerResponse createGetCustomerResponse() {
        return new GetCustomerResponse();
    }

    /**
     * Create an instance of {@link GetMyBookings }
     * 
     * @return
     *     the new instance of {@link GetMyBookings }
     */
    public GetMyBookings createGetMyBookings() {
        return new GetMyBookings();
    }

    /**
     * Create an instance of {@link GetMyBookingsResponse }
     * 
     * @return
     *     the new instance of {@link GetMyBookingsResponse }
     */
    public GetMyBookingsResponse createGetMyBookingsResponse() {
        return new GetMyBookingsResponse();
    }

    /**
     * Create an instance of {@link GetOffers }
     * 
     * @return
     *     the new instance of {@link GetOffers }
     */
    public GetOffers createGetOffers() {
        return new GetOffers();
    }

    /**
     * Create an instance of {@link GetOffersResponse }
     * 
     * @return
     *     the new instance of {@link GetOffersResponse }
     */
    public GetOffersResponse createGetOffersResponse() {
        return new GetOffersResponse();
    }

    /**
     * Create an instance of {@link MakeBooking }
     * 
     * @return
     *     the new instance of {@link MakeBooking }
     */
    public MakeBooking createMakeBooking() {
        return new MakeBooking();
    }

    /**
     * Create an instance of {@link MakeBookingResponse }
     * 
     * @return
     *     the new instance of {@link MakeBookingResponse }
     */
    public MakeBookingResponse createMakeBookingResponse() {
        return new MakeBookingResponse();
    }

    /**
     * Create an instance of {@link CustomerModel }
     * 
     * @return
     *     the new instance of {@link CustomerModel }
     */
    public CustomerModel createCustomerModel() {
        return new CustomerModel();
    }

    /**
     * Create an instance of {@link BookingModel }
     * 
     * @return
     *     the new instance of {@link BookingModel }
     */
    public BookingModel createBookingModel() {
        return new BookingModel();
    }

    /**
     * Create an instance of {@link Offer }
     * 
     * @return
     *     the new instance of {@link Offer }
     */
    public Offer createOffer() {
        return new Offer();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateCustomer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateCustomer }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "createCustomer")
    public JAXBElement<CreateCustomer> createCreateCustomer(CreateCustomer value) {
        return new JAXBElement<>(_CreateCustomer_QNAME, CreateCustomer.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateCustomerResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateCustomerResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "createCustomerResponse")
    public JAXBElement<CreateCustomerResponse> createCreateCustomerResponse(CreateCustomerResponse value) {
        return new JAXBElement<>(_CreateCustomerResponse_QNAME, CreateCustomerResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DeleteBooking }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DeleteBooking }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "deleteBooking")
    public JAXBElement<DeleteBooking> createDeleteBooking(DeleteBooking value) {
        return new JAXBElement<>(_DeleteBooking_QNAME, DeleteBooking.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DeleteBookingResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DeleteBookingResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "deleteBookingResponse")
    public JAXBElement<DeleteBookingResponse> createDeleteBookingResponse(DeleteBookingResponse value) {
        return new JAXBElement<>(_DeleteBookingResponse_QNAME, DeleteBookingResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAgency }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAgency }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getAgency")
    public JAXBElement<GetAgency> createGetAgency(GetAgency value) {
        return new JAXBElement<>(_GetAgency_QNAME, GetAgency.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAgencyResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAgencyResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getAgencyResponse")
    public JAXBElement<GetAgencyResponse> createGetAgencyResponse(GetAgencyResponse value) {
        return new JAXBElement<>(_GetAgencyResponse_QNAME, GetAgencyResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCustomer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetCustomer }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getCustomer")
    public JAXBElement<GetCustomer> createGetCustomer(GetCustomer value) {
        return new JAXBElement<>(_GetCustomer_QNAME, GetCustomer.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCustomerResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetCustomerResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getCustomerResponse")
    public JAXBElement<GetCustomerResponse> createGetCustomerResponse(GetCustomerResponse value) {
        return new JAXBElement<>(_GetCustomerResponse_QNAME, GetCustomerResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMyBookings }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetMyBookings }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getMyBookings")
    public JAXBElement<GetMyBookings> createGetMyBookings(GetMyBookings value) {
        return new JAXBElement<>(_GetMyBookings_QNAME, GetMyBookings.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMyBookingsResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetMyBookingsResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getMyBookingsResponse")
    public JAXBElement<GetMyBookingsResponse> createGetMyBookingsResponse(GetMyBookingsResponse value) {
        return new JAXBElement<>(_GetMyBookingsResponse_QNAME, GetMyBookingsResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetOffers }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetOffers }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getOffers")
    public JAXBElement<GetOffers> createGetOffers(GetOffers value) {
        return new JAXBElement<>(_GetOffers_QNAME, GetOffers.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetOffersResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetOffersResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "getOffersResponse")
    public JAXBElement<GetOffersResponse> createGetOffersResponse(GetOffersResponse value) {
        return new JAXBElement<>(_GetOffersResponse_QNAME, GetOffersResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link MakeBooking }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link MakeBooking }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "makeBooking")
    public JAXBElement<MakeBooking> createMakeBooking(MakeBooking value) {
        return new JAXBElement<>(_MakeBooking_QNAME, MakeBooking.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link MakeBookingResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link MakeBookingResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.bookingserver.soap.tp.org/", name = "makeBookingResponse")
    public JAXBElement<MakeBookingResponse> createMakeBookingResponse(MakeBookingResponse value) {
        return new JAXBElement<>(_MakeBookingResponse_QNAME, MakeBookingResponse.class, null, value);
    }

}
