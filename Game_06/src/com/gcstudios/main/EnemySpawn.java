package com.gcstudios.main;

import com.gcstudios.entities.Enemy;
import com.gcstudios.entities.Entity;
import com.gcstudios.world.World;

public class EnemySpawn {

	public int intervalo = 60*10;
	public int curTime = 0;
	
	public void tick() {
		curTime++;
		if(curTime == intervalo) {
			curTime = 0;
			int xInicial = Entity.rand.nextInt((World.WIDTH/2)*16 -16-16)+16;
			Enemy enemy = new Enemy(xInicial,16,16,16,1,Entity.ENEMY1_RIGHT);
			Game.entities.add(enemy);
		}
	}
	
	
}
