import { useSelector } from "react-redux";

const OrderSummary = () => {
  const { movie, seats: selectedSeats, amount: bookingAmount } = useSelector(state => state.booking);
    return (
    <div>
      <h2>Order Summary</h2>
      <div className="mt-4">
        <h3>Booking Summary</h3>
        <p>Movie: {movie.title}</p>
        <p>Selected Seats: {selectedSeats.join(", ")}</p>
        <p>Total Amount: {bookingAmount}</p>
      </div>
    </div>
  );
};

export default OrderSummary;