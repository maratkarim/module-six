package kz.bitlab.docker.controller;

import kz.bitlab.docker.repository.DockerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DockerController {

    @Autowired
    private DockerRepository dockerRepository;

    @GetMapping("/docker-controller")
    public String docker(Model model){
        model.addAttribute("dockers", dockerRepository.findAll());
        return "docker";
    }

}
