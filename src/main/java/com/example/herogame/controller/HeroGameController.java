package com.example.herogame.controller;

import com.example.herogame.entity.Player;
import com.example.herogame.service.HeroGameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/hero_game")
public class HeroGameController {

    @Autowired
    private HeroGameService service;

    @GetMapping("/players")
    public List<Player> showAll() {
        return service.displayAll();
    }

    @PostMapping("/add-player")
    public String addPlayer(@RequestBody Player p) {
        service.insertPlayer(p);
        return "Success";
    }

    @GetMapping("/search")
    public List<Player> search(@RequestParam String name) {
        return service.displayAllByPlayerName(name);
    }

    @GetMapping("/top10")
    public List<Player> getTop10() {
        return service.displayTop10();
    }
}