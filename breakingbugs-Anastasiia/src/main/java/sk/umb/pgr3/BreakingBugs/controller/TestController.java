package sk.umb.pgr3.BreakingBugs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.umb.pgr3.BreakingBugs.dto.TestDto;
import sk.umb.pgr3.BreakingBugs.service.TestService;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TestController {
    //DEPENDENCI
    @Autowired
    private TestService service;

//    public TestController(TestService service){
//        this.service = service;
//    }
    // /test?nazov=aaa
    @GetMapping("/test/{id}")
    public TestDto pokus2(@PathVariable Long id){
        return service.citajTest(id);
    }
    @GetMapping("/test2")
    public List<TestDto> pokus3(@RequestParam (required = false) String nazov){
        return service.hladajTest(nazov);
    }
    @PostMapping("/test4")
    public Long vytvorTest(@RequestBody TestDto test){
        return service.vytvorTest(test);
    }
}
