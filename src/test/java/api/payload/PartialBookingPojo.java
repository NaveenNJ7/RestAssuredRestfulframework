package api.payload;

public class PartialBookingPojo {

	//just wanted change only price value
	
	private int totalprice;
	
	public void setTotalPrice(int totalprice)
	{
		this.totalprice = totalprice;
	}
	
	public int getTotalPrice()
	{
		return totalprice;
	}
}
