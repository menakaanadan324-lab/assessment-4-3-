# RideBooking.py

# Inputs given directly in the code
customer_id = "C101"
pickup = "Vellore"
drop = "Katpadi"
distance = 15
passengers = 2
vehicle = "Sedan"
booking_time = 18       # 24-hour format
drivers_available = 5
promo_discount = 50

# Vehicle passenger capacity
capacity = {
    "Bike": 1,
    "Sedan": 4,
    "SUV": 6,
    "Premium": 4
}

# Base fare
base_fare = {
    "Bike": 30,
    "Sedan": 60,
    "SUV": 100,
    "Premium": 150
}

# Validation
if distance <= 0:
    print("Invalid Booking: Distance must be greater than 0")

elif vehicle not in capacity:
    print("Invalid Booking: Vehicle not available")

elif passengers <= 0 or passengers > capacity[vehicle]:
    print("Invalid Booking: Excessive passengers")

elif booking_time < 0 or booking_time > 23:
    print("Invalid Booking: Invalid booking time")

elif drivers_available <= 0:
    print("Invalid Booking: No driver available")

else:
    # Fare calculation
    base = base_fare[vehicle]
    distance_fare = distance * 12

    # Peak hour surcharge: 7 AM-10 AM and 5 PM-9 PM
    if (7 <= booking_time <= 10) or (17 <= booking_time <= 21):
        peak_surcharge = 30
    else:
        peak_surcharge = 0

    # Night surcharge: 10 PM-6 AM
    if booking_time >= 22 or booking_time <= 6:
        night_surcharge = 40
    else:
        night_surcharge = 0

    # Passenger surcharge
    passenger_surcharge = max(0, passengers - 1) * 20

    # Final fare
    total = (base + distance_fare + peak_surcharge +
             night_surcharge + passenger_surcharge)

    final_fare = max(0, total - promo_discount)

    # Driver assignment
    driver = "Driver-101"

    print("----- RIDE BOOKING -----")
    print("Customer ID:", customer_id)
    print("Pickup:", pickup)
    print("Drop:", drop)
    print("Distance:", distance, "km")
    print("Passengers:", passengers)
    print("Vehicle:", vehicle)
    print("Booking Time:", booking_time, ":00")
    print("Base Fare:", base)
    print("Distance Fare:", distance_fare)
    print("Peak Surcharge:", peak_surcharge)
    print("Night Surcharge:", night_surcharge)
    print("Passenger Surcharge:", passenger_surcharge)
    print("Promotional Discount:", promo_discount)
    print("Final Fare: Rs.", final_fare)
    print("Driver Assigned:", driver)
    print("Booking Successful!")
