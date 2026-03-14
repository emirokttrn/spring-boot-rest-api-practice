package com.demo.restapideneme.contoller;

import com.demo.restapideneme.entity.Yemek;
import com.demo.restapideneme.service.YemekService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class YemekController {
    private final YemekService yemekService;

    public YemekController(YemekService yemekService) {
        this.yemekService = yemekService;
    }
@PostMapping("/add-yemek")
    public ResponseEntity<Yemek> addyemekler(@RequestBody Yemek yemek)
{
//    Yemek addyemek = yemekService.addyemek(yemek);
//    return ResponseEntity.status(HttpStatus.CREATED).body(addyemek);
}
@GetMapping("/get-yemekler")
    public ResponseEntity<List<Yemek>> getyemekler()
    {
        List<Yemek> allyemek = yemekService.allyemek();
        return ResponseEntity.status(HttpStatus.OK).body(allyemek);



    }
@GetMapping("/get-yemek/{id}")

public ResponseEntity<Yemek>getyemek(@PathVariable Integer id)
{
    Yemek getyemekbyid = yemekService.getyemekbyid(id);
    return ResponseEntity.status(HttpStatus.OK).body(getyemekbyid);

}
@PutMapping("/update-yemek/{id}")
    public ResponseEntity<Yemek> updateyemek(@RequestBody Yemek yemek , @PathVariable Integer id)
{
    Yemek updateyemek = yemekService.updateyemek(yemek, id);
    return ResponseEntity.status(HttpStatus.OK).body(updateyemek);

}

@DeleteMapping("/delete-yemek/{id}")
public ResponseEntity<?> delete(@PathVariable Integer id) {
    yemekService.deleteyemekbyid(id);
    return new ResponseEntity<>(HttpStatus.ACCEPTED);

}


}
