package org.sjbsb.apidozero.service;

import org.sjbsb.apidozero.entity.Ninja;
import org.sjbsb.apidozero.repository.NinjaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NinjaService {

    private final NinjaRepository ninjaRepository;

    public NinjaService(NinjaRepository ninjaRepository) {
        this.ninjaRepository = ninjaRepository;
    }

    public List<Ninja> listarTodos() {
        return ninjaRepository.findAll();
    }

    public Ninja buscarPorId(Long id) {
        return ninjaRepository.findById(id)
                .orElse(null);
    }

    public Ninja criarNinja(Ninja ninja) {
        return ninjaRepository.save(ninja);
    }
}
