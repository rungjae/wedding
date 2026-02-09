package com.example.wedding.repository;

import com.example.wedding.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    //관리자 페이지 목록용
    List<Attendance> findAllByOrderByCreatedAtDesc();


    /**
     * 이름 + 참석 여부 + 동반 인원 조건으로 검색
     * - 파라미터가 null이면 해당 조건은 무시됨
     * 관리자 페이지에서 사용하는 검색 쿼리
     *
     * - name     : 부분 일치 검색
     * - attending   : 참석 / 불참 필터
     * - companion: 최소 동반 인원 기준
     *
     * null 값이 전달되면 해당 조건은 무시된다
     * (동적 검색을 JPQL로 구현한 형태)
     */
    @Query("""
        SELECT a FROM Attendance a
        WHERE (:name IS NULL OR a.name LIKE %:name%)
          AND (:attending IS NULL OR a.attending = :attending)
          AND (:companion IS NULL OR a.companionCount >= :companion)
        ORDER BY a.createdAt DESC
    """)
    List<Attendance> search(
            @Param("name") String name,
            @Param("attending") Boolean attending,
            @Param("companion") Integer companion
    );

    //참석자 총 합을 구하는 쿼리
    @Query("""
    SELECT SUM(a.companionCount)
    FROM Attendance a
    WHERE a.attending = true
    """)
    Integer sumTotalAttendees();

    //불참석자 총 합을 구하는 쿼리
    @Query("""
    SELECT SUM(a.companionCount)
    FROM Attendance a
    WHERE a.attending = false
    """)
    Integer sumTotalNotAttendees();
}