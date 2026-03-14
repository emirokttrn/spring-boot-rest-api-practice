package com.demo.restapideneme.service;

import com.demo.restapideneme.entity.Yemek;
import com.demo.restapideneme.responsity.YemekRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class YemekService {

    private final YemekRepository yemekRepository;

    public Yemek addyemek(Yemek yemek) {
      return yemekRepository.save(yemek);
    }

    public List<Yemek> allyemek() {
        List<Yemek> all = yemekRepository.findAll();
        return all;
    }

    public Yemek getyemekbyid(Integer id) {
        Yemek oneobj= yemekRepository.findById(id).orElse(null);
        return oneobj;
    }

    public Yemek updateyemek(Yemek yeniyemek, Integer id) {
        Yemek eskiyemek = yemekRepository.findById(id).orElse(null);
        if(eskiyemek!=null)
        {
            eskiyemek.setYemekad((yeniyemek.getYemekad()));
            eskiyemek.setFiyat(eskiyemek.getFiyat());
            Yemek save = yemekRepository.save(eskiyemek);
            return save;
        }
        return null;
    }

    public void deleteyemekbyid(Integer id) {
//        Yemek silyemek = yemekRepository.findById(id).orElse(null);
//        if(silyemek!=null)
//        {
//            yemekRepository.delete(silyemek);
//        }
         yemekRepository.deleteById(id);
    }
}
