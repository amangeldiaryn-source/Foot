package com.example.controller;

import com.example.Gamer;
import com.example.service.GamerService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PlayerController {

    private final GamerService gamerService;

    public PlayerController(GamerService gamerService) {
        this.gamerService = gamerService;
    }

    // Главная страница
    @GetMapping("/player")
    public String getPlayerPage(Model model) {
        List<Gamer> gamers = gamerService.findAll();
        model.addAttribute("gamers", gamers);
        return "player";
    }

    // API: Получение одного игрока по ID
    @GetMapping("/api/gamers/{id}")
    @ResponseBody
    public ResponseEntity<Gamer> getGamer(@PathVariable Long id) {
        Gamer gamer = gamerService.findById(id);
        return gamer != null ? ResponseEntity.ok(gamer) : ResponseEntity.notFound().build();
    }

    // API: Сохранение / обновление игрока
    @PostMapping("/api/gamers/save")
    @ResponseBody
    public ResponseEntity<String> saveGamer(@RequestBody Gamer gamer) {
        gamerService.save(gamer);
        return ResponseEntity.ok("Saved");
    }

    // API: Удаление игрока
    @DeleteMapping("/api/gamers/{id}")
    @ResponseBody
    public ResponseEntity<String> deleteGamer(@PathVariable Long id) {
        gamerService.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }


    @GetMapping("/compare")
    public String getComparePage(Model model) {
        List<Gamer> gamers = gamerService.findAll();
        model.addAttribute("gamers", gamers);
        return "compare";
    }
}