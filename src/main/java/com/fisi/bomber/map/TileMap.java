package com.fisi.bomber.map;

import java.awt.Color;
import java.awt.Graphics2D;

public class TileMap {
    public final int cols, rows, tileSize;
    private final boolean[][] solid;
    private final boolean[][] crate;
    private final boolean[][] fire;

    public TileMap(int cols, int rows, int tileSize){
        this.cols = cols; this.rows = rows; this.tileSize = tileSize;
        this.solid = new boolean[rows][cols];
        this.crate = new boolean[rows][cols];
        this.fire  = new boolean[rows][cols];

        // Bordes sólidos
        for (int y=0;y<rows;y++){
            for (int x=0;x<cols;x++){
                if (x==0 || y==0 || x==cols-1 || y==rows-1) solid[y][x] = true;
            }
        }
        // Postes cada dos tiles (estilo Bomberman)
        for (int y=2;y<rows-1;y+=2){
            for (int x=2;x<cols-1;x+=2){
                solid[y][x] = true;
            }
        }
        // Cajas en patrón simple (no en la zona segura del jugador 1,1)
        for (int y=1;y<rows-1;y++){
            for (int x=1;x<cols-1;x++){
                if (!solid[y][x] && !((x<=2 && y<=2))){
                    crate[y][x] = ((x + y) % 3 == 0);
                }
            }
        }
    }

    public boolean isSolid(int x, int y){
        if (x<0 || y<0 || x>=cols || y>=rows) return true;
        return solid[y][x];
    }

    public boolean isCrate(int x, int y){
        if (x<0 || y<0 || x>=cols || y>=rows) return false;
        return crate[y][x];
    }

    public void destroyCrate(int x, int y){
        if (x<0 || y<0 || x>=cols || y>=rows) return;
        crate[y][x] = false;
    }

    public void markFire(int x, int y){
        if (x<0 || y<0 || x>=cols || y>=rows) return;
        fire[y][x] = true;
    }

    public void clearFire(int x, int y){
        if (x<0 || y<0 || x>=cols || y>=rows) return;
        fire[y][x] = false;
    }

    public boolean[][] solidMask(){ return solid; }

    public void render(Graphics2D g){
        // Piso
        g.setColor(new Color(210, 210, 210));
        g.fillRect(0,0, cols*tileSize, rows*tileSize);

        // Sólidos (paredes/postes)
        g.setColor(new Color(90, 90, 90));
        for (int y=0;y<rows;y++){
            for (int x=0;x<cols;x++){
                if (solid[y][x]) g.fillRect(x*tileSize, y*tileSize, tileSize, tileSize);
            }
        }
        // Cajas
        g.setColor(new Color(150, 100, 60));
        for (int y=0;y<rows;y++){
            for (int x=0;x<cols;x++){
                if (crate[y][x]) g.fillRect(x*tileSize+4, y*tileSize+4, tileSize-8, tileSize-8);
            }
        }
        // Fuego (se pinta encima con transparencia simple)
        g.setColor(new Color(255, 140, 0, 160));
        for (int y=0;y<rows;y++){
            for (int x=0;x<cols;x++){
                if (fire[y][x]) g.fillRect(x*tileSize, y*tileSize, tileSize, tileSize);
            }
        }
    }
}
