package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * ParticleEffect - Creates animated particle background effects
 * Demonstrates use of timers and Graphics2D for dynamic effects
 */
public class ParticleEffect {
    // Particle class
    public static class Particle {
        public float x;
        public float y;
        public float velocityX;
        public float velocityY;
        public float alpha;
        public float alphaDecay;
        public float size;
        public Color color;
        public boolean alive;

        public Particle(float x, float y, float vx, float vy, Color color) {
            this.x = x;
            this.y = y;
            this.velocityX = vx;
            this.velocityY = vy;
            this.alpha = 1.0f;
            this.alphaDecay = 0.01f;
            this.size = (float) (Math.random() * 3 + 1);
            this.color = color;
            this.alive = true;
        }

        public void update() {
            x += velocityX;
            y += velocityY;
            alpha -= alphaDecay;
            velocityY += 0.05f; // Gravity effect

            if (alpha <= 0) {
                alive = false;
            }
        }

        public void draw(Graphics2D g2d) {
            if (!alive) return;

            g2d.setColor(ColorUtils.withAlpha(color, (int) (alpha * 255)));
            g2d.fillOval((int) (x - size / 2), (int) (y - size / 2), (int) size, (int) size);
        }
    }

    private List<Particle> particles;
    private Color particleColor;
    private int maxParticles;

    public ParticleEffect(Color particleColor, int maxParticles) {
        this.particles = new ArrayList<>();
        this.particleColor = particleColor;
        this.maxParticles = maxParticles;
    }

    /**
     * Emit a particle at the given position
     */
    public void emit(float x, float y) {
        if (particles.size() < maxParticles) {
            float vx = (float) (Math.random() * 4 - 2);
            float vy = (float) (Math.random() * 4 - 2);
            particles.add(new Particle(x, y, vx, vy, particleColor));
        }
    }

    /**
     * Emit multiple particles in a burst
     */
    public void emitBurst(float x, float y, int count) {
        for (int i = 0; i < count; i++) {
            emit(x, y);
        }
    }

    /**
     * Update all particles
     */
    public void update() {
        particles.removeIf(p -> !p.alive);

        for (Particle p : particles) {
            p.update();
        }
    }

    /**
     * Draw all particles
     */
    public void draw(Graphics2D g2d) {
        for (Particle p : particles) {
            p.draw(g2d);
        }
    }

    /**
     * Get number of active particles
     */
    public int getActiveParticleCount() {
        return particles.size();
    }

    /**
     * Clear all particles
     */
    public void clear() {
        particles.clear();
    }

    /**
     * Set particle color
     */
    public void setParticleColor(Color color) {
        this.particleColor = color;
    }
}
