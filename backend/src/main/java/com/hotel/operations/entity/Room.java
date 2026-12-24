package com.hotel.operations.entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="rooms", uniqueConstraints=@UniqueConstraint(columnNames="roomNumber"))
public class Room {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long roomId; @NotBlank @Size(max=20) private String roomNumber; @NotNull @Min(0) private Integer floor;
 @ManyToOne(optional=false) @JoinColumn(name="room_type_id") @JsonIgnoreProperties({"hibernateLazyInitializer"}) private RoomType roomType;
 @NotNull @Enumerated(EnumType.STRING) private RoomStatus roomStatus=RoomStatus.READY; private boolean active=true;
 public Long getRoomId(){return roomId;} public void setRoomId(Long v){roomId=v;} public String getRoomNumber(){return roomNumber;} public void setRoomNumber(String v){roomNumber=v;} public Integer getFloor(){return floor;} public void setFloor(Integer v){floor=v;} public RoomType getRoomType(){return roomType;} public void setRoomType(RoomType v){roomType=v;} public RoomStatus getRoomStatus(){return roomStatus;} public void setRoomStatus(RoomStatus v){roomStatus=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
