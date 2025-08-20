package org.sjbsb.apidozero.controller;

import org.sjbsb.apidozero.entity.Ninja;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("v1/ninjas")
public class NinjaController {

    Map<Integer, Ninja> ninjas = new HashMap<>();

    public NinjaController() {
        ninjas.put(1, new Ninja("Naruto Uzumaki", "Konoha", "Hokage"));
        ninjas.put(2, new Ninja("Sasuke Uchiha", "Konoha", "Nukenin"));
        ninjas.put(3, new Ninja("Kakashi Hatake", "Konoha", "Jounin"));
    }


    @GetMapping
    public Map<Integer, Ninja> listarNinjas() {
        return ninjas;
    }

    @GetMapping("{id}")
    public Ninja buscarNinjaPorId(@PathVariable Integer id) {
        return ninjas.get(id);
    }

    @PostMapping
    public Ninja criarNinja(@RequestBody Ninja ninja) {
        ninjas.put(ninjas.size() + 1, ninja);
        return ninja;
    }
}
