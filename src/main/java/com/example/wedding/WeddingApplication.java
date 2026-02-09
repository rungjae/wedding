package com.example.wedding;

import com.example.wedding.entity.Invitation;
import com.example.wedding.repository.InvitationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class WeddingApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeddingApplication.class, args);
	}

	@Bean
	public CommandLineRunner testData(InvitationRepository repository) {
		return args -> {
			Invitation invitation = new Invitation(
					"민준",
					"세연",
					"김철수",
					"이영희",
					"박준호",
					"최미경",
					LocalDateTime.of(2026, 01, 14, 15, 0),
					"서울특별시 용산구 소월로 322 그랜드 햐얏트 서울, 그랜드 블룸 ",
					"서로가 마주보며 다져온 사랑을\n" +
							"이제는 한 곳을 바라보며 걸어가려 합니다.\n" +
							"\n" +
							"저희의 새로운 출발을 축복해 주시는\n" +
							"그 따뜻한 마음 잊지 않고\n" +
							"행복하게 잘 살겠습니다."
			);

			repository.save(invitation); // invitation 테이블에 INSERT
		};
	}
}
