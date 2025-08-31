package org.zerock.ex00.domain;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class PageDTO {
    private int startPage; //시작 페이지
    private int endPage;// 마지막 페이지
    private boolean prev, next;

    private int total;
    private Criteria cri;
    //cri에 현재 페이지 데이터 있음. total카운트가 있어야 계산 가능.
    public PageDTO(Criteria cri, int total) {
        this.cri = cri;
        this.total = total;

        this.endPage = (int) (Math.ceil(cri.getPageNum() / 10.0)) * 10;
        // getpagenum이 3이면 ceil(0.3) =>  1* 10 = 10 // 페이지 수는 10개까지만 보여줘야하니.
        this.startPage = this.endPage - 9; // 그러면 1페이지가 나오겠죠?

        int realEnd = (int) (Math.ceil((total * 1.0) / cri.getAmount())); //ceil(12.3) => 13페이지 총
        //realEnd 진짜 데이터에서 만들어지는 페이지 수는 몇일까? total이 123개일 때 * getAmount는 기본값 10개 페이지에 들어갈 게시글 개수
        if (realEnd <= this.endPage) { // 만약 endPage가 realendpage 보다 크다면 진짜 마지막 페이지 13으로 치환.
            this.endPage = realEnd;
        }

        this.prev = this.startPage > 1;

        this.next = this.endPage < realEnd; //real 21, endpage 20일 때 다음으로 가기 페이지 활성화.

    }
}
