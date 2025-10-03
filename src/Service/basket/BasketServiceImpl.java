package Service.basket;

import model.BaseModel;
import model.Basket;

import java.util.Iterator;
import java.util.UUID;

import static Repostory.BasketRepository.basketList;

public class BasketServiceImpl implements BasketService{
    @Override
    public int add(BaseModel model) {
        UUID id=UUID.randomUUID();
        model.setId(id);
        basketList.add((Basket) model);
       return 1;
    }
    public void delete(UUID id) {
        System.out.println(id);
        basketList.removeIf(basket -> basket.getId().equals(id));
    }
}

