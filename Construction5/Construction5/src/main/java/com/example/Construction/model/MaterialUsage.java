package com.example.Construction.model;

import jakarta.persistence.*;

@Entity
@Table(name = "material_usage")
public class MaterialUsage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Project project;
    @ManyToOne private Material material;
    private Integer usedQuantity;
    private String usedOnDate;

    public MaterialUsage(){}
    public MaterialUsage(Project project, Material material, Integer usedQuantity, String usedOnDate){
        this.project=project; this.material=material; this.usedQuantity=usedQuantity; this.usedOnDate=usedOnDate;
    }
    public Long getId(){return id;}
    public Project getProject(){return project;}
    public void setProject(Project p){this.project=p;}
    public Material getMaterial(){return material;}
    public void setMaterial(Material m){this.material=m;}
    public Integer getUsedQuantity(){return usedQuantity;}
    public void setUsedQuantity(Integer q){this.usedQuantity=q;}
    public String getUsedOnDate(){return usedOnDate;}
    public void setUsedOnDate(String d){this.usedOnDate=d;}
}
