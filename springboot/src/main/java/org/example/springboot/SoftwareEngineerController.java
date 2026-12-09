package org.example.springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineer")

public class SoftwareEngineerController {

    @GetMapping
    public List<SoftwareEngineer> getEngineers(){

        return  List.of(
        new SoftwareEngineer(
                1,
                "abhi",
                "kcabhi112@gamil.com"
        ),
        new SoftwareEngineer(
                2,
                "ram",
                "ram@gmail.com"
        )

        );
    }

}
