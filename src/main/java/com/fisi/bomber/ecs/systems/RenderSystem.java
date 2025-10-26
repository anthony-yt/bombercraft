package com.fisi.bomber.ecs.systems;

import com.fisi.bomber.ecs.Entity;
import com.fisi.bomber.ecs.World;
import com.fisi.bomber.game.components.Bomb;
import com.fisi.bomber.game.components.Explosion;
import com.fisi.bomber.game.components.Sprite;
import com.fisi.bomber.game.components.Transform;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Comparator;

public class RenderSystem {
    public void render(World w, Graphics2D g, int tileSize){
        // Sprites / placeholders
        w.with(Transform.class, Sprite.class).stream()
                .sorted(Comparator.comparingInt(e -> e.get(Sprite.class).z))
                .forEach(e -> drawSprite(g, e, tileSize));

        // Bombas (círculos negros)
        for (Entity e: w.with(Transform.class, Bomb.class)){
            Transform t = e.get(Transform.class);
            int px = t.x * tileSize, py = t.y * tileSize;
            g.setColor(Color.BLACK);
            g.fillOval(px + tileSize/8, py + tileSize/8, tileSize*3/4, tileSize*3/4);
        }

        // Explosiones (rectángulos naranja)
        for (Entity e: w.with(Transform.class, Explosion.class)){
            Transform t = e.get(Transform.class);
            int px = t.x * tileSize, py = t.y * tileSize;
            g.setColor(Color.ORANGE);
            g.fillRect(px, py, tileSize, tileSize);
        }
    }

    private void drawSprite(Graphics2D g, Entity e, int tileSize){
        Transform t = e.get(Transform.class);
        Sprite s = e.get(Sprite.class);
        if (s.image == null){
            g.setColor(Color.BLUE);
            g.fillRect(t.x * tileSize, t.y * tileSize, tileSize, tileSize);
        } else {
            g.drawImage(s.image, t.x * tileSize, t.y * tileSize, null);
        }
    }
}
