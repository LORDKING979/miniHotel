package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Basket extends BaseModel{
   UUID userid;
   UUID roomsid;
  LocalDateTime  createBronTime;
  LocalDateTime endBronTime;

    public Basket() {
    }

    public Basket(UUID userid, UUID roomsid, LocalDateTime createBronTime, LocalDateTime endBronTime) {
        this.userid = userid;
        this.roomsid = roomsid;
        this.createBronTime = createBronTime;
        this.endBronTime = endBronTime;
    }

    public UUID getUserid() {
        return userid;
    }

    public void setUserid(UUID userid) {
        this.userid = userid;
    }

    public UUID getRoomsid() {
        return roomsid;
    }

    public void setRoomsid(UUID roomsid) {
        this.roomsid = roomsid;
    }

    public LocalDateTime getCreateBronTime() {
        return createBronTime;
    }

    public void setCreateBronTime(LocalDateTime createBronTime) {
        this.createBronTime = createBronTime;
    }

    public LocalDateTime getEndBronTime() {
        return endBronTime;
    }

    public void setEndBronTime(LocalDateTime endBronTime) {
        this.endBronTime = endBronTime;
    }

    @Override
    public String toString() {
        return "Basket{" +
                "Id=" + Id +
                ", userid=" + userid +
                ", roomsid=" + roomsid +
                ", createBronTime=" + createBronTime +
                ", endBronTime=" + endBronTime +
                '}';
    }
}
