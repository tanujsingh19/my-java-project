package com.zestyzone.repository;

import com.zestyzone.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuRepository extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findByRestaurant(String restaurant);
}