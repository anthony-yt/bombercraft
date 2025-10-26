package com.fisi.bomber.game.scenes;

import com.fisi.bomber.engine.scene.Scene;
import com.fisi.bomber.ecs.World;
import com.fisi.bomber.ecs.systems.MovementSystem;
import com.fisi.bomber.ecs.systems.RenderSystem;
import com.fisi.bomber.ecs.systems.PlayerActionSystem;
import com.fisi.bomber.ecs.systems.BombSystem;
import com.fisi.bomber.ecs.systems.ExplosionSystem;
import com.fisi.bomber.game.components.PlayerTag;
import com.fisi.bomber.game.components.Sprite;
import com.fisi.bomber.game.components.Transform;
import com.fisi.bomber.map.TileMap;

import java.awt.Graphics2D;

public class GameScene implements Scene {
    private final int TILE = 64;
    private final TileMap map = new TileMap(13, 11, TILE);
    private final World world = new World();
    private final RenderSystem render = new RenderSystem();
    private final MovementSystem movement = new MovementSystem(map.cols, map.rows, TILE, map.solidMask());
    private final PlayerActionSystem actions = new PlayerActionSystem();
    private final BombSystem bombs = new BombSystem(map);
    private final ExplosionSystem explosions = new ExplosionSystem(map);

    public GameScene(){
        // Crea jugador en 1,1
        var player = world.create();
        player.add(new Transform(1,1));
        player.add(new Sprite(null, 1)); // placeholder azul
        player.add(new PlayerTag());
    }

    @Override
    public void update() {
        actions.update(world);
        bombs.update(world);
        explosions.update(world);
        movement.update(world);
    }

    @Override
    public void render(Graphics2D g) {
        map.render(g);
        render.render(world, g, TILE);
    }
}
