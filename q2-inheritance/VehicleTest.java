// Name: Bernice Dwamena Nkansah
// Student ID: 22482791
void main() {

            Vehicle[] vehicles = {

                    new Trotro(
                            "GR-1234-24",
                            15,
                            5.0,
                            "Madina - Circle"
                    ),

                    new Taxi(
                            "GR-5678-24",
                            10.0,
                            true
                    ),

                    new IntercityBus(
                            "AS-1234-24",
                            50,
                            20.0,
                            "STC"
                    ),

                    new VipBus(
                            "AS-9876-24",
                            40,
                            30.0,
                            "VIP Transport",
                            true
                    )
            };

            for (Vehicle vehicle : vehicles) {

                System.out.println(vehicle.getDetails());

                System.out.printf("Fare for 20 km: GHS %.2f%n",
                        vehicle.calculateFare(20));

                System.out.println();
            }
        }

