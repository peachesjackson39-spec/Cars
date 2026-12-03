public class BMW extends Car {
    private String model;

    public BMW(String brand, int year, String color, String model) {
        super(brand, year, color); 
        this.model = model;
    }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Model: " + model);
    }
}
