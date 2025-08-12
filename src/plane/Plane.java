package plane;

public class Plane {

    private String model;
    private String Country;
    private int year;
    private int hours;
    private String Military;
    private double weight;
    private double wingspan;
    private double topSpeed;
    private int seats;
    private double cost;

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public String getMilitary() {
        return Military;
    }

    public void setMilitary(String military) {
        Military = military;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(double topSpeed) {
        this.topSpeed = topSpeed;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWingspan() {
        return wingspan;
    }

    public void setWingspan(double wingspan) {
        this.wingspan = wingspan;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }


    public Plane create(String model, String country, int year, int hours, String military, double weight, double wingspan, double topSpeed, int seats, double cost) {
        this.setModel(model);
        this.setCountry(Country);
        this.setYear(year);
        this.setHours(hours);
        this.setMilitary(Military);
        this.setWeight(weight);
        this.setWingspan(wingspan);
        this.setTopSpeed(topSpeed);
        this.setSeats(seats);
        this.setCost(cost);
    }


}




