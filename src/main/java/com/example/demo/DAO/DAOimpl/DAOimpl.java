package com.example.demo.DAO.DAOimpl;

import com.example.demo.DAO.laptopDAO;
import com.example.demo.entity.Laptop;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.transaction.SystemException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Scanner;

@Repository
public class DAOimpl  implements laptopDAO {

   private final EntityManager entityManager;

   @Autowired
   public DAOimpl(EntityManager entityManager){
       this.entityManager=entityManager;
   }

    @Override
    @Transactional
    public void save(Laptop laptop) {
       entityManager .persist(laptop);
    }

    @Override
    public Laptop findByID(int Id) {
         return entityManager.find(Laptop.class, Id);
    }

    @Override
    @Transactional
    public void update(int id) {
       Scanner sc=new Scanner(System.in);
        Laptop findlaptop=entityManager.find(Laptop.class, id);
        if(findlaptop!=null){
            for(;;){
                System.out.println(":1:update BrandName");
                System.out.println(":2:update  modal");
                System.out.println(":3:update processer");
                System.out.println(":4:update ram");
                System.out.println(":5:update price");
                System.out.println(":6:EXIT");
                switch (sc.nextInt()){
                    case 1->{
                        System.out.println("new BrandName");
                        findlaptop.setBrandName(sc.nextLine());
                    }
                    case 2->{
                        System.out.println(" new  modal");
                        findlaptop.setModel(sc.nextLine());
                    }
                    case 3->{
                        System.out.println("new processer");
                        findlaptop.setProcesser(sc.nextLine());
                    }
                    case 4->{
                        System.out.println("new ram");
                        findlaptop.setRam(sc.nextInt());
                    }
                     case 5->{
                        System.out.println("new price");
                        findlaptop.setPrice(sc.nextDouble());
                    }
                    case 6 ->{
                        return;
                    }
                }
            }
        }
    }

    @Override
    public List<Laptop> fetchAll() {
        Query quer=entityManager.createQuery("select e from Laptop e ");
        return quer.getResultList();
    }

    @Override
    @Transactional
    public void deleteById( int id) {
        Laptop findByid=entityManager.find(Laptop.class, id);
        if(findByid !=null) {
            entityManager.remove(findByid);
            System.out.println("Successfully Deleted");
        }
        else{
            System.out.println("entered id :"+id+" is invalid");
        }
    }
}
