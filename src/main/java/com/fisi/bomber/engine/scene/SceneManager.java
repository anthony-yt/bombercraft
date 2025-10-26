package com.fisi.bomber.engine.scene;

import java.awt.Graphics2D;

public class SceneManager {
    private Scene current;

    public void set(Scene s){
        this.current = s;
    }

    public void update(){
        if (current != null) current.update();
    }

    public void render(Graphics2D g){
        if (current != null) current.render(g);
    }
}
