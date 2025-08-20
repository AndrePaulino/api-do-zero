package org.sjbsb.apidozero.controller;

import org.sjbsb.apidozero.entity.Ninja;
import org.sjbsb.apidozero.service.NinjaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/ninjas")
public class NinjaController {

    private final NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping
    public List<Ninja> listarNinjas() {
        return ninjaService.listarTodos();
    }

    @GetMapping("{id}")
    public Ninja buscarNinjaPorId(@PathVariable Long id) {
        return ninjaService.buscarPorId(id);
    }

    @PostMapping
    public Ninja criarNinja(@RequestBody Ninja ninja) {
        return ninjaService.criarNinja(ninja);
    }
}
