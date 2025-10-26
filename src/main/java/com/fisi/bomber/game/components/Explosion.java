package com.fisi.bomber.game.components;

import com.fisi.bomber.ecs.Component;

public class Explosion implements Component {
    public int ttl; // time-to-live en ticks
    public Explosion(int ttl){ this.ttl = ttl; }
}
