package com.example.wedding.service;

import com.example.wedding.dto.GuestbookResponseDto;
import com.example.wedding.entity.Guestbook;
import com.example.wedding.repository.GuestbookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuestbookService {
    private final GuestbookRepository guestbookRepository;


    public GuestbookService(GuestbookRepository guestbookRepository) {
        this.guestbookRepository = guestbookRepository;
    }


    /**
     * 모든 방명록을 최신순으로 조회하여 DTO 리스트로 변환
     */
    public List<GuestbookResponseDto> findAllGuestbooks() {
        return guestbookRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(gb -> new GuestbookResponseDto(
                        gb.getName(),
                        gb.getContent(),
                        gb.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

    /**
     * 방명록 저장 (API 전용)
     */
    @Transactional
    public void save(String name, String content) {
        Guestbook guestbook = new Guestbook(name, content);
        guestbookRepository.save(guestbook);
    }
}
