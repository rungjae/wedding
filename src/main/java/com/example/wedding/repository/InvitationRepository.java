package com.example.wedding.repository;

import com.example.wedding.entity.Invitation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InvitationRepository extends JpaRepository<Invitation, Long> {

    Optional<Invitation> findTopByOrderByCreatedAtDesc(); //가장 최근에 생성된 청첩장을 가져옴

}
