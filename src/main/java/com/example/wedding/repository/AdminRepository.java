package com.example.wedding.repository;

import com.example.wedding.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * [관리자 Repository]
 *
 * - 관리자 계정 DB 조회 담당
 */
public interface AdminRepository extends JpaRepository<Admin, Long> {

    /**
     * 관리자 아이디로 조회
     */
    Optional<Admin> findByAdminId(String adminId);
}
