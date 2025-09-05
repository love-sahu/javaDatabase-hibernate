package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="LaptopHouse")
public class Laptop {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    @Column(name = "Laptop_Id")
    int Laptop_Id;

    @Column(name="Brand")
    private String brandName;

    @Column(name="Model")
    String model;

    @Column(name="processer")
    String processer;

    @Column(name="RAM")
    int ram;

    @Column(name="price")
    double price;
public Laptop(){
    super();
}
    public Laptop(String brandName, String model, String processer, int ram, double price) {
        this.brandName = brandName;
        this.model = model;
        this.processer = processer;
        this.ram = ram;
        this.price = price;
    }

    public int getLaptop_Id() {
        return Laptop_Id;
    }

    public void setLaptop_Id(int laptop_Id) {
        Laptop_Id = laptop_Id;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getProcesser() {
        return processer;
    }

    public void setProcesser(String processer) {
        this.processer = processer;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "Laptop_Id=" + Laptop_Id +
                ", brandName='" + brandName + '\'' +
                ", model='" + model + '\'' +
                ", processer='" + processer + '\'' +
                ", ram=" + ram +
                ", price=" + price +
                '}';
    }
}
