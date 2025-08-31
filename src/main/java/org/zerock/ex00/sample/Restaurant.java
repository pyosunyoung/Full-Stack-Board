package org.zerock.ex00.sample;

import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@ToString
@RequiredArgsConstructor // 오토와이어 의존 자동 주입
public class Restaurant {
    private final Chef chef; // chef가 의존으로 들어간 것이고 레스토랑이 있어야 셰프가 잇는 것이기 떄문
}
