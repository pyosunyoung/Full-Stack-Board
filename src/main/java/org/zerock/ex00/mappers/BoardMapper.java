package org.zerock.ex00.mappers;

import org.zerock.ex00.domain.BoardVO;
import org.zerock.ex00.domain.Criteria;

import java.util.List;

public interface BoardMapper {

    List<BoardVO> getList();

    List<BoardVO> getPage(Criteria criteria); // 페이징 처리한 getList

    int getTotal(Criteria criteria);

    int insert(BoardVO boardVO); // int인건 몇행인지? 알기위함

    BoardVO select(Long bno);

    int update(BoardVO boardVO); // 데이터 여러갠 무조건 vo타입
}
