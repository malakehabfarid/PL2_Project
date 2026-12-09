package com.pharmacy.service;

import com.pharmacy.file.JsonFileManager;
import com.pharmacy.model.Supplier;
import java.util.List;

public class SupplierService {
    public List<Supplier> getAllSuppliers(){return JsonFileManager.readFromFile(DataPaths.SUPPLIERS,Supplier[].class);}
    public void saveAll(List<Supplier> list){JsonFileManager.writeToFile(DataPaths.SUPPLIERS,list);}
    public void addSupplier(Supplier s){
        List<Supplier> list=getAllSuppliers();
        if(s.getId()<=0)s.setId(list.stream().mapToInt(Supplier::getId).max().orElse(200)+1);
        list.add(s);saveAll(list);
    }
    public void updateSupplier(Supplier s){
        List<Supplier> list=getAllSuppliers();boolean found=false;
        for(int i=0;i<list.size();i++)if(list.get(i).getId()==s.getId()){list.set(i,s);found=true;break;}
        if(!found)throw new IllegalArgumentException("Supplier not found.");saveAll(list);
    }
    public void deleteSupplier(int id){
        List<Supplier> list=getAllSuppliers();
        if(list.removeIf(s->s.getId()==id))saveAll(list);else throw new IllegalArgumentException("Supplier not found.");
    }
}
