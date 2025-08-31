package org.zerock.ex00.mappers;

import org.apache.ibatis.annotations.Select;

public interface TimeMapper {

    @Select("select now()") // 마리아디비에서 현재시간 가져오는 디비
    String getTime();
    //이 실체는 인터페이스를 생성시켜놓으면 스프링이 객체를 직접 만들어줌 라이브러리를 통해서
    //

    String getTime2();
}
