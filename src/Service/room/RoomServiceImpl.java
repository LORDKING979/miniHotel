package Service.room;

import model.BaseModel;
import model.Rooms;

import java.util.UUID;

import static Repostory.RoomRepository.roomList;

public class RoomServiceImpl implements RoomService {
    protected int numberGenerator=1;
    @Override
    public int add(BaseModel model) {
        UUID randomId=UUID.randomUUID();
        Rooms room=(Rooms) model;
        room.setId(randomId);
        room.setNumber(numberGenerator++);
        roomList.add(room);
        return 1;
    }

    @Override
    public BaseModel getById(UUID id) {
        for (Rooms room:roomList) {
            if(room.getId().equals(id)){
                return room;
            }
        }
        return null;
    }



        public int editRoom(int number,Double price){
            for (Rooms rooms:roomList) {
                if(rooms.getNumber()==number){
                    rooms.setPrice(price);
                    return 1;
                }
            }
            return -1;
        }


    public int deleteByNumber(int number) {
        for (Rooms room:roomList) {
            if(room.getNumber()==number){
                roomList.remove(room);
                return 1;
            }
        }
        return -1;
    }
}
