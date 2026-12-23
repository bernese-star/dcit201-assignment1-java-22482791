// Name: Bernice Dwamena
// Student ID: 22482791
// Question 2: Iheritance
public class Trotro extends Vehicle{ private String route;

    public Trotro(String registrationNumber,
                  int capacity,
                  double baseFare,
                  String route) {

        super(registrationNumber, capacity, baseFare);

        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}

