package com.fisi.bomber.ecs.systems;

import com.fisi.bomber.engine.Input;
import com.fisi.bomber.ecs.Entity;
import com.fisi.bomber.ecs.World;
import com.fisi.bomber.game.components.Bomb;
import com.fisi.bomber.game.components.PlayerTag;
import com.fisi.bomber.game.components.Transform;

import java.awt.event.KeyEvent;

public class PlayerActionSystem {
    private boolean prevSpace = false;

    public void update(World w){
        boolean down = Input.INSTANCE.isDown(KeyEvent.VK_SPACE);

        if (down && !prevSpace){
            // Busca jugador y coloca bomba si no hay otra en el mismo tile
            for (Entity e: w.with(Transform.class, PlayerTag.class)){
                Transform t = e.get(Transform.class);
                boolean bombHere = false;
                for (Entity b: w.with(Transform.class, Bomb.class)){
                    Transform tb = b.get(Transform.class);
                    if (tb.x == t.x && tb.y == t.y){ bombHere = true; break; }
                }
                if (!bombHere){
                    Entity bomb = w.create();
                    bomb.add(new Transform(t.x, t.y));
                    bomb.add(new Bomb(120, 3)); // 2s a 60FPS, alcance 3
                }
            }
        }
        prevSpace = down;
    }
}
