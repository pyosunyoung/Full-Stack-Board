package org.zerock.ex00.mappers;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.zerock.ex00.domain.BoardVO;
import org.zerock.ex00.domain.Criteria;

import java.util.List;

@ExtendWith(SpringExtension.class)
@ContextConfiguration("file:src/main/webapp/WEB-INF/spring/root-context.xml")
@Log4j2

public class BoardMapperTests {

    @Autowired(required = false) // 아직 존재하지 않으니 false로 ㄱㄱ
    BoardMapper boardMapper;

    @Test
    public void test() {
        log.info(boardMapper);
    }

    @Test
    public void testList() {
        boardMapper.getList().forEach(boardVO -> log.info(boardVO));
    }

    @Test //insert post
    public void testInsert() {
        BoardVO boardVO = new BoardVO();
        boardVO.setTitle("NEWTitle");
        boardVO.setContent("NEW Content...");
        boardVO.setWriter("NEWWriter");

        log.info("COUNT = " + boardMapper.insert(boardVO)); // 해당 값을 insert에 넘겨줌
        //BoardVo를 생성하고 안에 값들을 넣어서(setter) insert하는 문구

        log.info("BNO = " + boardVO.getBno()); // 최신 들어간 게시글의 번호를 가져와라
        //<==    Updates: 1
    }

    @Test // get
    public void testSelect() {
        Long bno = 9L;
        log.info(boardMapper.select(bno));
    }

    @Test
    public void testUpdate() {
        BoardVO boardVO = new BoardVO();
        boardVO.setTitle("Updated Title");
        boardVO.setContent("Updated Content...");
        boardVO.setBno(9L);

        int updateCount = boardMapper.update(boardVO);
        log.info("update" + updateCount);

    }

    @Test
    public void testPage() {
        Criteria criteria = new Criteria(); // 기본 값이 page1, amount 10
        criteria.setPageNum(2);
        List<BoardVO> list = boardMapper.getPage(criteria);

        list.forEach(boardVO -> log.info(boardVO));



    }

}
