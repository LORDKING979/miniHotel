package Service.user;

import Service.BaseService;
import model.BaseModel;
import model.User;

public interface UserService extends BaseService {

    int add(BaseModel model);

    boolean checkNumber(String number);

    User signIn(String name, String password);
}
