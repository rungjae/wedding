package com.example.wedding.service;

import com.example.wedding.entity.Attendance;
import com.example.wedding.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * [참석자 도메인 서비스]
 *
 * - 참석 여부 저장
 * - 참석자 조회
 * - 참석 인원 통계 계산
 *
 * Controller와 Repository 사이의
 * 비즈니스 로직을 담당
 */
@Transactional // @Transactional 은 데이터베이스 작업의 안정성과 일관성을 보장하기 위해 서비스 계층에서 주로 사용하는 어노테이션-> 성공시 commit 실패시 rollback 작업을 하도록 보장
@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    /**
     * 성함, 참석여부, 참석 인원(본인 포함) 저장
     * RSVP 요청 1건을 저장한다
     *
     * - 이름은 필수
     * - 참석하는 경우 인원은 본인 포함 1명 이상이어야 함
     * - 불참하는 경우 인원은 0명이어야 함 (Controller에서 강제로 0 처리해 전달)
     * - 모든 검증을 통과한 경우에만 DB에 저장된다
     *
     * Controller는 요청 전달만 담당하고,
     * 저장 규칙은 Service가 책임진다
     * @param name
     * @param attending
     * @param guestCount 본인 포함 총 참석 인원 (불참 시 0)
     */
    public void save(String name, boolean attending, int guestCount) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("이름은 필수입니다.");
        }

        if (attending && guestCount < 1) {
            throw new IllegalArgumentException("참석 인원은 본인 포함 1명 이상이어야 합니다.");
        }

        if (!attending && guestCount != 0) {
            throw new IllegalArgumentException("불참하는 경우 인원은 0명이어야 합니다.");
        }

        Attendance attendance = Attendance.create(
                name,
                attending,
                guestCount
        );
        //JpaRepository가 제공하는 기본메서드(save)
        attendanceRepository.save(attendance);
    }

    // 관리자 목록
    public List<Attendance> getAllAttendances() {
        return attendanceRepository.findAllByOrderByCreatedAtDesc();
    }

    /**
     * 참석자 검색 및 필터링
     */
    public List<Attendance> search(String name, Boolean attending, Integer companion) {
        return attendanceRepository.search(name, attending, companion);
    }

    /**
     * 총 참석 인원 계산
     * - 참석(true)인 사람들의 guestCount(본인 포함) 합계
     */
    public int getTotalAttendeeCount() {
        return Optional.ofNullable(attendanceRepository.sumTotalAttendees()).orElse(0);

    }

    /**
     * 불 참석 인원 계산
     *
     */
    public int getTotalNotAttendeeCount(){
        return Optional.ofNullable(attendanceRepository.sumTotalNotAttendees()).orElse(0);

    }
}
