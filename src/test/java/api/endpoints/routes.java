package api.endpoints;

public class routes {

	
	public static String base_url = "https://restful-booker.herokuapp.com";
	public static String post_token_url = base_url+"/auth";
	public static String get_allbookingids_url = base_url+"/booking";
	public static String get_specificbookingid_url = base_url+"/booking/{bookid}";
	public static String post_createbooking_url = base_url+"/booking";
	public static String update_booking_url = base_url+"/booking/{bookid}";
	public static String patch_partialupdatebooking_url=base_url+"/booking/{bookid}";
	public static String delete_booking_url = base_url+"/booking/{bookid}";
}
