package com.hotel.operations.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal;
@Entity @Table(name="room_types", uniqueConstraints=@UniqueConstraint(columnNames="typeName"))
public class RoomType {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long roomTypeId;
 @NotBlank @Size(max=80) private String typeName; @Size(max=500) private String description;
 @NotNull @DecimalMin("0.0") @Column(precision=12,scale=2) private BigDecimal baseRate;
 @NotNull @Min(1) private Integer maxOccupancy;
 public Long getRoomTypeId(){return roomTypeId;} public void setRoomTypeId(Long v){roomTypeId=v;} public String getTypeName(){return typeName;} public void setTypeName(String v){typeName=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public BigDecimal getBaseRate(){return baseRate;} public void setBaseRate(BigDecimal v){baseRate=v;} public Integer getMaxOccupancy(){return maxOccupancy;} public void setMaxOccupancy(Integer v){maxOccupancy=v;}
}
