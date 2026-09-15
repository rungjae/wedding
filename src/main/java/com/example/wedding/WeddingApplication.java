package com.example.wedding;

import com.example.wedding.entity.Invitation;
import com.example.wedding.repository.InvitationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.time.LocalDateTime;

@SpringBootApplication
public class WeddingApplication {

	private static final Logger log = LoggerFactory.getLogger(WeddingApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(WeddingApplication.class, args);
	}

	/**
	 * 로컬 개발 편의용 샘플 청첩장 데이터 생성
	 *
	 * - spring.profiles.active=local 일 때만 동작 (운영 환경에서는 절대 실행되지 않음)
	 * - 이미 저장된 청첩장이 하나라도 있으면 건너뜀 (재기동해도 중복 insert 안 됨)
	 */
	@Bean
	@Profile("local")
	public CommandLineRunner testData(InvitationRepository repository) {
		return args -> {
			if (repository.count() > 0) {
				log.info("[local] 이미 청첩장 데이터가 존재하여 샘플 데이터 생성을 건너뜁니다.");
				return;
			}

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
