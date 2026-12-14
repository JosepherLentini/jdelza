package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;

import java.util.List;

public class EnemyMovement {

    private List<Enemy> enemies;

    private Enemy enemy;

    public EnemyMovement(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    public EnemyMovement(Enemy enemy) {
        this.enemy = enemy;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }
}
