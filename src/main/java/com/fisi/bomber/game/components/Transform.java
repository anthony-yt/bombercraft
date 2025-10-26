package com.fisi.bomber.game.components;

import com.fisi.bomber.ecs.Component;

public class Transform implements Component {
    public int x, y; // en tiles
    public Transform(int x, int y){ this.x = x; this.y = y; }
}
