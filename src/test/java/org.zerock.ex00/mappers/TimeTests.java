package org.zerock.ex00.mappers;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration("file:src/main/webapp/WEB-INF/spring/root-context.xml")
@Log4j2

public class TimeTests {
    @Autowired(required = false) // 현재 이타입의 빈이 없기 떄문에 실행했을 때 체크할 것 그래서 false(객체 존재여부 따지지마)로 지정해놓은것
    TimeMapper timeMapper;

    @Test
    public void test1() {

        log.info(timeMapper.getClass().getName()); // jdk.proxy3.$Proxy39 이렇게 자동으로 객체 생성됨.
        log.info("-----------------------");

        log.info(timeMapper.getTime());

        log.info("-----------------------");

        log.info("-----------------------");
    }

    @Test
    public void test2() {
        log.info(timeMapper.getTime2());
    }

}
