package Service.user;

import model.BaseModel;
import model.User;

import java.util.UUID;

import static Repostory.CallsToAdmin.callsToAdmin;
import static Repostory.UserRepository.userList;

public class UserServiceImpl implements UserService{
    @Override
    public int add(BaseModel model) {
        UUID randomId= UUID.randomUUID();
        User user= (User) model;
        if(checkNumber(user.getPhoneNumber())){
            user.setId(randomId);
            userList.add(user);
            return 1;
        }
        return -1;
    }


   public boolean editAll(String name,
                          String newName,String newPassword,
                          String newEmail,String newPhone){
       for (User user:userList) {
           if(user.getName().equals(name)){
               user.setName(newName);
               user.setPassword(newPassword);
               user.setEmail(newEmail);
               user.setPhoneNumber(newPhone);
               return true;
           }
       }
        return false;
   }
public boolean editName(String oldName,String newName){
    for (User user:userList) {
        if(user.getName().equals(oldName)){
            user.setName(newName);
            return true;
        }
    }
    return false;
}
public boolean editPassword(String oldName,String newPassword){
    for (User user:userList) {
        if(user.getName().equals(oldName)){
            user.setPassword(newPassword);
            return true;
        }
    }
    return false;
}public boolean editEmail(String oldName,String newEmail){
    for (User user:userList) {
        if(user.getName().equals(oldName)){
            user.setEmail(newEmail);
            return true;
        }
    }
    return false;
}public boolean editPhone(String oldName,String newPhone){
    for (User user:userList) {
        if(user.getName().equals(oldName)){
            user.setPhoneNumber(newPhone);
            return true;
        }
    }
    return false;
}   public int deleteByName(String name) {
        for (User user:userList) {
            if(user.getName().equals(name)){
                userList.remove(user);
                return 1;
            }
        }
        return -1;
    }

    @Override
    public boolean checkNumber(String number) {
        for (User user:userList) {
            if(user.getPhoneNumber().equals(number)){
                return false;
            }
        }
        return true;
    }

    @Override
    public User signIn(String name, String password) {
        for (User user:userList) {
            if(user.getName().equals(name)
                    &&user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }
    public void call(String name,String message){
        callsToAdmin.put(name,message);
    }
}
