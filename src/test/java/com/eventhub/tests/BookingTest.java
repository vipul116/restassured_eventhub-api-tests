package com.eventhub.tests;

import com.eventhub.models.request.BookingRequest;
import com.eventhub.models.request.EventRequest;
import com.eventhub.models.request.RegisterRequest;
import com.eventhub.models.response.BookingResponse;
import com.eventhub.services.AuthService;
import com.eventhub.services.BookingService;
import com.eventhub.services.EventService;
import com.eventhub.specs.RequestSpecs;
import com.eventhub.specs.ResponseSpecs;
import com.eventhub.utils.TestDataReader;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.hamcrest.Matchers.equalTo;

public class BookingTest extends BaseTest {
    private EventService eventService;
    private BookingService bookingService;
    private int eventId;
    private int bookingId;
    private String bookingRef;
    @BeforeClass(alwaysRun = true)
    public void setUp() {
        String email = "qa_" + System.currentTimeMillis() + "@example.com";
        String token = new AuthService().register(new RegisterRequest(email, "password@12345"))
                .then().spec(ResponseSpecs.created()).extract().path("token");
        eventService = new EventService(token);
        bookingService = new BookingService(token);
        eventId = createEvent(500);
    }

    private int createEvent(int seats) {
        EventRequest event = TestDataReader.read("testdata/event.json", EventRequest.class);
        event.setEventDate(Instant.now().plus(30, ChronoUnit.DAYS).toString());
        event.setTotalSeats(seats);
        return  eventService.create(event).then().spec(ResponseSpecs.created())
                .extract().path("data.id");
    }
    private BookingRequest booking (int forEventid, int quantity){
        BookingRequest booking =  TestDataReader.read("testdata/booking.json", BookingRequest.class);
        booking.setEventId(forEventid);
        booking.setQuantity(quantity);
        return booking;
    }

    @Test(groups = "smoke")
    public void testCreateBooking() {

        BookingResponse response = bookingService.create(booking(eventId, 2))
                .then().spec(ResponseSpecs.created())
                .extract().as(BookingResponse.class);
        bookingId = response.getData().getId();
        bookingRef = response.getData().getBookingRef();
        Assert.assertEquals(response.getData().getStatus(), "confirmed");
        Assert.assertEquals(response.getData().getQuantity(), 2);
        Assert.assertEquals(Double.parseDouble(response.getData().getTotalPrice()), 3000.0);
    }
    @Test(groups = "smoke", dependsOnMethods = "testCreateBooking")
    public void GetBookingByIdAndRef(){
        bookingService.getByRef(bookingRef).then().spec(ResponseSpecs.ok())
                .body("data.bookingRef", equalTo(bookingRef));
        bookingService.getById(bookingId).then().spec(ResponseSpecs.ok())
                .body("data.id", equalTo(bookingId));
    }
    @Test(groups = "smoke", dependsOnMethods = "GetBookingByIdAndRef")
    public void testCancelBooking(){
        bookingService.cancel(bookingId).then().spec(ResponseSpecs.ok());
        bookingService.getById(bookingId).then().statusCode(404);
    }

    @DataProvider(name="invalidQuantities")
    public Object[][] invalidQuantities() {
            return new Object[][]{{0},{-1},{11}};
    }
    @Test(dataProvider = "invalidQuantities")
    public void bookingShouldFailForInvalidQuantity(int quantity){
        bookingService.create(booking(eventId, quantity)).then().statusCode(400);
    }

    // Runs last: creating a second event updates the first one in this API
    @Test(dependsOnMethods = "testCancelBooking", alwaysRun = true)
    public void overbookingShouldFail(){
        int smalleventId = createEvent(1);
        bookingService.create(booking(smalleventId, 2)).then().statusCode(400)
                .body("error", equalTo("Only 1 seat(s) available, but 2 requested"));
        eventService.delete(smalleventId);
    }
    @AfterClass(alwaysRun = true)
    public void cleanUp(){
        eventService.delete(eventId);
    }

}
