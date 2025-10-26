package com.fisi.bomber.game.components;

import com.fisi.bomber.ecs.Component;
import java.awt.image.BufferedImage;

public class Sprite implements Component {
    public BufferedImage image;
    public int z = 0;
    public Sprite(BufferedImage image, int z){ this.image = image; this.z = z; }
    public Sprite(){}
}
