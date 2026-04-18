package com.gcstudios.entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.gcstudios.main.Game;
import com.gcstudios.world.Camera;
import com.gcstudios.world.FloorTile;
import com.gcstudios.world.Tile;
import com.gcstudios.world.WallTile;
import com.gcstudios.world.World;

public class Enemy extends Entity{
	
	public boolean right = true,left = false;
	public BufferedImage[] ENEMY1_RIGHT;
	public BufferedImage[] ENEMY1_LEFT;

	private int frames = 0, maxFrames = 15, index = 0, maxIndex = 3;
	
	public double vida = Entity.rand.nextInt(100-30)+30;
	public double maxVida = vida;
	public int dir = 1;

	public Enemy(double x, double y, int width, int height, double speed, BufferedImage sprite) {
		super(x, y, width, height, speed, sprite);
		
		ENEMY1_LEFT = new BufferedImage[4];
		ENEMY1_RIGHT = new BufferedImage[4];
		
		ENEMY1_RIGHT[0] = Game.spritesheet.getSprite(32, 32, 16, 16);
		ENEMY1_RIGHT[1] = Game.spritesheet.getSprite(48, 32, 16, 16);
		ENEMY1_RIGHT[2] = Game.spritesheet.getSprite(64, 32, 16, 16);
		ENEMY1_RIGHT[3] = Game.spritesheet.getSprite(80, 32, 16, 16);
		
		ENEMY1_LEFT[0] = Game.spritesheet.getSprite(32, 48, 16, 16);
		ENEMY1_LEFT[1] = Game.spritesheet.getSprite(48, 48, 16, 16);
		ENEMY1_LEFT[2] = Game.spritesheet.getSprite(64, 48, 16, 16);
		ENEMY1_LEFT[3] = Game.spritesheet.getSprite(80, 48, 16, 16);
	}
	
	public void tick() {
		if(World.isFree((int)x,(int)(y+1))) {
			y+=1;
		}
		
		if(dir==1) {
			if(World.isFree((int)(x+speed), (int)y)) {
			x+=speed;
			
			}else {
				int xnext = (int)((x+speed) /16) +1 ;
				int ynext = (int)(y/16);
				if(World.tiles[xnext+ynext*World.WIDTH] instanceof WallTile && World.tiles[xnext+ynext*World.WIDTH].solid == false) {
					World.tiles[xnext+ynext*World.WIDTH] = new FloorTile((xnext)*16,ynext*16,Tile.TILE_AR);
				}
				dir = -1;
				right = false;
				left = true;
			}
		}else if(dir == -1) {
			if(World.isFree((int)(x-speed), (int)y)) {
				x-=speed;
			}else {
				int xnext = (int)((x-speed) /16);
				int ynext = (int)(y/16);
				if(World.tiles[xnext+ynext*World.WIDTH] instanceof WallTile && World.tiles[xnext+ynext*World.WIDTH].solid == false) {
					World.tiles[xnext+ynext*World.WIDTH] = new FloorTile((xnext)*16,ynext*16,Tile.TILE_AR);
				}
				dir = 1;
				right = true;
				left = false;
			}
		}
		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index > maxIndex) {
				index = 0;
			}
		}
		
		if(vida == 0) {
			Game.entities.remove(this);
			return;
		}
		
	}
	
	
	public void render(Graphics g) {
		if(dir == 1) {
			sprite = ENEMY1_RIGHT[index];
		}else if(dir == -1) {
			sprite = ENEMY1_LEFT[index];
		}
		super.render(g);
		
		int curLife = (int)((vida/maxVida)*20);
		g.setColor(Color.red);
		g.fillRect(this.getX() - Camera.x, this.getY()-8 - Camera.y, 20, 5);
		g.setColor(Color.green);
		g.fillRect(this.getX() - Camera.x, this.getY()-8 - Camera.y, curLife, 5);
	}

}
