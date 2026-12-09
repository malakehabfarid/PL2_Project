package com.pharmacy.model;

import java.util.ArrayList;
import java.util.List;

public class Supplier {
    private int id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private List<Integer> medicineIds = new ArrayList<>();

    public Supplier() {}
    public Supplier(int id,String name,String phone,String email,String address,List<Integer> medicineIds){
        this.id=id; this.name=name; this.phone=phone; this.email=email; this.address=address;
        this.medicineIds=medicineIds==null?new ArrayList<>():medicineIds;
    }
    public int getId(){return id;} public void setId(int v){id=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public List<Integer> getMedicineIds(){return medicineIds;}
    public void setMedicineIds(List<Integer> v){medicineIds=v==null?new ArrayList<>():v;}
    @Override public String toString(){return name;}
}
