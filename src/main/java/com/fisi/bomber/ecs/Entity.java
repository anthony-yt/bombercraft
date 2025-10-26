package com.fisi.bomber.ecs;

import java.util.HashMap;
import java.util.Map;

public class Entity {
    public final int id;
    private final Map<Class<?>, Component> comps = new HashMap<>();

    public Entity(int id){ this.id = id; }

    public <T extends Component> T get(Class<T> type){
        return type.cast(comps.get(type));
    }

    public void add(Component c){
        comps.put(c.getClass(), c);
    }

    public boolean has(Class<?>... types){
        for (Class<?> t: types) if (!comps.containsKey(t)) return false;
        return true;
    }
}
