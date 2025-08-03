package sequential;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Random;
import javax.swing.JPanel;

public class ParticlePanel extends JPanel {
    private Particles[] particles;
    private Rectangle bounds;
    private int currentCycle = 0;
    private int maxCycles;

    public ParticlePanel(int particleCount, int simulationCycles, int panelWidth, int panelHeight, boolean graphicsEnabled) {
        this.bounds = new Rectangle(45, 45, panelWidth - 100, panelHeight - 100);
        this.particles = new Particles[particleCount];
        this.maxCycles = simulationCycles;
        Random random = new Random();

        for (int i = 0; i < particleCount; i++) {
            double x = bounds.x + 8 + random.nextDouble() * (bounds.width - 16);
            double y = bounds.y + 8 + random.nextDouble() * (bounds.height - 16);
            int charge = random.nextBoolean() ? 1 : -1;
            Color color = (charge > 0) ? Color.RED : Color.BLUE;
            double vx = (random.nextDouble() -0.5)*2.0;
            double vy = (random.nextDouble()-0.5)*2.0;
            particles[i] = new Particles(x, y, charge, vx, vy, color);
        }

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                resizeBoundingBox();
            }
        });
    }

    private void resizeBoundingBox() {
        Rectangle oldBounds = new Rectangle(bounds);
        bounds = new Rectangle(45, 45, getWidth() - 100, getHeight() - 100);

        for (Particles p : particles) {
            double relativeX = (p.x - oldBounds.x) / oldBounds.width;
            double relativeY = (p.y - oldBounds.y) / oldBounds.height;
            p.x = bounds.x + relativeX * bounds.width;
            p.y = bounds.y + relativeY * bounds.height;
        }
        repaint();
    }
    public void moveParticles() {
        for (int i = 0; i < particles.length; i++) {
            Particles p = particles[i];
            double fx = 0.0;
            double fy = 0.0;

            for (int j = 0; j < particles.length; j++) {
                if (i == j) continue;

                Particles other = particles[j];
                double dx = other.x - p.x;
                double dy = other.y - p.y;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance > 12.0) {
                    double interaction = Math.abs(p.charge * other.charge) / (distance * distance);

                    boolean sameSign = (p.charge > 0 && other.charge > 0) || (p.charge < 0 && other.charge < 0);
                    double direction = sameSign ? -1 : 1;

                    fx += direction * interaction * (dx / distance);
                    fy += direction * interaction * (dy / distance);
                }

                if (distance < 12.0 && distance > 0.0) {
                    double overlap = 12.0 - distance;
                    double pushX = overlap * (dx/distance) * 0.5;
                    double pushY = overlap * (dy/distance) * 0.5;

                    p.x -= pushX;
                    p.y -= pushY;
                    other.x += pushX;
                    other.y += pushY;
                }
            }
            p.x = Math.max(bounds.x + 8, Math.min(p.x + fx, bounds.x + bounds.width - 8));
            p.y = Math.max(bounds.y + 8, Math.min(p.y + fy, bounds.y + bounds.height - 8));
        }
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);

        for (Particles p : particles) {
            g.setColor(p.color);
            g.fillOval((int)p.x - 8, (int)p.y - 8, 16, 16);
        }
    }

    public boolean moveParticlesWithCycleLimit() {
        if (currentCycle >= maxCycles) {
            return false; }
        moveParticles();
        currentCycle++;
        return true;
    }
}
