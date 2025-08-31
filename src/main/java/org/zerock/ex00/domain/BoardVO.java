package org.zerock.ex00.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data // 게터 세터 위함
public class BoardVO {

    private Long bno;
    private String title;
    private String content;
    private String writer;

    private LocalDateTime regDate;

    private LocalDateTime updateDate;
}

//데이터 처리 로직
