package com.fisi.bomber.ecs.systems;

import com.fisi.bomber.ecs.Entity;
import com.fisi.bomber.ecs.World;
import com.fisi.bomber.game.components.Bomb;
import com.fisi.bomber.game.components.Explosion;
import com.fisi.bomber.game.components.Transform;
import com.fisi.bomber.map.TileMap;

public class BombSystem {
    private final TileMap map;

    public BombSystem(TileMap map){ this.map = map; }

    public void update(World w){
        for (Entity e: w.with(Transform.class, Bomb.class)){
            Bomb b = e.get(Bomb.class);
            if (--b.timer <= 0){
                Transform t = e.get(Transform.class);
                explodeAt(w, t.x, t.y, b.range);
                w.remove(e);
            }
        }
    }

    private void makeFire(World w, int x, int y){
        Entity ex = w.create();
        ex.add(new Transform(x,y));
        ex.add(new Explosion(30)); // 0.5s
        map.markFire(x, y);
    }

    private void explodeAt(World w, int cx, int cy, int range){
        makeFire(w, cx, cy);
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d: dirs){
            int x=cx, y=cy;
            for (int i=0;i<range;i++){
                x += d[0]; y += d[1];
                if (map.isSolid(x,y)) break;
                makeFire(w, x, y);
                if (map.isCrate(x,y)){
                    map.destroyCrate(x,y);
                    break;
                }
            }
        }
    }
}
