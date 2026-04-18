	package com.gcstudios.main;

import java.awt.Color;
import java.awt.Graphics;

import com.gcstudios.world.Camera;
import com.gcstudios.world.FloorTile;
import com.gcstudios.world.Tile;
import com.gcstudios.world.WallTile;
import com.gcstudios.world.World;

public class Inventario {
	
	public int selected = 0;
	
	public boolean isPlaceItem = false;
	public boolean isPressed = false;
	public int mx,my;
	
	public int inventoryBoxSize = 45;
	
	public String[] itens = {"grama","terra","neve","areia", "ar",""};
	
	//Quantas boxs x tamanho em pixel da box (no caso 5 x 40 = 200)
	//A tela tem 720 pixels, o meio é 360, se colocar 100 de cada lado, o inventario fica no 
	//meio da tela, entao tem q começar no 260
	public int initialPosition = ((Game.WIDTH*Game.SCALE)/2) - ((itens.length*inventoryBoxSize)/2);
	
	public void tick() {
		if(isPressed) {
			isPressed = false;
			if(mx >= initialPosition && mx < initialPosition + (inventoryBoxSize*itens.length)) {
				if(my >= Game.HEIGHT*Game.SCALE-inventoryBoxSize - 1 && my < Game.HEIGHT*Game.SCALE-inventoryBoxSize - 1 + inventoryBoxSize) {
					selected = (int)((mx-initialPosition)/inventoryBoxSize);
				}
			}
		}
		
		if(isPlaceItem) {
			isPlaceItem = false;
			mx = (int)mx/Game.SCALE + Camera.x;
			my = (int)my/Game.SCALE + Camera.y;
			
			int tilex = mx/16;
			int tiley = my/16;
			if(World.tiles[tilex+tiley*World.WIDTH].solid == false) {
				if(itens[selected] == "grama") {
					World.tiles[tilex+tiley*World.WIDTH] = new WallTile(tilex*16,tiley*16,Tile.TILE_GRAMA);
				}else if(itens[selected] == "terra") {
					World.tiles[tilex+tiley*World.WIDTH] = new WallTile(tilex*16,tiley*16,Tile.TILE_TERRA);
				}else if(itens[selected] == "ar") {
					World.tiles[tilex+tiley*World.WIDTH] = new FloorTile(tilex*16,tiley*16,Tile.TILE_AR);
				}else if(itens[selected] == "neve") {
					World.tiles[tilex+tiley*World.WIDTH] = new WallTile(tilex*16,tiley*16,Tile.TILE_NEVE);
				}else if(itens[selected] == "areia") {
					World.tiles[tilex+tiley*World.WIDTH] = new WallTile(tilex*16,tiley*16,Tile.Tile_Areia);
				}
				
				//Para impedir que coloque um bloco no player
				if(World.isFree(Game.player.getX(), Game.player.getY()) == false) {
					World.tiles[tilex+tiley*World.WIDTH] = new FloorTile(tilex*16,tiley*16,Tile.TILE_AR);
				}
			}
		}
	}
	
	public void render(Graphics g) {
		for(int i = 0; i < itens.length;i++) {
			g.setColor(Color.gray);
			//         Tamanho da box
			g.fillRect(initialPosition + (i*inventoryBoxSize) + 1, Game.HEIGHT*Game.SCALE-inventoryBoxSize, inventoryBoxSize, inventoryBoxSize);
			g.setColor(Color.black);
			g.drawRect(initialPosition + (i*inventoryBoxSize) + 1, Game.HEIGHT*Game.SCALE-inventoryBoxSize, inventoryBoxSize, inventoryBoxSize);
			if(itens[i] == "grama") {
				g.drawImage(Tile.TILE_GRAMA,initialPosition + (i*inventoryBoxSize)+5, Game.HEIGHT*Game.SCALE-inventoryBoxSize+5, inventoryBoxSize-8, inventoryBoxSize-10, null);
			}else if(itens[i] == "terra") {
				g.drawImage(Tile.TILE_TERRA,initialPosition + (i*inventoryBoxSize)+5, Game.HEIGHT*Game.SCALE-inventoryBoxSize+5, inventoryBoxSize-8, inventoryBoxSize-10, null);
			}else if(itens[i] == "ar") {
				if(World.CICLO == World.dia) {
					g.drawImage(Tile.TILE_AR,initialPosition + (i*inventoryBoxSize)+5, Game.HEIGHT*Game.SCALE-inventoryBoxSize+5, inventoryBoxSize-8, inventoryBoxSize-10, null);
				}else if(World.CICLO == World.noite) {
					g.drawImage(Tile.TILE_NOITE,initialPosition + (i*inventoryBoxSize)+5, Game.HEIGHT*Game.SCALE-inventoryBoxSize+5, inventoryBoxSize-8, inventoryBoxSize-10, null);
				}
			}else if(itens[i] == "neve") {
				g.drawImage(Tile.TILE_NEVE,initialPosition + (i*inventoryBoxSize)+5, Game.HEIGHT*Game.SCALE-inventoryBoxSize+5, inventoryBoxSize-8, inventoryBoxSize-10, null);
			}else if(itens[i] == "areia") {
				g.drawImage(Tile.Tile_Areia,initialPosition + (i*inventoryBoxSize)+5, Game.HEIGHT*Game.SCALE-inventoryBoxSize+5, inventoryBoxSize-8, inventoryBoxSize-10, null);
			}
			
			if(selected == i) {
				g.setColor(Color.white);
				g.drawRect(initialPosition + (i*inventoryBoxSize), Game.HEIGHT*Game.SCALE-inventoryBoxSize, inventoryBoxSize, inventoryBoxSize);
			}
		}
	}
	
}
