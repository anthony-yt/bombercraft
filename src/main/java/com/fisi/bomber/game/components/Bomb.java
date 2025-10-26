package com.fisi.bomber.game.components;

import com.fisi.bomber.ecs.Component;

public class Bomb implements Component {
    public int timer;   // ticks hasta explotar
    public int range;   // alcance en tiles
    public Bomb(int timer, int range){ this.timer = timer; this.range = range; }
}
