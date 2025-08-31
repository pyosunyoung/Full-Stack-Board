package org.zerock.ex00.domain;

import lombok.Data;

@Data
public class Criteria {
    private int pageNum = 1;
    private int amount = 10; // 데이터 양

    public int getPageNum() {
        return pageNum;
    }

    public void setPageNum(int pageNum) {
        if(pageNum <= 0){
            this.pageNum = 1;
            return;
        }

        this.pageNum = pageNum;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {

        if(amount <= 10 || amount > 100){
            this.amount = 10; // 100개까지만 페이지 보여주려고 그러는듯? 이 사이는 개수는 10개만 들어가야하니
            return;
        }

        this.amount = amount;
    }

    public int getSkip(){
        return (this.pageNum - 1) * this.amount;
    }

//    (this.pageNum - 1) * this.amount → DB 쿼리에서 OFFSET 값이 됩니다.
//
//            예시
//
//            pageNum = 1, amount = 10
//      → (1 - 1) * 10 = 0 → 처음부터 가져옴 (OFFSET 0)
//
//    pageNum = 2, amount = 10
//            → (2 - 1) * 10 = 10 → 10개 건너뛰고 11번째부터 가져옴
//
//    pageNum = 3, amount = 10
//            → (3 - 1) * 10 = 20 → 20개 건너뛰고 21번째부터 가져옴


}

//Criteria 분류? 종류?
//계산된 skipdm은 게터 세터로 ㄱ ㄱ
