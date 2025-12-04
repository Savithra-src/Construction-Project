package com.example.Construction.model;

import jakarta.persistence.*;

@Entity
@Table(name = "material_deliveries")
public class MaterialDelivery {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Material material;
    private Integer deliveredQuantity;
    private String supplierName;

    public MaterialDelivery(){}
    public MaterialDelivery(Material material, Integer deliveredQuantity, String supplierName){
        this.material=material; this.deliveredQuantity=deliveredQuantity; this.supplierName=supplierName;
    }
    public Long getId(){return id;}
    public Material getMaterial(){return material;}
    public void setMaterial(Material material){this.material=material;}
    public Integer getDeliveredQuantity(){return deliveredQuantity;}
    public void setDeliveredQuantity(Integer q){this.deliveredQuantity=q;}
    public String getSupplierName(){return supplierName;}
    public void setSupplierName(String s){this.supplierName=s;}
}
