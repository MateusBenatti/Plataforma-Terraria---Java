package com.gcstudios.graficos;


import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import com.gcstudios.entities.Player;
import com.gcstudios.main.Game;
import com.gcstudios.world.World;

public class UI {
	
	public static int seconds = 0, minutes = 0, frames = 0, hour = 0;
	
	public void tick() {
		frames++;
		if(frames == 60) {
			//passou 1 Segundo
			frames = 0;
			seconds++;
			if(seconds == 60) {
				seconds = 0;
				minutes++;
				if(UI.minutes%1 ==0) {//A cada 2 minutos troca de dia
					World.CICLO++;
					if(World.CICLO > World.noite) {
						World.CICLO = 0;
					}
				}
			}if(minutes == 60) {
				minutes = 0;
				hour++;
			}
		}
	}

	public void render(Graphics g) {
		int curLife = (int)((Game.player.life/Game.player.maxLife)*200);
		g.setColor(Color.red);
		g.fillRect(Game.WIDTH*Game.SCALE - 220, 10, 200, 30);
		g.setColor(Color.green);
		g.fillRect(Game.WIDTH*Game.SCALE - 220, 10, curLife, 30);
		g.setColor(Color.black);
		g.setFont(new Font("arial",Font.BOLD,18));
		g.drawString((int)(Game.player.life)+"/"+(int)(Game.player.maxLife), Game.WIDTH*Game.SCALE-140, 30);
	
		String formatTime = "";
		if(hour < 10) {
			formatTime+= "0"+hour+":";
		}else {
			formatTime+= hour+":";
		}
		if(minutes < 10) {
			formatTime+= "0"+minutes+":";
		}else {
			formatTime+= minutes+":";
		}
		if(seconds < 10) {
			formatTime+= "0"+seconds;
		}else {
			formatTime+= seconds;
		}
		
		g.setFont(new Font("arial",Font.BOLD,23));
		g.drawString(formatTime, 14, 30);
	
	}
	
}
