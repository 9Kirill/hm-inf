public class car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private String color;
    private double price;
    private String regnumber;

    public car(int id, String brand, String model, int year, String color, double price, String regnumber) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.regnumber = regnumber;
    }
    public int getId() {
        return id;
    }
    public int setId(int id) {
        this.id = id;
        return 0;
    }

    public String getBrand() {
        return brand;
    }
    public String setBrand(String brand) {
        this.brand = brand;
        return null;
    }

    public String getModel() {
        return model;
    }
    public String setModel(String model) {
        this.model = model;
        return null;
    }

    public int getYear() {
        return year;
    }
    public int setYear(int year) {
        this.year = year;
        return 0;
    }

    public String getColor() {
        return color;
    }
    public String setColor(String color) {
        this.color = color;
        return null;
    }

    public double getPrice() {
        return price;
    }
    public double setPrice(double price) {
        this.price = price;
        return 0;
    }

    public String getRegnumber() {
        return regnumber;
    }
    public String setRegnumber(String regnumber) {
        this.regnumber = regnumber;
        return null;
    }
    
    



















}