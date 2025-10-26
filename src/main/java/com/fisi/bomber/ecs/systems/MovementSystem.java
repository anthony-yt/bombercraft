package com.fisi.bomber.ecs.systems;

import com.fisi.bomber.engine.Input;
import com.fisi.bomber.ecs.World;
import com.fisi.bomber.game.components.PlayerTag;
import com.fisi.bomber.game.components.Transform;

import java.awt.event.KeyEvent;

public class MovementSystem {
    private final int width, height, tileSize;
    private final boolean[][] solid; // del mapa

    public MovementSystem(int width, int height, int tileSize, boolean[][] solid){
        this.width = width;
        this.height = height;
        this.tileSize = tileSize;
        this.solid = solid;
    }

    public void update(World w){
        var input = Input.INSTANCE;
        int dx = 0, dy = 0;
        if (input.isDown(KeyEvent.VK_LEFT))  dx = -1;
        if (input.isDown(KeyEvent.VK_RIGHT)) dx =  1;
        if (input.isDown(KeyEvent.VK_UP))    dy = -1;
        if (input.isDown(KeyEvent.VK_DOWN))  dy =  1;

        for (var e: w.with(Transform.class, PlayerTag.class)){
            var t = e.get(Transform.class);
            int nx = Math.max(0, Math.min(width-1, t.x + dx));
            int ny = Math.max(0, Math.min(height-1, t.y + dy));
            if (!solid[ny][nx]){
                t.x = nx; t.y = ny;
            }
        }
    }
}
