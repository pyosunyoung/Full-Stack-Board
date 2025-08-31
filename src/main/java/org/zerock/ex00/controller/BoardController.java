package org.zerock.ex00.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.ex00.domain.BoardVO;
import org.zerock.ex00.domain.Criteria;
import org.zerock.ex00.domain.PageDTO;
import org.zerock.ex00.service.BoardService;

import java.util.List;

@Controller
@Log4j2
@RequiredArgsConstructor
@RequestMapping("/board") // 경로 설정.
public class BoardController {

    private final BoardService boardService;

    //list 게시판 목록 조회
//    @GetMapping("/list")
//    public void list(Model model) { // Modle로 jsp에 보내줘야함
//        log.info("list.......");
//        List<BoardVO> list = boardService.list();
//
//        log.info(list);
//
//        model.addAttribute("list", list);
//
//
//    }
    @GetMapping("/list") // cri라는 이름으로 변형시켜서 데이터를 보낸것.그게 @모델 어트리뷰트인듯
    public void list(@ModelAttribute("cri")Criteria criteria, Model model) { // Modle로 jsp에 보내줘야함
        log.info("list......."); // 파라미터로 해당 page, amount를 Criteria를 넣었을 떄
        List<BoardVO> list = boardService.getList(criteria);

        log.info(list);


        model.addAttribute("list", list);

        PageDTO pageDTO = new PageDTO(criteria, boardService.getTotal(criteria));
        model.addAttribute("pageMaker", pageDTO);


    }

    @GetMapping({"/{job}/{bno}"}) //{bno}는 @PathVariable 이름을 속성값(bno)으로 지정
    public String read(
            @PathVariable(name = "job") String job,
            @PathVariable(name = "bno") Long bno, Model model) { // @PathVariable 값이 계속 바뀌고 그것에 해당하는 jsp파일을 만들면 상당히 복잡하기 떄문에 void가 아닌 string을 사용.

        log.info("job" + job);
        log.info("bno:" + bno);

        if(!(job.equals("read") || job.equals("modify"))){
            throw new RuntimeException("Bad Request job");
        }

        BoardVO boardVO = boardService.get(bno);

        log.info("boardVo" + boardVO);

        model.addAttribute("vo", boardVO);

        return "/board/" + job;
    }

//    @GetMapping("/modify/{bno}") //{bno}는 @PathVariable 이름을 속성값(bno)으로 지정
//    public String modify(@PathVariable(name = "bno") Long bno, Model model) { // @PathVariable 값이 계속 바뀌고 그것에 해당하는 jsp파일을 만들면 상당히 복잡하기 떄문에 void가 아닌 string을 사용.
//        log.info("bno:" + bno);
//
//        BoardVO boardVO = boardService.get(bno);
//
//        log.info("boardVo" + boardVO);
//
//        model.addAttribute("vo", boardVO);
//
//        return "/board/modify";
//    } // 지금 위에 read와 코드가 아예 동일 공통 처리를 가능하지 않을까? @PathVariable => 2개 사용하면 됨.

    // @GetMapping({"/read/{bno}", "/modify/{bno}"}) 요렇게 해주면 됨. 배열{}로 묶어서

    // 한 메소드에서 여러개의 url로 이동하는 방식 구현 가능.

//   최종. @GetMapping({"/{job}/{bno}", "/{job}/{bno}"}) //{bno}는 @PathVariable 이름을 속성값(bno)으로 지정

//    @PathVariable(name = "bno") String job, @PathVariable(name = "bno") Long bno, Model model)

//    "/board/read"; => return "/board" + job;  이렇게 변경해서 코드를 줄임.



    @GetMapping("/register")
    public void register() { // post페이지로 화면 이동만 하면 됨 void ㄱㄱ

    }

    @PostMapping("/register")
    public String registerPost(BoardVO boardVO, RedirectAttributes rttr) { // 리다이랙션 하기 위해 String 지정 값 삽입위해 BoardVO 객체 사용
        log.info("boardVO" + boardVO);

        Long bno = boardService.register(boardVO);

        rttr.addFlashAttribute("result", bno); //123번으로 등록되었다. 잠깐 보여지는거임

        return "redirect:/board/list"; // 포스트맨 찍어보면 post, 그리고 boardlist get한 것도 로그에 찍힘 정상.
    }

    @PostMapping("/remove/{bno}")
    public String remove(@PathVariable(name="bno") Long bno, RedirectAttributes rttr) {
        BoardVO boardVO = new BoardVO();
        boardVO.setBno(bno);
        boardVO.setTitle("해당 글은 삭제되었습니다.");
        boardVO.setContent("해당 글은 삭제되었습니다.");


        boardService.modify(boardVO); // 그냥 수정되게 설정? 삭제가 아닌?

        rttr.addFlashAttribute("result", boardVO.getBno()); // 모달창에 몇번 게시물이 삭제되었습니다 넣으려고

        return "redirect:/board/list";
    }

    @PostMapping("/modify/{bno}")
    public String modify(@PathVariable(name="bno") Long bno,
                         BoardVO boardVO) { // boardVO 파라미터가 들어옴.


        boardVO.setBno(bno);

        log.info("boardVO" + boardVO);

        boardService.modify(boardVO); // 그냥 수정되게 설정? 삭제가 아닌?

        return "redirect:/board/read/" + bno; // 이 번호로 이동
    }


}
