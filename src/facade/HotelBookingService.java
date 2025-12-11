package facade;

import java.util.UUID;

/*
 * Role: Subsystem service. Handles hotel reservation as part of the trip
 */
public class HotelBookingService {

	/*
	 * Books a hotel for the given trip request
	 */
	public String bookHotel(TripRequest tripRequest)
	{
		String destination=tripRequest.destination();
		String checkInDate=tripRequest.departure().toString();
		String checkOutDate=tripRequest.returnDate().toString();
		int guests=tripRequest.guests();
		System.out.println("-------------------------HOTEL BOOKING--------------");
		System.out.println("Hotel: "+destination);
		System.out.println("Check In Date: "+checkInDate);
		System.out.println("Check Out Date: "+checkOutDate);
		System.out.println("Guests: "+guests);
		System.out.println("------------------------------------------------------");
		System.out.println();
		return "HOTEL-"+UUID.randomUUID();
	}
}
