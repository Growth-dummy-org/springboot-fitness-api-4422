package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FitnessService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Fitness> items = new ArrayList<>();
    private long seq = 0;

    public List<Fitness> findAll() {
        return items;
    }

    public Fitness create(String name) {
        Fitness item = new Fitness(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Fitness item) {
        System.out.println("created fitness " + item.getId());
    }
}
