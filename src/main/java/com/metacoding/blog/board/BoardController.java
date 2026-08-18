package com.metacoding.blog.board;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// @RestController가 아니라 @Controller — 반환한 문자열이 응답 본문이 아니라 화면(뷰) 이름이 된다
@Controller
public class BoardController {

    @GetMapping("/")
    public String index() {
        System.out.println("GET / 요청 → index 화면 반환");
        return "index";
    }

    @GetMapping("/boards/{id}")
    public String detail(@PathVariable("id") int id) {
        System.out.println("GET /boards/" + id + " 요청 → board/detail 화면 반환");
        return "board/detail";
    }

    @GetMapping("/boards/save-form")
    public String saveForm() {
        System.out.println("GET /boards/save-form 요청 → board/save-form 화면 반환");
        return "board/save-form";
    }

    @GetMapping("/boards/{id}/update-form")
    public String updateForm(@PathVariable("id") int id) {
        System.out.println("GET /boards/" + id + "/update-form 요청 → board/update-form 화면 반환");
        return "board/update-form";
    }
}
