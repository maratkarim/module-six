package kz.bitlab.docker.api;

import kz.bitlab.docker.repository.DockerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerApi {

    @Autowired
    private DockerRepository dockerRepository;

    @GetMapping("/docker-rest")
    public ResponseEntity<?> docker(){
        return new ResponseEntity<>(dockerRepository.findAll(), HttpStatus.OK);
    }

}
