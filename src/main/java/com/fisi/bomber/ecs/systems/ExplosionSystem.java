package com.fisi.bomber.ecs.systems;

import com.fisi.bomber.ecs.Entity;
import com.fisi.bomber.ecs.World;
import com.fisi.bomber.game.components.Explosion;
import com.fisi.bomber.game.components.Transform;
import com.fisi.bomber.map.TileMap;

public class ExplosionSystem {
    private final TileMap map;
    public ExplosionSystem(TileMap map){ this.map = map; }

    public void update(World w){
        for (Entity e: w.with(Transform.class, Explosion.class)){
            Explosion ex = e.get(Explosion.class);
            if (--ex.ttl <= 0){
                Transform t = e.get(Transform.class);
                map.clearFire(t.x, t.y);
                w.remove(e);
            }
        }
    }
}
