package com.pharmacy.service;

import com.pharmacy.file.JsonFileManager;
import com.pharmacy.model.User;
import java.util.List;

public class UserService {
    public List<User> getAllUsers(){return JsonFileManager.readFromFile(DataPaths.USERS, User[].class);}
    public void saveAll(List<User> users){JsonFileManager.writeToFile(DataPaths.USERS, users);}
    public User findById(int id){return getAllUsers().stream().filter(u->u.getId()==id).findFirst().orElse(null);}
    public User findByUsername(String username){
        return getAllUsers().stream().filter(u->u.getUsername().equalsIgnoreCase(username)).findFirst().orElse(null);
    }
    public void addUser(User user){
        List<User> list=getAllUsers();
        if(findByUsername(user.getUsername())!=null) throw new IllegalArgumentException("Username already exists.");
        if(user.getId()<=0) user.setId(list.stream().mapToInt(User::getId).max().orElse(0)+1);
        list.add(user); saveAll(list);
    }
    public void updateUser(User updated){
        List<User> list=getAllUsers(); boolean found=false;
        for(int i=0;i<list.size();i++) if(list.get(i).getId()==updated.getId()){list.set(i,updated);found=true;break;}
        if(!found) throw new IllegalArgumentException("User not found.");
        saveAll(list);
    }
    public void deleteUser(int id){
        List<User> list=getAllUsers();
        if(list.removeIf(u->u.getId()==id)) saveAll(list);
        else throw new IllegalArgumentException("User not found.");
    }
}
