package com.in28minutes.rest.webservices.restfulwebservices;


import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorldController {

    private final MessageSource messageSource;

    public HelloWorldController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @RequestMapping(method = RequestMethod.GET , path="/hello-world")
    public String helloWorld(){
        return "Hello World!";
    }

    @GetMapping(path="/hello-world2")
    public String helloWorld2(){
        return "Hello World 2!";
    }
 
    @GetMapping(path="/hello-world-bean/path-variable/{name}")
    public HelloWorldBean helloWorldBean(@PathVariable String name){
        return
                new HelloWorldBean(String.format("Hello5 %s", name));
    }




    @GetMapping("/hello-world-internationalized")
    public String getMethodName() {
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("good.morning.message",null,"Default Message",locale);

    }
 


}
