package model;

import java.util.UUID;

public class Rooms extends BaseModel{
    Long size;
    Double price;
    int number;
    Boolean comfort;
    Boolean Bron;

    public Rooms() {
    }

    public Rooms(Long size, Double price, Boolean comfort, Boolean bron) {
        this.size = size;
        this.price = price;
        this.comfort = comfort;
        this.Bron = bron;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean getComfort() {
        return comfort;
    }

    public void setComfort(Boolean comfort) {
        this.comfort = comfort;
    }

    public Boolean getBron() {
        return Bron;
    }

    public void setBron(Boolean bron) {
        Bron = bron;
    }

    @Override
    public String toString() {
        return "Rooms{" +
                "Id=" + Id +
                ", number=" + number +
                ", size=" + size +
                ", prize=" + price +
                ", comfort=" + comfort +
                ", Bron=" + Bron +
                '}';
    }
}
