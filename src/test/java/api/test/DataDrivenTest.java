package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.BookingEndPoints;
import api.payload.AuthPojo;
import api.payload.BookingDatesPojo;
import api.payload.BookingPojo;
import api.utilities.DataProperties;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTest {

	
	String token;
	
	@Test(priority=1)
	public void testToken()
	{
		DataProperties data = new DataProperties();
		String username = data.getData().getString("username");
		String password = data.getData().getString("password");
		
		AuthPojo auth = new AuthPojo();
		auth.setUsername(username);
		auth.setPassword(password);
		Response response = BookingEndPoints.createToken(auth);
		response.then().log().body();
		 token = response.jsonPath().getString("token");
		
	   Assert.assertEquals(response.getStatusCode(), 200);
	
	}
	
	@Test(priority=2, dataProvider="Data", dataProviderClass = DataProviders.class)
	public void testCreateBooking(String firstname,String lastname, String totalprice,String depositpaid,String checkin, String checkout,String additionalneeds)
	{
		BookingPojo bookpayload = new BookingPojo();
		bookpayload.setFirstname(firstname);
		bookpayload.setLastname(lastname);
		bookpayload.setTotalprice(Integer.parseInt(totalprice));
		bookpayload.setDepositpaid(Boolean.parseBoolean(depositpaid));
		
		BookingDatesPojo bookingdates = new BookingDatesPojo();
		bookingdates.setCheckin(checkin);
		bookingdates.setCheckout(checkout);
		
		bookpayload.setBookingdates(bookingdates);
		bookpayload.setAdditionalneeds(additionalneeds);
		
		Response response = BookingEndPoints.createBooking(bookpayload);
		response.then().log().body();
		//firstname = response.jsonPath().getString("firstname");
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		int bookid = response.jsonPath().getInt("bookingid");
		
		Response Deleteresponse = BookingEndPoints.deleteBooking(bookid, token);
		Assert.assertEquals(Deleteresponse.getStatusCode(), 201);
	}
	
}
