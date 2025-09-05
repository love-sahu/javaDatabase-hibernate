package com.example.demo.DAO;

import com.example.demo.entity.Laptop;

import java.util.*;
public interface laptopDAO {
    public void save(Laptop laptop );

    public Laptop  findByID( int Id);

    public void update(int id);

    public List<Laptop> fetchAll();
    public void deleteById( int id);
}
