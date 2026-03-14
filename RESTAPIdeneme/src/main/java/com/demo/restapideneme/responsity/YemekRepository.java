package com.demo.restapideneme.responsity;

import com.demo.restapideneme.entity.Yemek;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YemekRepository extends JpaRepository<Yemek, Integer> {
}
