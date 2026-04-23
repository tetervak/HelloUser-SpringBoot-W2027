package ca.tetervak.hellouser.controller;

import ca.tetervak.hellouser.model.AppUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@Slf4j
public class HelloUserController {

    @GetMapping("/")
    public String input(){
        log.trace("called input()");
        return "input";
    }


    @GetMapping("/output")
    public String output(
            @RequestParam String userFirstName,
            @RequestParam String userLastName,
            Model model
    ){

        log.trace("called output()");
        log.debug("Received data: userFirstName = {}, userLastName= {}", userFirstName, userLastName);

        AppUser appUser = new AppUser(userFirstName, userLastName);
        model.addAttribute("appUser", appUser);

        return "output";
    }

}
