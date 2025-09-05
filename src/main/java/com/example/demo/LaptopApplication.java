package com.example.demo;

import com.example.demo.DAO.laptopDAO;
import com.example.demo.entity.Laptop;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LaptopApplication {

@Bean
public CommandLineRunner commandLineRunner(laptopDAO laptop){
    return  runner->{
        Scanner sc=new Scanner(System.in);


        for(;;){
            System.out.println("---- -choose any one option from below-------");
            System.out.println(":1: for inserting data in the DATABASE");
            System.out.println(":2: fetch laptop data from the DATABASE by Id");
            System.out.println(":3: update data by ID");
            System.out.println(":4: fetch All detail  laptop ");
            System.out.println(":5 delete data by Id");
            System.out.println(":6:EXIT");

            //add laptop
            //fetch laptop by id
            //fetch laptop by imei number
            //update laptop details by id
            //remove laptop
            //exit
           switch (sc.nextInt()){
               case 1 ->{
                   System.out.println("enter  Brand name");
                   String name=sc.nextLine();
                   sc.nextLine();
                   System.out.println("enter model");
                   String model=sc.nextLine();
                   System.out.println("enter processer");
                   String processer=sc.nextLine();
                   System.out.println("enter laptop ram");
                   int ram=sc.nextInt();
                   System.out.println("enter price of laptop");
                   double price=sc.nextDouble();
                   laptop.save(new Laptop( name,  model,  processer,  ram,  price));
                   break;
               }
               case 2 ->{
                        System.out.println("enter Id for entering data");
                        int id=sc.nextInt();
                 if (laptop.findByID(id)!=null) System.out.println(laptop.findByID(sc.nextInt()));
                 else System.out.println("entered id is envalid");
               }
               case 3 ->{
                          System.out.println("Enter id for updation ");
                          laptop.update(sc.nextInt());
               }
               case 4 ->{

                List<Laptop> list=laptop.fetchAll();
                   list.stream().forEach(ele->System.out.println(ele));
               }
               case 5 ->{
                   System.out.println("enter id for deleting perticular row");
                    laptop.deleteById(sc.nextInt());
               }
               case 6 ->{
                   return;
               }
           }
        }
    };
}

	public static void main(String[] args) {
		SpringApplication.run(LaptopApplication.class, args);
	}

}
