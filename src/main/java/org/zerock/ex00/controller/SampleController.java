package org.zerock.ex00.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.ex00.domain.SampleDTO;
import org.zerock.ex00.domain.SampleDTOList;
import org.zerock.ex00.domain.TodoDTO;

import java.util.Arrays;

@Controller
@Log4j2
@RequestMapping("/sample") // 경로를 설정해줄 때 사용하는 것.(get, post등 다 가능)
public class SampleController {


    @GetMapping("/basic") // sample로 들어갔을 떄 이게 나온다.
    public void basic(){
        log.info("basic----------");
    }

    @GetMapping("/ex1")
    public void ex1(
            @RequestParam("name") String name,

            @RequestParam(value = "age",
                    required = false,
                    defaultValue = "10") int age){
        log.info("ex1----------");
        log.info(name);
        log.info(age);
        //?name=AAAA&age=10
    }
//    @GetMapping("/ex1")
//    public void ex1(SampleDTO sampleDTO){
//        log.info("ex1----------");
//        log.info(sampleDTO);
//    }

    @GetMapping("/ex02Array")
    public String ex02Array(String[] ids){
        log.info("ex02Array----------");
        log.info(Arrays.toString(ids));
        return "/sample/ex2";
    }
    @GetMapping("/ex02Bean")
    public void ex02Bean(SampleDTOList sampleDTOList){
        log.info("ex02Bean----------");
        log.info(sampleDTOList);

    }

    @GetMapping("/ex03")
    public void ex03(TodoDTO todoDTO){
        log.info("ex03----------");
        log.info(todoDTO);

    }

    @GetMapping("/ex04")
    public void ex04(
            //http://localhost:8080/sample/ex04?page=4&name=A&age=25
            @ModelAttribute("dto") SampleDTO dto,
            @ModelAttribute("page") int page, Model model){ //데이터를 전달하고 싶으면 그냥 model이라고 붙이면 됨.
            //저기는 int라는 파라미터 값을 page라는 이름으로 쓸 거라는 뜻
        //위는 컨트롤러한테는 파라미터로 들어왔지만 나는 이것을 정식 데이터로 만들어줄게 그게 modelAttrivbute 아래 처럼 직접 데이터를 만들어준 것은 아님.
        model.addAttribute("list", new String[]{"AAA","BBB","CCC"});
    } // 이정도 개념만 알고 있어도 됨.

    @GetMapping("/ex05")
    public String ex05(RedirectAttributes rttr){
        // 이 Redirect는 어 이거 경로 잘못 왔는데 다른 곳으로 방향을 안내해주는 것이 리다이랙트임. http 1번 사이클
        // http한 사이클이 끝남. 이제 다시 안내 받은 경로로 이동 http 2번 사이클
        rttr.addAttribute("v1", "ABC"); // 리다이랙트 되었을 떄 파라미터를 넘겨주는 것.
        rttr.addAttribute("v2", "XYZ");

        rttr.addFlashAttribute("core", "ABCDE");
        // addFlashAttribute 얘가 리다이랙트로 보내줄 때 그때 한번만 쓰고 버리는 데이터 flash=반짝
        // 우리가 데이터 성공하고 나서 성공 실패 데이터로 ㄱㄱ
        return "redirect:/sample/basic";
    }
}
