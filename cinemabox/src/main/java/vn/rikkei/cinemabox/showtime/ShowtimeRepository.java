package vn.rikkei.cinemabox.showtime;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {

    /** Lấy suất chiếu kèm phim và phòng trong một câu truy vấn (tránh truy vấn lẻ cho từng quan hệ LAZY). */
    @Query("select s from Showtime s join fetch s.movie join fetch s.room where s.id = :id")
    Optional<Showtime> findDetailById(@Param("id") Long id);
}
