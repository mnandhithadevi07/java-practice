import java.util.Scanner;
class Car {
    String carname;
    int model;
    float price;
  void display() {
      System.out.println("Carname: " + carname);
      System.out.println("Model: " + model);
      System.out.println("Price: " + price);
  }
  public static void main(String[] args){
      Car c1= new Car();
      c1.carname = "Hyundai120";
      c1.model = 2025;
      c1.price = 950000.234f;
      c1.display();
      }
}