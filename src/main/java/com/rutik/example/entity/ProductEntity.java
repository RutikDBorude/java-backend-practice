package com.rutik.example.entity;

public class ProductEntity {
    private Long id;
    private String name;
    private double price;

    ProductEntity(Long id,String name,double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString(){
        return "product{"+
                "id="+id+
                ", name='" + name + '\''+
                ", price=" + price +
                '}';
    }
}
