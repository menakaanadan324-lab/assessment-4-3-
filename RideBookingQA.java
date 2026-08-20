// RideBookingQA.java

public class RideBookingQA {

    static double calculateFare(double distance, int passengers,
                                String vehicle, int time, double discount) {

        double base;

        if (vehicle.equals("Bike"))
            base = 30;
        else if (vehicle.equals("Sedan"))
            base = 60;
        else if (vehicle.equals("SUV"))
            base = 100;
        else if (vehicle.equals("Premium"))
            base = 150;
        else
            return -1;

        if (distance <= 0 || passengers <= 0 ||
            (vehicle.equals("Bike") && passengers > 1) ||
            (vehicle.equals("Sedan") && passengers > 4) ||
            (vehicle.equals("SUV") && passengers > 6) ||
            (vehicle.equals("Premium") && passengers > 4))
            return -1;

        double fare = base + distance * 12;

        // Peak-hour surcharge
        if ((time >= 7 && time <= 10) ||
            (time >= 17 && time <= 21))
            fare += 30;

        // Night surcharge
        if (time >= 22 || time <= 6)
            fare += 40;

        // Passenger surcharge
        fare += (passengers - 1) * 20;

        // Maximum discount = 100
        if (discount > 100)
            discount = 100;

        fare -= discount;

        return Math.max(fare, 0);
    }

    static void test(String name, double distance, int passengers,
                     String vehicle, int time, double discount,
                     int drivers) {

        System.out.println("\nTest: " + name);

        // Driver allocation logic
        if (drivers <= 0) {
            System.out.println("Result: FAIL - Driver unavailable");
            return;
        }

        double fare = calculateFare(distance, passengers,
                                    vehicle, time, discount);

        if (fare < 0)
            System.out.println("Result: FAIL - Invalid booking");
        else {
            System.out.println("Driver Assigned: Driver-101");
            System.out.println("Final Fare: Rs." + fare);
            System.out.println("Result: PASS");
        }
    }

    public static void main(String[] args) {

        // Inputs are given directly in the code

        // 1. Normal booking
        test("Normal Booking",
             10, 2, "Sedan", 14, 20, 3);

        // 2. Peak-hour booking
        test("Peak Hour Booking",
             10, 2, "Sedan", 18, 20, 3);

        // 3. Night booking
        test("Night Booking",
             10, 2, "Sedan", 23, 20, 3);

        // 4. Invalid distance
        test("Invalid Distance",
             0, 2, "Sedan", 14, 20, 3);

        // 5. Invalid passenger count
        test("Invalid Passenger Count",
             10, 10, "Sedan", 14, 20, 3);

        // 6. Unavailable driver
        test("Unavailable Driver",
             10, 2, "Sedan", 14, 20, 0);

        // 7. Maximum discount
        test("Maximum Discount",
             10, 2, "Sedan", 14, 150, 3);

        // 8. Multiple vehicle types
        test("Bike",
             5, 1, "Bike", 14, 10, 2);

        test("SUV",
             15, 5, "SUV", 14, 50, 2);

        test("Premium",
             20, 3, "Premium", 14, 100, 2);

        // 9. Boundary fare value
        test("Boundary Distance",
             1, 1, "Sedan", 14, 0, 2);

        // 10. Driver allocation
        test("Driver Allocation",
             12, 3, "SUV", 19, 30, 1);
    }
}
