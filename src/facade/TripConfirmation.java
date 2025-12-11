package facade;

/*
 * Value object representing the trip confirmation
 */
public record TripConfirmation(String tripId,
		String flightRef,
		String hotelRef,
		String paymentRef) {

}
