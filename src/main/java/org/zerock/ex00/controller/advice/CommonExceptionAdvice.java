package org.zerock.ex00.controller.advice;

import lombok.extern.log4j.Log4j2;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice // 이게 있어야 스프링 빈에 등록됨.
@Log4j2
public class CommonExceptionAdvice {

    @ExceptionHandler(NumberFormatException.class) // 이 예외 상황이 발생시 밑 처리를 해줘.
    public String exception(Exception e, Model model) {

        log.error("============");
        log.error(e.getMessage());

        model.addAttribute("msg", "Number Check");
        return "error-page"; // String은 경로를 지정할 떄 사용. => error-page로 이동해줘.
    }
}

//@ControllerAdvice 컨트롤러에 문제가 생겼을 때 대신 예외 처리를 할떄 사용한다.
//@ExceptionHandler(예외 클래스) 어떤 종류의 exception오류를 처리하는지 잡아냄
//@jsp에서는 model에 전달ㄹ한 객체 사용 가능. model에 전달?