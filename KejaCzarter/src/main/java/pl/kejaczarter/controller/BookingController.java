package pl.kejaczarter.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.kejaczarter.model.Booking;
import pl.kejaczarter.model.Yacht;
import pl.kejaczarter.repository.BookingRepository;
import pl.kejaczarter.repository.YachtRepository;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;
    private final YachtRepository yachtRepository;

    public BookingController(BookingRepository bookingRepository, YachtRepository yachtRepository) {
        this.bookingRepository = bookingRepository;
        this.yachtRepository = yachtRepository;
    }

    @GetMapping("/booking/{id}")
    public String bookingForm(@PathVariable Long id, Model model) {
        Yacht yacht = yachtRepository.findById(id).orElseThrow();
        model.addAttribute("yacht", yacht);
        return "booking";
    }

    @PostMapping("/booking/{id}")
    public String saveBooking(@PathVariable Long id,
                              @RequestParam String customerName,
                              @RequestParam String startDate,
                              @RequestParam String endDate) {
        Yacht yacht = yachtRepository.findById(id).orElseThrow();

        Booking booking = new Booking();
        booking.setCustomerName(customerName);
        booking.setStartDate(startDate);
        booking.setEndDate(endDate);
        booking.setYacht(yacht);

        bookingRepository.save(booking);
        return "success";
    }

    @GetMapping("/bookings")
    public String bookings(Model model) {
        model.addAttribute("bookings", bookingRepository.findAll());
        return "bookings";
    }
}
