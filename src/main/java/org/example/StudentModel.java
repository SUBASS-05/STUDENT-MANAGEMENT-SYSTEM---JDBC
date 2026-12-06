package org.example;

public class StudentModel {
    private int id;
    private String name;
    private String dep;

    public StudentModel(int id,String name,String dep){
        this.id = id;
        this.name = name;
        this.dep = dep;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getDep(){
        return dep;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDep(String dep){
        this.dep = dep;
    }
}
