package com.fisi.bomber.engine;

import com.fisi.bomber.engine.scene.SceneManager;
import com.fisi.bomber.game.scenes.GameScene;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;

public class Game extends Canvas implements Runnable {
    private Thread thread;
    private boolean running = false;
    private final int targetFps = 60;
    private final double nsPerTick = 1_000_000_000.0 / targetFps;

    private final SceneManager scenes = new SceneManager();

    public Game(int width, int height){
        setPreferredSize(new Dimension(width, height));
        addKeyListener(Input.INSTANCE);
        setIgnoreRepaint(true);
        scenes.set(new GameScene());
    }

    public synchronized void start(){
        if (running) return;
        running = true;
        thread = new Thread(this, "GameThread");
        thread.start();
    }

    @Override
    public void run() {
        createBufferStrategy(2);
        BufferStrategy bs = getBufferStrategy();
        long last = System.nanoTime();
        double acc = 0;
        requestFocus();

        while (running){
            long now = System.nanoTime();
            acc += (now - last) / nsPerTick;
            last = now;

            while (acc >= 1){
                scenes.update();
                acc -= 1;
            }
            render(bs);
        }
    }

    private void render(BufferStrategy bs){
        Graphics2D g = (Graphics2D) bs.getDrawGraphics();
        g.clearRect(0,0,getWidth(),getHeight());
        scenes.render(g);
        g.dispose();
        bs.show();
    }
}
