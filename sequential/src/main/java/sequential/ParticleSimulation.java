package sequential;
import javax.swing.*;

public class ParticleSimulation {
    public static void main(String[] args) {

        int numberOfParticles = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of particles:"));

        int simulationCycles = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of cycles:"));

        boolean graphicsEnabled = JOptionPane.showConfirmDialog(null,
                "Enable graphics?") == JOptionPane.YES_OPTION ;

        ParticlePanel panel = new ParticlePanel(numberOfParticles, simulationCycles,800,600,graphicsEnabled);
        if (graphicsEnabled) {
            JFrame frame=new JFrame("Particle Simulation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.add(panel);
            frame.setVisible(true);

            long start = System.currentTimeMillis() ;
            int fps = 60;
            int delay = 1000 / fps;

            Timer timer = new Timer(delay, e -> {
                if (!panel.moveParticlesWithCycleLimit()) {
                    ((Timer) e.getSource()).stop();
                    long endTime = System.currentTimeMillis();
                    double elapsedTime = (endTime - start) / 1000.0;
                    System.out.println("Simulation complete");
                    System.out.printf("Simulation time: %.2f seconds.%n", elapsedTime);
                }
            });

            timer.start();
        }

        else {
            System.out.println("Starting simulation without graphics...");
            long startTime = System.currentTimeMillis();
            for (int i = 0; i<simulationCycles; i++) {
                panel.moveParticles();
            }
            long endTime =System.currentTimeMillis();
            double elapsedTime = (endTime -startTime)/1000.0;
            System.out.printf("Simulation completed in %.2f seconds %n", elapsedTime);
        }
    }
}
