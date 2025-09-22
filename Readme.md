# 🚗 Parking Lot Management System (Spring Boot)

A Spring Boot application to manage parking lots with secure authentication, slot allocation, ticketing, and payments.  
Supports Google OAuth2 login for authentication with `USER` and `ADMIN` roles.

---

## ✨ Features

**Authentication & Authorization**
    - Google OAuth2 login
    - Roles:
        - **USER**: Park/retrieve vehicles, pay fees
        - **ADMIN**: Configure pricing, add/remove slots
    - Unauthorized users blocked from restricted APIs
**Parking Management**
    - Multiple floors & entry gates
    - Slot allocation strategy (nearest available, strategy pattern)
    - Prevents double allocation with DB locks
    - Rejects entry if lot is full
**Ticketing**
    - Entry generates a ticket:
        - Vehicle details
        - Slot number
        - Entry timestamp
    - Exit calculates charges & generates receipt
    - Prevents exit without payment
**Payments**
    - Vehicle-based pricing (Bike < Car < Truck)
    - Atomic transactions:
         Free slot only after successful payment
         Slot stays occupied if payment fails
    - MockPaymentGateway (extensible → Stripe/Razorpay)

**Database**
    - H2 in-memory database
    - Auto schema creation
    - Preloaded sample slots in `data.sql`

---

## 🏗 Tech Stack

- **Java 21**
- **Spring Boot 3.5.x**
- **Spring Security 6 (OAuth2)**
- **Spring Data JPA + Hibernate**
- **H2 Database**
- **JUnit 5 + Mockito**

---

## 📂 Project Structure

