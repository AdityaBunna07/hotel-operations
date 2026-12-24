package com.hotel.operations.entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDate;
@Entity @Table(name="housekeeping_tasks")
public class HousekeepingTask {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long taskId;
 @ManyToOne(optional=false) @JoinColumn(name="room_id") @JsonIgnoreProperties({"hibernateLazyInitializer","roomType"}) private Room room;
 @ManyToOne @JoinColumn(name="reservation_id") @JsonIgnoreProperties({"hibernateLazyInitializer","guest","room"}) private Reservation reservation;
 @NotNull private LocalDate taskDate; @NotBlank @Size(max=50) private String taskType; @Size(max=100) private String assignedTo; @NotNull @Enumerated(EnumType.STRING) private TaskStatus taskStatus=TaskStatus.PENDING; @Size(max=500) private String remarks;
 public Long getTaskId(){return taskId;} public Room getRoom(){return room;} public void setRoom(Room v){room=v;} public Reservation getReservation(){return reservation;} public void setReservation(Reservation v){reservation=v;} public LocalDate getTaskDate(){return taskDate;} public void setTaskDate(LocalDate v){taskDate=v;} public String getTaskType(){return taskType;} public void setTaskType(String v){taskType=v;} public String getAssignedTo(){return assignedTo;} public void setAssignedTo(String v){assignedTo=v;} public TaskStatus getTaskStatus(){return taskStatus;} public void setTaskStatus(TaskStatus v){taskStatus=v;} public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
}
