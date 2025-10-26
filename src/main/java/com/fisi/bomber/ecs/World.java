package com.fisi.bomber.ecs;

import java.util.ArrayList;
import java.util.List;

public class World {
    private final List<Entity> entities = new ArrayList<>();
    private int nextId = 1;

    public Entity create(){
        Entity e = new Entity(nextId++);
        entities.add(e);
        return e;
    }

    public List<Entity> with(Class<?>... types){
        List<Entity> out = new ArrayList<>();
        for (Entity e: entities){
            if (e.has(types)) out.add(e);
        }
        return out;
    }

    public void remove(Entity e){
        entities.remove(e);
    }

    public List<Entity> all(){ return entities; }
}
