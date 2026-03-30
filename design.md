# Movie Ticket Booking System Design

```mermaid
classDiagram
    class User {
        -String id
        -String name
        -String email
        -String phone
    }

    class Movie {
        -String id
        -String title
        -String description
        -int durationInMins
        -String language
        -Date releaseDate
    }

    class Cinema {
        -String id
        -String name
        -Location location
        -List~CinemaHall~ halls
    }

    class Location {
        -String street
        -String city
        -String state
        -String zipCode
    }

    class CinemaHall {
        -String id
        -String name
        -int totalSeats
        -List~Show~ shows
    }

    class Seat {
        -String id
        -int rowNo
        -int seatNo
        -SeatType type
        -SeatStatus status
        -double price
    }

    class Show {
        -String id
        -Movie movie
        -Date startTime
        -Date endTime
        -CinemaHall cinemaHall
        -List~Seat~ seats
    }

    class Booking {
        -String id
        -User user
        -Show show
        -List~Seat~ seats
        -double totalAmount
        -BookingStatus status
        -Date bookingTime
        -Payment payment
    }

    class Payment {
        -String id
        -double amount
        -Date paymentDate
        -PaymentStatus status
        -String transactionId
    }

    class SeatStatus {
        <<enumeration>>
        AVAILABLE
        BOOKED
        RESERVED
    }

    class SeatType {
        <<enumeration>>
        REGULAR
        PREMIUM
        VIP
    }

    class BookingStatus {
        <<enumeration>>
        PENDING
        CONFIRMED
        CANCELLED
    }

    class PaymentStatus {
        <<enumeration>>
        PENDING
        COMPLETED
        FAILED
        REFUNDED
    }

    Cinema "1" *-- "many" CinemaHall
    CinemaHall "1" *-- "many" Show
    Show "1" *-- "many" Seat
    Show "many" o-- "1" Movie
    Booking "1" o-- "many" Seat
    Booking "1" o-- "1" Show
    Booking "1" o-- "1" User
    Booking "1" *-- "1" Payment
```
