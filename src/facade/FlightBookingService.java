package facade;

import java.util.UUID;

/*
 * Role: Subsystem service Handles flight reservations as part of the trip
 */
public class FlightBookingService {

	/*
	 * Book flight 
	 */
	public String bookFlight(TripRequest tripRequest)
	{
		String origin=tripRequest.origin();
		String destination=tripRequest.destination();
		String departureDate=tripRequest.departure().toString();
		String returnDate=tripRequest.returnDate().toString();
		int guests=tripRequest.guests();
		
		//Simulate the flight booking
		System.out.println("-----------------------FLIGHT BOOKING------------------------");
		System.out.println(origin+"----->"+destination);
		System.out.println("Departure Date: "+departureDate);
		System.out.println("Return Date: "+returnDate);
		System.out.println("Guests: "+guests);
		System.out.println("--------------------------------------------------------------");
		System.out.println();
		return "FL-"+UUID.randomUUID();
	}
}
