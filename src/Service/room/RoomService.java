package Service.room;

import Service.BaseService;
import model.BaseModel;

import java.util.UUID;

public interface RoomService extends BaseService {
    BaseModel getById(UUID id);
}
