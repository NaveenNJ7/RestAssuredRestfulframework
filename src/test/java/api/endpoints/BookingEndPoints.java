package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.AuthPojo;
import api.payload.BookingPojo;
import api.payload.PartialBookingPojo;
import io.restassured.response.Response;

public class BookingEndPoints {

	public static Response createToken(AuthPojo tokenpayload)
	{
		 Response response = given()
		.contentType("application/json")
		.body(tokenpayload)
		
		.when()
		.post(routes.post_token_url);
		 
		 return response;
	}
	
	public static Response createBooking(BookingPojo bookpayload)
	{
		Response response = given()
		.contentType("application/json")
		.accept("application/json")
		.body(bookpayload)
		
		.when()
		.post(routes.post_createbooking_url);
		
		return response;
	}
	
	public static Response getSingleBookingId(int bookid)
	{
		Response response = given()
		.pathParam("bookid", bookid)
		
		.when()
		.get(routes.get_specificbookingid_url);
		
		return response;
	}
	
	public static Response updateBooking(BookingPojo bookpayload, String token, int bookid)
	{
		
		
		Response response = given()
		.accept("application/json")
		.contentType("application/json")
		.header("Cookie","token="+token)
		.pathParam("bookid", bookid)
		.body(bookpayload)
		
		.when()
		.put(routes.update_booking_url);
		
		return response;
	}
	
	public static Response partialUpdateBooking(PartialBookingPojo partialbookpayload, String token,int bookid)
	{
		Response response = given()
		.contentType("application/json")
		.accept("application/json")
		.header("Cookie", "token="+token)
		.pathParam("bookid", bookid)
		.body(partialbookpayload)
		
		.when()
		.patch(routes.patch_partialupdatebooking_url);
		
		return response;
	}
	
	public static Response getAllBookingIds()
	{
		Response response = given()
		.when()
		.get(routes.get_allbookingids_url);
		
		return response;
	}
	
	public static Response deleteBooking(int bookid, String token)
	{
		 Response response = given()
		.pathParam("bookid", bookid)
		.header("Cookie","token="+token)
		
		.when()
		.delete(routes.delete_booking_url);
		
		 return response;
	}
	
}
