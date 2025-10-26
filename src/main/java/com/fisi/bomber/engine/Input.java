package com.fisi.bomber.engine;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

public class Input implements KeyListener {
    public static final Input INSTANCE = new Input();
    private final Set<Integer> pressed = new HashSet<>();

    private Input(){}

    public boolean isDown(int keyCode){
        return pressed.contains(keyCode);
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyPressed(KeyEvent e) { pressed.add(e.getKeyCode()); }
    @Override public void keyReleased(KeyEvent e) { pressed.remove(e.getKeyCode()); }
}
