package com.hotel.operations.repository; import com.hotel.operations.entity.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.time.LocalDate; import java.util.*;
public interface ReservationRepository extends JpaRepository<Reservation,Long>{
 @Query("select count(r)>0 from Reservation r where r.room.roomId=:roomId and r.bookingStatus in ('CONFIRMED','CHECKED_IN') and r.checkInDate < :to and r.checkOutDate > :from and (:excludeId is null or r.reservationId <> :excludeId)") boolean hasOverlap(@Param("roomId") Long roomId,@Param("from") LocalDate from,@Param("to") LocalDate to,@Param("excludeId") Long excludeId);
}
