package model;

import java.util.UUID;

public abstract class BaseModel {
    protected UUID Id;

  public BaseModel() {
  }

  public BaseModel(UUID id) {
    Id = id;
  }

  public UUID getId() {
    return Id;
  }

  public void setId(UUID id) {
    Id = id;
  }
}
