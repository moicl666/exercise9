public class ERyder {
    private String route;
    private double distance;
    private double fare;

    public ERyder() {
    }

    public ERyder(String route, double distance, double fare) {
        this.route = route;
        this.distance = distance;
        this.fare = fare;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    @Override
    public String toString() {
        return "Route: " + route + ", Distance: " + distance + " miles, Fare: $" + fare;
    }
}

