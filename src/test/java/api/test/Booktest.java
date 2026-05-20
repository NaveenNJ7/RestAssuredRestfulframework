package api.test;

import java.time.LocalDate;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import  org.testng.asserts.Assertion;
import com.github.javafaker.Faker;

import api.endpoints.BookingEndPoints;
import api.payload.AuthPojo;
import api.payload.BookingDatesPojo;
import api.payload.BookingPojo;
import api.payload.PartialBookingPojo;
import api.utilities.DataProperties;

import io.restassured.response.Response;

public class Booktest {

	Faker faker;
	Random random;
	AuthPojo auth;
	PartialBookingPojo partialbookpayload;
	BookingPojo bookpayload;
	BookingDatesPojo bookingdates;
	DataProperties data;
	String token;
	int bookid;
	
	public Logger logger;
	
	@BeforeTest
	public void setUp()
	{
		data = new DataProperties();
		String username = data.getData().getString("username");
		String password = data.getData().getString("password");
		auth = new AuthPojo();
		auth.setUsername(username);
		auth.setPassword(password);
		
		random = new Random();
		
		bookingdates = new BookingDatesPojo();
		LocalDate checkinDate =  LocalDate.now().plusDays(random.nextInt(30));
		LocalDate checkoutDate =  LocalDate.now().plusDays(random.nextInt(10)+1);
		
		bookingdates.setCheckin(checkinDate.toString());
		bookingdates.setCheckout(checkoutDate.toString());
		
		bookpayload = new BookingPojo();
		faker = new Faker();
		
		bookpayload.setFirstname(faker.name().firstName());
		bookpayload.setLastname(faker.name().lastName());
		bookpayload.setTotalprice(faker.number().numberBetween(100, 200));
		bookpayload.setDepositpaid(faker.bool().bool());
		bookpayload.setBookingdates(bookingdates);
		bookpayload.setAdditionalneeds(faker.options().option("Breakfast","Lunch","Dinner","Snacks"));
		
		partialbookpayload = new PartialBookingPojo();
		partialbookpayload.setTotalPrice(faker.number().numberBetween(201, 300));
		
		logger  = LogManager.getLogger(this.getClass());
	}
	
	
	@Test(priority=1)
	public void testToken()
	{
		logger.info("*****token started to create*****");
		Response response = BookingEndPoints.createToken(auth);
		response.then().log().body();
		 token = response.jsonPath().getString("token");
		
	   Assert.assertEquals(response.getStatusCode(), 200);
	   logger.info("*****Token generated*****");
	}
	
	@Test(priority=2)
	public void testCreateBooking()
	{
		logger.info("*****started to create booking*****");
		
		Response response = BookingEndPoints.createBooking(bookpayload);
		response.then().log().all();
		 bookid = response.jsonPath().getInt("bookingid");
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*****Booking created*****");
	}
	
	@Test(priority=3)
	public void testGetSingleBookingId()
	{
		logger.info("*****started to get single booking*****");
		
		Response response = BookingEndPoints.getSingleBookingId(bookid);
	/*	int singleBookingId = response.jsonPath().getInt("bookingid");
		System.out.println("Gettting created single book id :"+singleBookingId); */
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*****Single booking id displayed*****");
	}
	
	@Test(priority=4)
	public void testUpdateBooking()
	{
		logger.info("*****started to update booking*****");
		
		Response response = BookingEndPoints.updateBooking(bookpayload, token, bookid);
		response.then().log().body();
	/*	int updatedBookingId = response.jsonPath().getInt("bookingid");
		System.out.println("Updated booking id :"+updatedBookingId); */
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*****Updating booking is completed*****");
	}
	
	
	@Test(priority=5)
	public void testPartialBooking()
	{
		logger.info("*****started to update partial booking*****");
		
		Response response = BookingEndPoints.partialUpdateBooking(partialbookpayload, token,bookid);
		response.then().log().body();
	/*	int partialBookingId = response.jsonPath().getInt("bookingid");
		System.out.println("Partial booking id :"+partialBookingId);  */
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*****Partial updated booking completed*****");
	}
	
	@Test(priority=6)
	public void testGetAllBookingIds()
	{
		logger.info("*****started to get all booking*****");
		
		Response response = BookingEndPoints.getAllBookingIds();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*****Displayed all booking IDs*****");
	}
	
//	@Test(priority=7)
	public void testDeleteBooking()
	{
		Response response = BookingEndPoints.deleteBooking(bookid, token);
		Assert.assertEquals(response.getStatusCode(), 201);
	}
	
	
}
