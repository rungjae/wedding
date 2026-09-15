package com.example.wedding.controller;

import com.example.wedding.dto.GuestbookRequestDto;
import com.example.wedding.service.GuestbookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/guestbook") // 👈 여기서 주소를 딱 잡아줍니다.
public class GuestbookApiController {

    private final GuestbookService guestbookService;

    public GuestbookApiController(GuestbookService guestbookService) {
        this.guestbookService = guestbookService;
    }

    /**
     * 방명록 저장 API (JSON 수신)
     */
    @PostMapping
    public ResponseEntity<String> save(@Valid @RequestBody GuestbookRequestDto dto) {
        // 서비스 호출하여 DB 저장
        guestbookService.save(dto.getName(), dto.getContent());

        // 성공 시 응답 (단순 문자열이나 JSON)
        return ResponseEntity.ok("success");
    }
}