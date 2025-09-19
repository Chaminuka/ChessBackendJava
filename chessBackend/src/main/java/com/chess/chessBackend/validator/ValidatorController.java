package com.chess.chessBackend.validator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/validator")
public class ValidatorController {


    private final ValidatorService validatorService;

    public ValidatorController(ValidatorService validatorService) {
        this.validatorService = validatorService;
    }

    @GetMapping("/{move} {id}")
    boolean isValidMove(@PathVariable String move, @PathVariable int id){
        return validatorService.valid(move, id);
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> startGame(@PathVariable int id) {
        validatorService.startGame(id);
        return ResponseEntity.ok().build();
    }


}
