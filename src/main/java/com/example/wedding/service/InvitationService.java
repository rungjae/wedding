package com.example.wedding.service;

import com.example.wedding.dto.InvitationAdminDto;
import com.example.wedding.dto.InvitationViewDto;
import com.example.wedding.entity.Invitation;
import com.example.wedding.repository.InvitationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

/**
 * [청첩장 도메인 서비스]
 * <p>
 * - 청첩장 메인 화면용 데이터 조회
 * - 관리자 페이지용 데이터 조회
 * - 청첩장 생성 및 수정
 * <p>
 * "청첩장"이라는 단일 도메인의
 * 비즈니스 규칙을 담당
 */
@Service
public class InvitationService {

    private final InvitationRepository invitationRepository;

    public InvitationService(InvitationRepository invitationRepository) {
        this.invitationRepository = invitationRepository;
    }

    //초대장 메인 데이터 보여주기
    public InvitationViewDto getInvitation() {

        Invitation invitation = invitationRepository
                .findTopByOrderByCreatedAtDesc()
                .orElseThrow(() -> new IllegalStateException("청첩장이 없습니다"));

        return new InvitationViewDto(
                invitation.getGroomName(),
                invitation.getBrideName(),
                invitation.getGroomFatherName(),
                invitation.getGroomMotherName(),
                invitation.getBrideFatherName(),
                invitation.getBrideMotherName(),
                invitation.getWeddingDate(),
                invitation.getLocation(),
                invitation.getMessage()
        );
    }

    //관리자페이지용 데이터 조회
    public InvitationAdminDto getAdminInvitation() {

        return invitationRepository.findTopByOrderByCreatedAtDesc()
                .map(invitation -> {
                    InvitationAdminDto dto = new InvitationAdminDto();
                    dto.setId(invitation.getId());
                    dto.setGroomName(invitation.getGroomName());
                    dto.setBrideName(invitation.getBrideName());
                    dto.setWeddingDate(invitation.getWeddingDate().toLocalDate().toString());
                    dto.setLocation(invitation.getLocation());
                    return dto;
                })
                .orElse(new InvitationAdminDto()); // 없으면 빈 DTO
    }

    //청첩장 저장
    @Transactional
    public void saveOrUpdate(InvitationAdminDto dto) {

        if (dto.getId() == null) {
            // 최초 생성
            Invitation invitation = new Invitation(
                    dto.getGroomName(),
                    dto.getBrideName(),
                    dto.getGroomFatherName(),
                    dto.getGroomMotherName(),
                    dto.getBrideFatherName(),
                    dto.getBrideMotherName(),
                    LocalDate.parse(dto.getWeddingDate()).atStartOfDay(),
                    dto.getLocation(),
                    dto.getMessage()
            );
            invitationRepository.save(invitation);

        } else {
            // 수정
            Invitation invitation = invitationRepository.findById(dto.getId())
                    .orElseThrow();

            invitation.change(
                    dto.getGroomName(),
                    dto.getBrideName(),
                    LocalDate.parse(dto.getWeddingDate()).atStartOfDay(),
                    dto.getLocation(),
                    dto.getMessage()
            );
        }
    }


}
