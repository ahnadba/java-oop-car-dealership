package project.hw4.cardealership;

import java.io.FileWriter;
import java.io.IOException;

public class Car {
public int carNumber;
private int carYear;
private String manufactur;
private int miles;
private double price;

public Car(int carNumber, int carYear, String manufactur, int miles, double price){
    if ((String.valueOf(carNumber)).length() !=6 ) {
        throw new IllegalArgumentException("Car number must be 6 digits.");
    }
if (carYear <2017 || carYear > 2023){
    throw new IllegalArgumentException("Car year must be between 2017 and 2023.");
}
if (manufactur == null){
    throw new IllegalArgumentException("Manufactur name can't be empty.");
}
if (miles <0){
    throw new IllegalArgumentException("Miles cannot be negative.");
}
if (price<0){
    throw new IllegalArgumentException("Price cannot be negative.");
}
this.carNumber = carNumber;
this.carYear = carYear;
this.manufactur = manufactur;
this.miles = miles;
this.price = price;

}
public String toString(){
    return carNumber+" "+carYear+" "+manufactur+" "+miles+" "+price;
}
public void carSale(double x){
if (x<0){
    throw new IllegalArgumentException("Enter a positive number please.");
}
if (x>=100){
    throw new IllegalArgumentException("Enter a number between 0-100 please.");
}
double sale = (x / 100) * this.price;
if (sale > 5000){
    throw new IllegalArgumentException("Sale cannot be 5000 or more.");
}
this.price -= sale;
}

public void sold(String path) {
    try (FileWriter sold = new FileWriter(path,true);) {
        sold.write("\n");
        sold.write(this.toString());
    }
catch (IOException e) {
    e.printStackTrace();
}


}

    public int getCarNumber() {
        return carNumber;
    }

    public int getCarYear() {
        return carYear;
    }

    public String getManufactur() {
        return manufactur;
    }

    public int getMiles() {
        return miles;
    }

    public double getPrice() {
        return price;
    }
}
