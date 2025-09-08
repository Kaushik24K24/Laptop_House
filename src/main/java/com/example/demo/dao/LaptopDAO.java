package com.example.demo.dao;

import com.example.demo.entity.Laptop;

import java.util.List;

public interface LaptopDAO {
public void add(Laptop laptop);
public Laptop findById(int id);
public Laptop findByIEMI(long iemi);
public void update(int id);
public void remove(int id);
public List<Laptop> fetchAll();
}
